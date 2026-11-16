import ru.ifmo.se.pokemon.*;

public class Latad extends Pokemon {

    public Latad(String name, int level) {
        super(name, level);
        setType(Type.WATER, Type.GRASS);
        setStats(55, 45, 45, 25, 25, 15);

        addMove(new Astonish());
        addMove(new Confide());


    }
}
