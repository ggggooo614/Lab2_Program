import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

class Buzzwole extends Pokemon {
    public Buzzwole(String name, int level) {
        super(name, level);
        setType(Type.BUG, Type.FIGHTING);
        setStats(107, 139, 139, 53, 53, 79);
        addMove(new Ice_Punch());
        addMove(new Roost());
        addMove(new Rock_Slide());
        addMove(new Comet_Punch());
    }
}
