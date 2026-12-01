package gta;

public class Maikls extends CharacterTemplate {
    private static final long serialVersionUID = 1L;

    public Maikls() {
        super("Maikls", 2000, 100);
    }

    @Override
    public String getSpecialActionName() {
        return "Aplaupīt banku (Ekskluzīvi Maiklam)";
    }

    @Override
    public String useSpecialAction() {
        addMoney(10000);
        countSpecial();
        return "Maikls aplaupīja banku: +10000$.";
    }
}