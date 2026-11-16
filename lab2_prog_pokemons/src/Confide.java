import ru.ifmo.se.pokemon.*;

public final class Confide extends StatusMove {
    public Confide() {
        super(Type.WATER, 80, 1.0);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {

        p.setMod(Stat.SPECIAL_ATTACK,-1);

    }

    @Override
    protected String describe(){
        return "использует Confide";
    }

}