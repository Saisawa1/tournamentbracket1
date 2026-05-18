# 🏆 Tournament Bracket — Sistema de Gestión de Torneos

**TÉCNICO PROFESIONAL EN PROGRAMACIÓN DE SISTEMAS DE INFORMACIÓN**  
**DPAS 3 · 2026-1**

> Desarrollado por: John Faber Florez Vasco · Julian Cano Bustamante · Daniela Cataño Chaves

---

## Introducción

**Tournament Bracket** es un sistema diseñado para la administración de torneos de voleibol en el **PJIC**, bajo la modalidad de **eliminación simple (directa)**. Optimiza la organización de encuentros deportivos permitiendo registrar participantes, generar brackets balanceados automáticamente, asignar semillas (seeding), manejar byes cuando el número de participantes no es potencia de dos, registrar resultados y actualizar automáticamente los enfrentamientos hasta determinar al campeón.

Implementado en **Java** con principios de **Programación Orientada a Objetos**, garantizando modularidad, claridad estructural y facilidad de mantenimiento. Todos los datos se mantienen en memoria — sin base de datos, sin archivos externos.

---

## Especificaciones del Torneo

El sistema opera bajo **eliminación simple**: un participante queda eliminado inmediatamente al perder un partido. El torneo finaliza cuando queda un único participante invicto, declarado campeón.

Funcionalidades:
- Registro de equipos/participantes
- Generación automática de brackets balanceados
- Asignación de semillas según ranking
- Manejo de byes cuando la cantidad no es potencia de 2
- Registro de resultados partido por partido
- Avance automático de ganadores
- Visualización del estado actual del torneo
- Determinación del campeón y posiciones finales

---

## Arquitectura del Sistema

```
src/
├── Main.java                          # Punto de entrada
├── bracket/motor/
│   ├── Bracket.java                   # Árbol binario del torneo
│   ├── GeneradorBracket.java          # Construcción del árbol (bottom-up)
│   ├── ManejoByes.java                # Relleno hasta potencia de 2
│   └── Seeding.java                   # Ordenamiento por seed
├── cli/interfazusuario/
│   ├── Menu.java                      # Flujo principal de consola
│   └── Visualizador.java              # Impresión del bracket y clasificación
├── gestion/
│   └── GestorTorneo.java              # Fachada que orquesta la lógica
├── model/entidades/
│   ├── NodoPartido.java               # Nodo del árbol (representa un partido)
│   └── Participante.java              # Entidad equipo/jugador
├── torneo/logica/
│   ├── EliminacionSimple.java         # Lógica de eliminación y propagación
│   └── ClasificacionFinal.java        # Cálculo de posiciones finales
└── util/helpers/
    └── Validador.java                 # Lectura validada desde consola
```

La arquitectura se basa en **separación de responsabilidades**: cada clase cumple una función específica.

---

## Modelado del Árbol Binario

El bracket se modela como un **árbol binario completo** con nodos enlazados:

- Los **nodos hoja** representan los partidos de la primera ronda.
- Los **nodos internos** representan partidos entre ganadores de rondas anteriores.
- La **raíz** representa la final del torneo — su ganador es el campeón.
- Cada nodo tiene referencias a `hijoIzquierdo`, `hijoDerecho` y `padre`.

```
              [FINAL - Raíz]
             /              \
       [Semi 1]           [Semi 2]
       /      \           /      \
  [R1-P1]  [R1-P2]   [R1-P3]  [R1-P4]
```

### Clase NodoPartido

```java
public class NodoPartido {
    private String id;
    private int ronda;
    private NodoPartido hijoIzquierdo, hijoDerecho, padre;
    private Participante participanteA, participanteB;
    private Participante ganador, perdedor;
}
```

### Clase Participante

```java
public class Participante {
    private String nombre;
    private int seed;
    private boolean bye;
}
```

---

## Algoritmos Implementados

### 1. Generación del Bracket

Construye el árbol de abajo hacia arriba a partir de la lista de participantes.

**Pseudocódigo:**
```
Metodo GenerarBracket(ListaEquipos) Retorna NodoEquipo
    N = tamaño(ListaEquipos)
    B = 1
    Mientras B < N: B = B * 2
    byes     = B - N
    listaSeed = GenerarSeeding(ListaEquipos)
    entradas  = AsignarByes(listaSeed, byes)
    raiz = CrearArbolBinarioCompleto(B)
    AsignarEntradasALasHojas(raiz, entradas)
    ResolverByesAutomaticos(raiz)
    Retornar raiz
Fin-Metodo
```

**Implementación real:**
```java
public static Bracket crear(List<Participante> participantes) {
    List<Participante> ordenados   = new Seeding().ordenarPorSeed(participantes);
    List<Participante> completados = new ManejoByes().completarConByes(ordenados);
    Bracket bracket = new GeneradorBracket().generar(completados);
    bracket.resolverByesIniciales();
    return bracket;
}
```

---

### 2. Seeding (Ordenamiento por Semilla)

Ordena los equipos por ranking para evitar que los mejores se enfrenten en rondas tempranas.

**Ejemplo para 8 equipos:**
- Ronda 1: 1 vs 8 · 4 vs 5 · 3 vs 6 · 2 vs 7

**Pseudocódigo:**
```
Metodo GenerarSeeding(ListaEquipos)
    Ordenar ListaEquipos por seed ascendente  // 1 = mejor
    Retornar ListaEquipos
Fin-Metodo
```

**Implementación real:**
```java
copia.sort(Comparator.comparingInt(Participante::getSeed));
```

---

### 3. Manejo de Byes (Potencia de 2)

