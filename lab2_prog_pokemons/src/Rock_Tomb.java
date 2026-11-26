import ru.ifmo.se.pokemon.*;


public final class Rock_Tomb extends PhysicalMove{
    public Rock_Tomb() {
        super(Type.ROCK, 60, 0.95);
    }

    @Override
    protected void applyOppEffects(Pokemon p){

        p.setMod(Stat.SPEED,-1);

    }

    @Override
    protected String describe(){
        return "использует Rock Tomb";
    }

}
