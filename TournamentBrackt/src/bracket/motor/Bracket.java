package bracket.motor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.entidades.NodoPartido;
import model.entidades.Participante;

public class Bracket {
    private final NodoPartido raiz;
    private final List<NodoPartido> primeraRonda;
    private final List<NodoPartido> nodos;
    private final List<Participante> participantesIniciales;

    public Bracket(NodoPartido raiz, List<NodoPartido> primeraRonda, List<NodoPartido> nodos,
            List<Participante> participantesIniciales) {
        this.raiz = raiz;
        this.primeraRonda = primeraRonda;
        this.nodos = nodos;
        this.participantesIniciales = participantesIniciales;
    }

    public static Bracket crear(List<Participante> participantes) {
        Seeding seeding = new Seeding();
        ManejoByes manejoByes = new ManejoByes();
        GeneradorBracket generador = new GeneradorBracket();

        List<Participante> ordenados = seeding.ordenarPorSeed(participantes);
        List<Participante> completados = manejoByes.completarConByes(ordenados);
        Bracket bracket = generador.generar(completados);
        bracket.resolverByesIniciales();
        return bracket;
    }

    public NodoPartido getRaiz() {
        return raiz;
    }

    public List<NodoPartido> getPrimeraRonda() {
        return Collections.unmodifiableList(primeraRonda);
    }

    public List<NodoPartido> getNodos() {
        return Collections.unmodifiableList(nodos);
    }

    public List<Participante> getParticipantesIniciales() {
        return Collections.unmodifiableList(participantesIniciales);
    }

    public List<NodoPartido> getPartidosPorRonda(int ronda) {
        List<NodoPartido> resultado = new ArrayList<>();
        for (NodoPartido nodo : nodos) {
            if (nodo.getRonda() == ronda) {
                resultado.add(nodo);
            }
        }
        return resultado;
    }

    void resolverByesIniciales() {
        for (NodoPartido nodo : primeraRonda) {
            Participante a = nodo.getParticipanteA();
            Participante b = nodo.getParticipanteB();
            if (a == null || b == null || nodo.getGanador() != null) {
                continue;
            }
            if (a.isBye() && !b.isBye()) {
                nodo.setGanador(b);
                nodo.setPerdedor(a);
                propagarGanador(nodo, b);
            } else if (b.isBye() && !a.isBye()) {
                nodo.setGanador(a);
                nodo.setPerdedor(b);
                propagarGanador(nodo, a);
            }
        }
    }

    public void propagarGanador(NodoPartido nodo, Participante ganador) {
        NodoPartido padre = nodo.getPadre();
        if (padre == null) {
            return;
        }
        if (padre.getHijoIzquierdo() == nodo) {
            padre.setParticipanteA(ganador);
        } else {
            padre.setParticipanteB(ganador);
        }
    }
}
