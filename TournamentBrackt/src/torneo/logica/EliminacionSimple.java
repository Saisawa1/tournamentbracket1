package torneo.logica;

import bracket.motor.Bracket;
import java.util.ArrayList;
import java.util.List;
import model.entidades.NodoPartido;
import model.entidades.Participante;

public class EliminacionSimple {
    private final Bracket bracket;
    private final List<Participante> eliminadosEnOrden = new ArrayList<>();

    public EliminacionSimple(Bracket bracket) {
        this.bracket = bracket;
        registrarEliminadosPorByesIniciales();
    }

    public Bracket getBracket() {
        return bracket;
    }

    public List<Participante> getEliminadosEnOrden() {
        return eliminadosEnOrden;
    }

    public void registrarResultado(NodoPartido partido, Participante ganador) {
        if (partido.getGanador() != null) {
            throw new IllegalStateException("El partido ya tiene resultado");
        }
        Participante a = partido.getParticipanteA();
        Participante b = partido.getParticipanteB();
        if (a == null || b == null) {
            throw new IllegalStateException("Aun no estan definidos ambos participantes");
        }
        if (!ganador.equals(a) && !ganador.equals(b)) {
            throw new IllegalArgumentException("El ganador debe pertenecer al partido");
        }

        Participante perdedor = ganador.equals(a) ? b : a;
        partido.setGanador(ganador);
        partido.setPerdedor(perdedor);
        eliminadosEnOrden.add(perdedor);
        bracket.propagarGanador(partido, ganador);
    }

    public boolean rondaCompleta(int ronda) {
        List<NodoPartido> partidos = bracket.getPartidosPorRonda(ronda);
        if (partidos.isEmpty()) {
            return false;
        }
        for (NodoPartido p : partidos) {
            if (p.getGanador() == null) {
                return false;
            }
        }
        return true;
    }

    public boolean torneoFinalizado() {
        return bracket.getRaiz().getGanador() != null;
    }

    private void registrarEliminadosPorByesIniciales() {
        for (NodoPartido partido : bracket.getPrimeraRonda()) {
            Participante perdedor = partido.getPerdedor();
            if (perdedor != null && perdedor.isBye()) {
                eliminadosEnOrden.add(perdedor);
            }
        }
    }
}
