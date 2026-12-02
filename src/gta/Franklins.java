package gta;

public class Franklins extends CharacterTemplate {
    private static final long serialVersionUID = 1L;

    // Franklinam specifisks atribūts
    private int racesWon;

    public Franklins() {
        super("Franklins", 500, 100);
    }

    public int getRacesWon() { return racesWon; }

    @Override
    public String getSpecialCountLabel() { return "Uzvarētas ielu sacensības"; }

    @Override
    public int getSpecialCount() { return racesWon; }

    @Override
    public String getSpecialActionName() {
        return "Piedalīties ielu sacensībās (Ekskluzīvi Franklinam)";
    }

    @Override
    public String useSpecialAction() {
        int money = between(1200, 1800);
        int km = between(20, 40);
        int damage = applyWantedDamage(between(5, 12));
        addMoney(money);
        addKm(km);
        racesWon++;
        boolean died = changeHealth(-damage);

        String msg = "Franklins uzvarēja ielu sacensībās: +" + money + "$, +" + km
                + " km, -" + damage + " veselība.";
        if (died) msg += " Veselība sasniedza 0 - visa nauda zaudēta, veselība atjaunota uz 100!";
        return msg + " " + checkWantedAfterCrime();
    }
}