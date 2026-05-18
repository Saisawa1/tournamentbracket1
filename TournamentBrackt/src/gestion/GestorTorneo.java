package gestion;

import bracket.motor.Bracket;
import java.util.List;
import model.entidades.NodoPartido;
import model.entidades.Participante;
import torneo.logica.ClasificacionFinal;
import torneo.logica.EliminacionSimple;

public class GestorTorneo {
    private EliminacionSimple eliminacionSimple;
    private final ClasificacionFinal clasificacionFinal = new ClasificacionFinal();

    public void iniciar(List<Participante> participantes) {
        Bracket bracket = Bracket.crear(participantes);
        this.eliminacionSimple = new EliminacionSimple(bracket);
    }

    public Bracket getBracket() {
        return eliminacionSimple.getBracket();
    }

    public void registrarResultado(NodoPartido partido, Participante ganador) {
        eliminacionSimple.registrarResultado(partido, ganador);
    }

    public boolean torneoFinalizado() {
        return eliminacionSimple.torneoFinalizado();
    }

    public List<Participante> obtenerClasificacion() {
        return clasificacionFinal.calcular(eliminacionSimple.getBracket());
    }
}
