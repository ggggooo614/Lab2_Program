package ru.ifmo.se.pokemon;
import java.util.ArrayList;
import java.util.Arrays;

public final class Roost extends StatusMove {
    public Roost() {

        super(Type.FLYING, 0, 1.0);

    }
    @Override
    protected void applySelfEffects(Pokemon p) {
        double maxHP = p.getStat(Stat.HP);
        double missing = maxHP - p.getHP();
        double heal = Math.min(maxHP / 2.0, missing);

        if (heal > 0) {
            p.setMod(Stat.HP, -(int) Math.round(heal));
        }
    }
    @Override
    protected String describe() {

        return "использует Roost";
    }
}