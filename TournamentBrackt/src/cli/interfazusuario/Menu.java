package cli.interfazusuario;

import gestion.GestorTorneo;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.entidades.NodoPartido;
import model.entidades.Participante;
import util.helpers.Validador;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final Visualizador visualizador = new Visualizador();
    private final GestorTorneo gestor = new GestorTorneo();

    public void iniciar() {
        System.out.println("=== TORNEO ELIMINACION SIMPLE ===");
        int cantidad = Validador.leerEnteroPositivo(scanner, "Cantidad de participantes: ");
        List<Participante> participantes = capturarParticipantes(cantidad);
        gestor.iniciar(participantes);

        while (!gestor.torneoFinalizado()) {
            visualizador.imprimirBracket(gestor.getBracket());
            NodoPartido partido = seleccionarPartidoPendiente();
            Participante ganador = seleccionarGanador(partido);
            gestor.registrarResultado(partido, ganador);
        }

        visualizador.imprimirBracket(gestor.getBracket());
        visualizador.imprimirClasificacion(gestor.obtenerClasificacion());
    }

    private List<Participante> capturarParticipantes(int cantidad) {
        List<Participante> lista = new ArrayList<>();
        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Nombre participante " + i + ": ");
            String nombre = scanner.nextLine().trim();
            if (nombre.isEmpty()) {
                nombre = "Participante-" + i;
            }
            lista.add(new Participante(nombre, i));
        }
        return lista;
    }

    private NodoPartido seleccionarPartidoPendiente() {
        List<NodoPartido> candidatos = new ArrayList<>();
        for (NodoPartido n : gestor.getBracket().getNodos()) {
            if (n.getGanador() == null && n.getParticipanteA() != null && n.getParticipanteB() != null) {
                candidatos.add(n);
            }
        }
        candidatos.sort((a, b) -> {
            int rondaCmp = Integer.compare(a.getRonda(), b.getRonda());
            if (rondaCmp != 0) {
                return rondaCmp;
            }
            return Integer.compare(extraerNumeroPartido(a.getId()), extraerNumeroPartido(b.getId()));
        });

        System.out.println("Partidos disponibles:");
        for (int i = 0; i < candidatos.size(); i++) {
            NodoPartido p = candidatos.get(i);
            System.out.println((i + 1) + ") " + p.getId() + " - " + p.getParticipanteA().getNombre() + " vs "
                    + p.getParticipanteB().getNombre());
        }

        int idx = Validador.leerEnteroEnRango(scanner, "Selecciona partido: ", 1, candidatos.size()) - 1;
        return candidatos.get(idx);
    }

    private Participante seleccionarGanador(NodoPartido partido) {
        System.out.println("1) " + partido.getParticipanteA().getNombre());
        System.out.println("2) " + partido.getParticipanteB().getNombre());
        int opcion = Validador.leerEnteroEnRango(scanner, "Ganador: ", 1, 2);
        return opcion == 1 ? partido.getParticipanteA() : partido.getParticipanteB();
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
