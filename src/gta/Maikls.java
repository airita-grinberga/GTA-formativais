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
        int money = between(8000, 12000);
        addMoney(money);
        countSpecial();
        return "Maikls aplaupīja banku: +" + money + "$.";
    }
}