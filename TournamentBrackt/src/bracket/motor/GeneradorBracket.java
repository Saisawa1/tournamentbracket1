package bracket.motor;

import java.util.ArrayList;
import java.util.List;
import model.entidades.NodoPartido;
import model.entidades.Participante;

public class GeneradorBracket {
    public Bracket generar(List<Participante> participantes) {
        int total = participantes.size();
        int partidosRonda1 = total / 2;
        List<NodoPartido> primeraRonda = new ArrayList<>();
        List<NodoPartido> todosLosNodos = new ArrayList<>();

        for (int i = 0; i < partidosRonda1; i++) {
            NodoPartido nodo = new NodoPartido("R1-P" + (i + 1), 1);
            nodo.setParticipanteA(participantes.get(i));
            nodo.setParticipanteB(participantes.get(total - 1 - i));
            primeraRonda.add(nodo);
            todosLosNodos.add(nodo);
        }

        List<NodoPartido> rondaActual = primeraRonda;
        int ronda = 2;
        while (rondaActual.size() > 1) {
            List<NodoPartido> siguiente = new ArrayList<>();
            for (int i = 0; i < rondaActual.size(); i += 2) {
                NodoPartido padre = new NodoPartido("R" + ronda + "-P" + (i / 2 + 1), ronda);
                NodoPartido izquierdo = rondaActual.get(i);
                NodoPartido derecho = rondaActual.get(i + 1);
                padre.setHijoIzquierdo(izquierdo);
                padre.setHijoDerecho(derecho);
                izquierdo.setPadre(padre);
                derecho.setPadre(padre);
                siguiente.add(padre);
                todosLosNodos.add(padre);
            }
            rondaActual = siguiente;
            ronda++;
        }

        return new Bracket(rondaActual.get(0), primeraRonda, todosLosNodos, participantes);
    }
}
