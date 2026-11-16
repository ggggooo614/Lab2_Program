import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

class Wooper extends Pokemon {
    public Wooper(String name, int level) {
        super(name, level);
        setType(Type.WATER, Type.GROUND);
        setStats(55, 45, 45, 25, 25, 15);
        addMove(new Waterfall());
        addMove(new Rest());
        addMove(new Amnesia());
    }
}
