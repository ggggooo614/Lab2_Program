import ru.ifmo.se.pokemon.*;

public final class Fury_Swipes extends PhysicalMove {

    public Fury_Swipes() {
        super(Type.NORMAL, 18, 0.8);
    }

    private int remaining = 0;

    @Override
    protected boolean checkAccuracy(Pokemon att, Pokemon def) {
        if (remaining <= 0) {
            double roll = Math.random();
            if (roll < 0.375) hits = 2;
            else if (roll < 0.75) hits = 3;
            else if (roll < 0.875) hits = 4;
            else hits = 5;
            remaining = hits;
        }
        remaining--;
        return super.checkAccuracy(att, def);
    }

    @Override
    protected String describe() {
        return "применяет Fury Swipes";
    }
}
