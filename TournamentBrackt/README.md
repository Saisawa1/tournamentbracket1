# TournamentBrackt

Proyecto base para torneo de eliminacion simple en Java con arquitectura por capas:

- `model/`: entidades puras (`Participante`, `NodoPartido`)
- `bracket/`: motor de seeding, byes y generacion de arbol
- `torneo/`: reglas de eliminacion simple y clasificacion final
- `gestion/` + `cli/`: coordinacion y demo por consola
- `test/`: demos por tamano de bracket (4, 8, 13, 16, 25, 32)
- `util/`: helpers reutilizables
- `docs/`: artefactos de documentacion

## Ejecutar menu

```bash
mvn compile exec:java
```

## Ejecutar demo de tests

```bash
mvn test-compile exec:java -Dexec.mainClass=TestBracket13 -Dexec.classpathScope=test
```
