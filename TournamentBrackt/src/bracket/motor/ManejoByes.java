package bracket.motor;

import java.util.ArrayList;
import java.util.List;
import model.entidades.Participante;

public class ManejoByes {
    public int siguientePotenciaDeDos(int n) {
        int potencia = 1;
        while (potencia < n) {
            potencia *= 2;
        }
        return potencia;
    }

    public List<Participante> completarConByes(List<Participante> ordenados) {
        List<Participante> resultado = new ArrayList<>(ordenados);
        int objetivo = siguientePotenciaDeDos(ordenados.size());
        int faltantes = objetivo - ordenados.size();
        for (int i = 1; i <= faltantes; i++) {
            resultado.add(new Participante("BYE-" + i, Integer.MAX_VALUE - i, true));
        }
        return resultado;
    }
}
