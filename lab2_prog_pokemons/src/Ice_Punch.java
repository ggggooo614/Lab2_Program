import ru.ifmo.se.pokemon.*;

public final class Ice_Punch extends PhysicalMove{
    public Ice_Punch(){
        super(Type.ICE, 75,1.0);
    }
    @Override
    protected void applyOppEffects(Pokemon p){
    if (!p.hasType(Type.ICE));
        p.setCondition(new Effect().chance(1.0).condition(Status.FREEZE).attack(0));
        }

    @Override
    protected String describe(){
        return "использует Ice Punch";
    }

}
