package gta;

public class Trevors extends CharacterTemplate {
    private static final long serialVersionUID = 1L;

    public Trevors() {
        super("Trevors", 100, 100);
    }

    // pārraksta kopīgo metodi: Trevors no veikaliem dabū vairāk
    @Override
    protected int storeLoot() {
        return 300;
    }

    @Override
    public String getSpecialActionName() {
        return "Noslepkavot daudz cilvēkus bez konkrēta iemesla (Ekskluzīvi Trevoram)";
    }

    @Override
    public String useSpecialAction() {
        addKills(25);
        countSpecial();
        return "Trevors zaudēja kontroli: +25 nogalināti.";
    }
}