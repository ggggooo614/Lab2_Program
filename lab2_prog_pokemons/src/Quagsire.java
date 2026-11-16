import ru.ifmo.se.pokemon.*;

public final class Quagsire extends Wooper {
    public Quagsire(String name,int level){

        super(name, level);
        setStats(95,85,85,65,65,35);

        addMove(new Rock_Tomb());


    }
}
