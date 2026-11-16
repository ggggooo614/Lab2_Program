import ru.ifmo.se.pokemon.*;

public class Lombre extends Latad {
    public Lombre(String name, int level) {

        super(name, level);
        setStats(60, 50, 50, 60, 70, 50);

        addMove(new Fury_Swipes());
    }
}
