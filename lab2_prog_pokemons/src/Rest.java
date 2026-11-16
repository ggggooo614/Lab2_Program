import ru.ifmo.se.pokemon.*;

public final class Rest extends StatusMove {
    public Rest() {
        super(Type.NORMAL, 0, 1.0);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {

        p.setCondition(new Effect().condition(Status.SLEEP).turns(2));

        int healAmount = (int) Math.round(p.getStat(Stat.HP) - p.getHP());
        p.setMod(Stat.HP, -healAmount);
    }

    @Override
    protected String describe() {
        return "использует Rest";
    }
}