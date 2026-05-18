package bracket.motor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.entidades.Participante;

public class Seeding {
    public List<Participante> ordenarPorSeed(List<Participante> participantes) {
        List<Participante> copia = new ArrayList<>(participantes);
        copia.sort(Comparator.comparingInt(Participante::getSeed));
        return copia;
    }
}
