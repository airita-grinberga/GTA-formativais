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
        addMoney(1500);
        addKm(30);
        countSpecial();
        return "Franklins uzvarēja ielu sacensībās: +1500$, +30 km.";
    }
}