Cuando el número de participantes no es potencia de 2, se añaden participantes ficticios (BYE).

**Pseudocódigo:**
```
Metodo AsignarByes(ListaEquipos, byes)
    entradas = ListaVacia
    i = 0
    Mientras i < byes:
        Agregar ListaEquipos[i] a entradas
        Agregar null a entradas
        i = i + 1
    Mientras i < tamaño(ListaEquipos):
        Agregar ListaEquipos[i] a entradas
        i = i + 1
    Retornar entradas
Fin-Metodo
```

**Implementación real:**
```java
public List<Participante> completarConByes(List<Participante> ordenados) {
    int objetivo  = siguientePotenciaDeDos(ordenados.size());
    int faltantes = objetivo - ordenados.size();
    for (int i = 1; i <= faltantes; i++)
        resultado.add(new Participante("BYE-" + i, Integer.MAX_VALUE - i, true));
    return resultado;
}
```

---

### 4. Propagación del Ganador

Al registrar un resultado, el ganador sube automáticamente al nodo padre.

**Pseudocódigo:**
```
Metodo PropagarGanador(NodoActual)
    Si nodoActual.parent == null: Retornar
    Si nodoActual.parent.hijoIzquierdo == nodoActual Entonces
        nodoActual.parent.equipo1 = nodoActual.ganador
    Sino
        nodoActual.parent.equipo2 = nodoActual.ganador
Fin-Metodo
```

**Implementación real:**
```java
public void propagarGanador(NodoPartido nodo, Participante ganador) {
    NodoPartido padre = nodo.getPadre();
    if (padre == null) return;
    if (padre.getHijoIzquierdo() == nodo)
        padre.setParticipanteA(ganador);
    else
        padre.setParticipanteB(ganador);
}
```

---

### 5. Registro de Resultado

**Pseudocódigo:**
```
Metodo RegistrarResultado(nodoActual, score1, score2)
    Si score1 == score2: Mostrar "No puede haber empate" · Retornar
    nodoActual.jugado = verdadero
    Si score1 > score2:
        ganador = equipo1 · perdedor = equipo2
    Sino:
        ganador = equipo2 · perdedor = equipo1
    PropagarGanador(nodoActual)
Fin-Metodo
```

---

### 6. Resolución Automática de Byes

**Pseudocódigo:**
```
Metodo ResolverByesAutomaticos(raiz)
    Para cada hoja en ObtenerHojas(raiz):
        Si equipo1 != null Y equipo2 == null:
            ganador = equipo1 · bye = true · PropagarGanador(hoja)
        Si equipo1 == null Y equipo2 != null:
            ganador = equipo2 · bye = true · PropagarGanador(hoja)
Fin-Metodo
```

---

### 7. Obtención del Campeón

**Pseudocódigo:**
```
Metodo ObtenerCampeon(raiz) Retorna Equipo
    Si raiz != null Y raiz.ganador != null:
        Retornar raiz.ganador
    Retornar null
Fin-Metodo
```

---

## Cómo Ejecutar

### Requisitos
- Java 11 o superior
- Sin dependencias externas (no requiere Maven, Gradle ni base de datos)

### Windows (PowerShell)

```powershell
javac -d out src\Main.java src\bracket\motor\*.java src\gestion\*.java src\cli\interfazusuario\*.java src\model\entidades\*.java src\torneo\logica\*.java src\util\helpers\*.java

java -cp out Main
```

### Linux / Mac

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

---

## Ejemplo de Ejecución

```
=== TORNEO ELIMINACION SIMPLE ===
Cantidad de participantes: 4
Nombre participante 1: Alice
Nombre participante 2: Bob
Nombre participante 3: Carol
Nombre participante 4: Dave

=== RONDA 1 ===
R1-P1 | Alice vs Dave  | Ganador: -
R1-P2 | Bob  vs Carol  | Ganador: -

Partidos disponibles:
1) R1-P1 - Alice vs Dave
2) R1-P2 - Bob vs Carol
Selecciona partido: 1
1) Alice
2) Dave
Ganador: 1

...

=== CLASIFICACION FINAL ===
1° Alice
2° Bob
3° Carol
4° Dave
```

---

## Casos de Uso por Cantidad de Participantes

| Participantes | Potencia de 2 | Byes | Partidos R1 | Rondas totales |
|:---:|:---:|:---:|:---:|:---:|
| 2 | 2 | 0 | 1 | 1 |
| 3 | 4 | 1 | 2 | 2 |
| 4 | 4 | 0 | 2 | 2 |
| 5–8 | 8 | 0–3 | 4 | 3 |
| 9–16 | 16 | 0–7 | 8 | 4 |

---

## Decisiones Técnicas

| Decisión | Justificación |
|---|---|
| Árbol binario con nodos enlazados | Refleja naturalmente la estructura de un bracket de eliminación |
| Propagación hacia el padre | Evita recorrer todo el árbol al registrar cada resultado |
| Byes como participantes ficticios | Todos los partidos tienen exactamente 2 participantes — lógica uniforme |
| Construcción bottom-up | Se construyen primero las hojas y luego se arman los nodos padre por ronda |
| Sin persistencia | Enfocado en estructuras de datos en memoria |
| Paquetes por capa | Separación clara entre modelo, lógica, interfaz y utilidades |

---

## Autores

| Nombre | Rol |
|---|---|
| John Faber Florez Vasco | Desarrollo |
| Julian Cano Bustamante | Desarrollo |
| Daniela Cataño Chaves | Desarrollo |

**TÉCNICO PROFESIONAL EN PROGRAMACIÓN DE SISTEMAS DE INFORMACIÓN · DPAS 3 · 2026-1**
