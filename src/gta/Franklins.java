package gta;

public class Franklins extends CharacterTemplate {
    private static final long serialVersionUID = 1L;

    public Franklins() {
        super("Franklins", 500, 100);
    }

    @Override
    public String getSpecialActionName() {
        return "Piedalīties ielu sacensībās (Ekskluzīvi Franklinam)";
    }

    @Override
    public String useSpecialAction() {
        int money = between(1200, 1800);
        int km = between(20, 40);
        addMoney(money);
        addKm(km);
        countSpecial();
        return "Franklins uzvarēja ielu sacensībās: +" + money + "$, +" + km + " km.";
    }
}