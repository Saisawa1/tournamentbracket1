package torneo.logica;

import bracket.motor.Bracket;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.entidades.NodoPartido;
import model.entidades.Participante;

public class ClasificacionFinal {
    public List<Participante> calcular(Bracket bracket) {
        List<Participante> posiciones = new ArrayList<>();
        NodoPartido finalNodo = bracket.getRaiz();
        if (finalNodo.getGanador() == null) {
            return posiciones;
        }

        posiciones.add(finalNodo.getGanador());
        if (finalNodo.getPerdedor() != null && !finalNodo.getPerdedor().isBye()) {
            posiciones.add(finalNodo.getPerdedor());
        }

        Map<Integer, List<Participante>> perdedoresPorRonda = new LinkedHashMap<>();
        for (NodoPartido nodo : bracket.getNodos()) {
            if (nodo.getPerdedor() != null && !nodo.getPerdedor().isBye() && nodo != finalNodo) {
                perdedoresPorRonda.computeIfAbsent(nodo.getRonda(), r -> new ArrayList<>()).add(nodo.getPerdedor());
            }
        }

        List<Integer> rondas = new ArrayList<>(perdedoresPorRonda.keySet());
        rondas.sort(Comparator.reverseOrder());
        for (Integer ronda : rondas) {
            posiciones.addAll(perdedoresPorRonda.get(ronda));
        }
        return posiciones;
    }
}
