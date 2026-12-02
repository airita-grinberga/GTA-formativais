package gta;

public class Maikls extends CharacterTemplate {
    private static final long serialVersionUID = 1L;

    // Maiklam specifisks atribūts
    private int banksRobbed;

    public Maikls() {
        super("Maikls", 2000, 100);
    }

    public int getBanksRobbed() { return banksRobbed; }

    @Override
    public String getSpecialCountLabel() { return "Aplaupītas bankas"; }

    @Override
    public int getSpecialCount() { return banksRobbed; }

    @Override
    public String getSpecialActionName() {
        return "Aplaupīt banku (Ekskluzīvi Maiklam)";
    }

    @Override
    public String useSpecialAction() {
        int money = between(8000, 12000);
        addMoney(money);
        banksRobbed++;
        return "Maikls aplaupīja banku: +" + money + "$.";
    }
}