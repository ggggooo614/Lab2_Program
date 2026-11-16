import ru.ifmo.se.pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        Pokemon p1 = new Lombre("Roma", 1);
        Pokemon p2 = new Buzzwole("Nika", 1);
        Pokemon p3 = new Latad("Liza", 1);

        Pokemon p4 = new Ludicolo("Lida", 1);
        Pokemon p5 = new Quagsire("Qosta", 1);
        Pokemon p6 = new Wooper("Vova", 1);

        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);

        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);

        b.go();
    }

}
