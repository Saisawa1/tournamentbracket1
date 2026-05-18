package cli.interfazusuario;

import bracket.motor.Bracket;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.entidades.NodoPartido;
import model.entidades.Participante;

public class Visualizador {
    public void imprimirBracket(Bracket bracket) {
        List<NodoPartido> nodos = new ArrayList<>(bracket.getNodos());
        nodos.sort(Comparator.comparingInt(NodoPartido::getRonda)
                .thenComparingInt(n -> extraerNumeroPartido(n.getId())));

        int rondaActual = -1;
        for (NodoPartido n : nodos) {
            if (n.getRonda() != rondaActual) {
                rondaActual = n.getRonda();
                System.out.println();
                System.out.println("=== RONDA " + rondaActual + " ===");
            }
            System.out.println(formatearPartido(n));
        }
        System.out.println();
    }

    public void imprimirClasificacion(List<Participante> clasificacion) {
        System.out.println("=== CLASIFICACION FINAL ===");
        for (int i = 0; i < clasificacion.size(); i++) {
            System.out.println((i + 1) + "° " + clasificacion.get(i).getNombre());
        }
    }

    private String formatearPartido(NodoPartido n) {
        String a = n.getParticipanteA() == null ? "?" : n.getParticipanteA().getNombre();
        String b = n.getParticipanteB() == null ? "?" : n.getParticipanteB().getNombre();
        String ganador = n.getGanador() == null ? "-" : n.getGanador().getNombre();
        return n.getId() + " | " + a + " vs " + b + " | Ganador: " + ganador;
    }

    private int extraerNumeroPartido(String idPartido) {
        int indice = idPartido.indexOf("-P");
        if (indice < 0 || indice + 2 >= idPartido.length()) {
            return Integer.MAX_VALUE;
        }
        try {
            return Integer.parseInt(idPartido.substring(indice + 2));
        } catch (NumberFormatException e) {
            return Integer.MAX_VALUE;
        }
    }
}
