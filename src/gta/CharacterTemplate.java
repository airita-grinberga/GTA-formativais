package gta;

import java.io.Serializable;

/**
 * Varoņa šablons. Satur visu, kas kopīgs visiem varoņiem.
 * Abstract => nevar izveidot objektu tieši (new CharacterTemplate() nedarbosies),
 * to var tikai mantot (Franklins, Maikls, Trevors).
 */
public abstract class CharacterTemplate implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int MAX_HEALTH = 100;

    // ENKAPSULĀCIJA: visi dati ir private, ārpus klases tos var mainīt tikai ar metodēm
    private final String name;
    private int money;
    private int health;
    private int kills;
    private int kmDriven;

    // cik reižu katra darbība izpildīta
    private int robStoreCount;
    private int shoeStoreCount;
    private int ibuprofenCount;
    private int specialCount;

    protected CharacterTemplate(String name, int startMoney, int startHealth) {
        this.name = name;
        this.money = startMoney;
        this.health = Math.max(0, Math.min(MAX_HEALTH, startHealth));
    }

    // ---------- getteri (tikai lasīšana) ----------
    public String getName()          { return name; }
    public int getMoney()            { return money; }
    public int getHealth()           { return health; }
    public int getKills()            { return kills; }
    public int getKmDriven()         { return kmDriven; }
    public int getRobStoreCount()    { return robStoreCount; }
    public int getShoeStoreCount()   { return shoeStoreCount; }
    public int getIbuprofenCount()   { return ibuprofenCount; }
    public int getSpecialCount()     { return specialCount; }

    // ---------- aizsargātie palīgi (pieejami tikai apakšklasēm) ----------
    protected void addMoney(int amount)  { money += amount; }
    protected void addKills(int amount)  { kills += amount; }
    protected void addKm(int amount)     { kmDriven += amount; }
    protected void countSpecial()        { specialCount++; }

    /** Maina veselību (0-100). Ja veselība nokrīt līdz 0, nauda tiek zaudēta. */
    protected void changeHealth(int delta) {
        int before = health;
        health = Math.max(0, Math.min(MAX_HEALTH, health + delta));
        if (before > 0 && health == 0) {
            money = 0;
        }
    }

    /** Pārrakstāms: cik naudas dod veikala aplaupīšana. */
    protected int storeLoot() { return 200; }

    // ---------- KOPĪGĀS metodes ----------
    public String robStore() {
        int loot = storeLoot();
        addMoney(loot);
        addKills(1);
        changeHealth(-15);
        robStoreCount++;
        String msg = name + " aplaupīja veikalu: +" + loot + "$, -15 veselība, +1 nogalināts.";
        if (health == 0) msg += " Veselība sasniedza 0 - visa nauda zaudēta!";
        return msg;
    }

    public String driveToShoeStore() {
        final int cost = 80;
        if (money < cost) {
            return "Nepietiek naudas (vajag " + cost + "$).";
        }
        money -= cost;
        addKm(5);
        shoeStoreCount++;
        return name + " aizbrauca uz kurpju veikalu: -" + cost + "$, +5 km.";
    }

    public String takeIbuprofen() {
        final int cost = 20;
        if (health >= MAX_HEALTH) {
            return "Veselība jau ir pilna.";
        }
        if (money < cost) {
            return "Nepietiek naudas (vajag " + cost + "$).";
        }
        money -= cost;
        changeHealth(25);
        ibuprofenCount++;
        return name + " iedzēra ibumetīnu: -" + cost + "$, +25 veselība.";
    }

    // ---------- UNIKĀLĀ darbība: katrs varonis to realizē savādāk ----------
    public abstract String getSpecialActionName();
    public abstract String useSpecialAction();
}