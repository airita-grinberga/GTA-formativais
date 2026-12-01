package gta;

public class Trevors extends CharacterTemplate {
    private static final long serialVersionUID = 1L;

    // Trevoram specifisks atribūts
    private int massacres;

    public Trevors() {
        super("Trevors", 100, 100);
    }

    // pārraksta kopīgo metodi: Trevors no veikaliem dabū vairāk
    @Override
    protected int storeLoot() {
        return 300;
    }

    public int getMassacres() { return massacres; }

    @Override
    public String getSpecialCountLabel() { return "Slaktiņi bez iemesla"; }

    @Override
    public int getSpecialCount() { return massacres; }

    @Override
    public String getSpecialActionName() {
        return "Noslepkavot daudz cilvēkus bez konkrēta iemesla (Ekskluzīvi Trevoram)";
    }

    @Override
    public String useSpecialAction() {
        int kills = between(15, 35);
        addKills(kills);
        massacres++;
        return "Trevors zaudēja kontroli: +" + kills + " nogalināti.";
    }
}