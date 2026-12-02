package gta;

import java.io.Serializable;
import java.util.Random;

/**
 * Varoņa šablons. Satur visu, kas kopīgs visiem varoņiem.
 * Abstract => nevar izveidot objektu tieši (new CharacterTemplate() nedarbosies),
 * to var tikai mantot (Franklins, Maikls, Trevors).
 */
public abstract class CharacterTemplate implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int MAX_HEALTH = 100;
    private static final Random RANDOM = new Random(); // static => netiek serializēts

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

    // Meklēšanas līmenis (0-5 zvaigznes) katram varonim tiek glabāts atsevišķi.
    private int wantedLevel;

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
    public int getWantedLevel()      { return wantedLevel; }

    /** Attēlo meklēšanas līmeni ar piecām zvaigznēm. */
    public String getWantedStarsDisplay() {
        return "★".repeat(wantedLevel) + "☆".repeat(5 - wantedLevel)
                + " (" + wantedLevel + "/5)";
    }

    // ---------- aizsargātie palīgi (pieejami tikai apakšklasēm) ----------
    protected void addMoney(int amount)  { money += amount; }
    protected void addKills(int amount)  { kills += amount; }
    protected void addKm(int amount)     { kmDriven += amount; }

    /**
     * Maina veselību (0-100). Ja veselība nokrīt līdz 0, nauda tiek zaudēta,
     * bet veselība atgriežas uz 100. Atgriež true, ja varonis "nomira".
     */
    protected boolean changeHealth(int delta) {
        health = Math.max(0, Math.min(MAX_HEALTH, health + delta));
        if (health == 0) {
            money = 0;
            health = MAX_HEALTH;
            return true;
        }
        return false;
    }

    /** Nejaušs skaitlis no min līdz max (abi ieskaitot). */
    protected static int between(int min, int max) {
        return RANDOM.nextInt(max - min + 1) + min;
    }

    /**
     * Aprēķina nozieguma radīto kaitējumu. Katra meklēšanas zvaigzne
     * palielina saņemto kaitējumu par 15%.
     */
    protected int applyWantedDamage(int baseDamage) {
        return (int) Math.round(baseDamage * (1.0 + wantedLevel * 0.15));
    }

    /**
     * Pēc nozieguma nejauši pārbauda, vai policija ir pamanījusi varoni.
     * Jo vairāk zvaigžņu jau ir, jo lielāka iespēja iegūt nākamo zvaigzni.
     */
    protected String checkWantedAfterCrime() {
        int detectionChance = Math.min(75, 35 + wantedLevel * 8);

        if (between(1, 100) <= detectionChance) {
            if (wantedLevel < 5) {
                wantedLevel++;
                return "Policija pamanīja " + name + "! Meklēšanas līmenis: "
                        + getWantedStarsDisplay() + ".";
            }
            return "Policija joprojām meklē " + name + " (maksimālais līmenis: 5/5).";
        }

        return "Noziegums palika nepamanīts.";
    }

    /** Mēģina paslēpties no policijas un samazināt meklēšanas līmeni. */
    public String hideFromCops() {
        if (wantedLevel == 0) {
            return name + " nav meklēšanā. Nav nepieciešams slēpties.";
        }

        // Pie lielāka meklēšanas līmeņa paslēpties ir grūtāk: 1 zvaigzne = 70%, 5 = 30%.
        int escapeChance = 80 - wantedLevel * 10;
        if (between(1, 100) <= escapeChance) {
            int oldLevel = wantedLevel;
            // Dažreiz izdodas pilnībā pazust no policijas redzesloka.
            if (between(1, 100) <= 20) {
                wantedLevel = 0;
                return name + " veiksmīgi paslēpās no policijas! Visas meklēšanas zvaigznes ir zaudētas.";
            }

            int reduction = between(1, 2);
            wantedLevel = Math.max(0, wantedLevel - reduction);
            if (wantedLevel == 0) {
                return name + " veiksmīgi paslēpās no policijas! Meklēšanas līmenis ir zaudēts.";
            }
            return name + " izdevās paslēpties! Meklēšanas līmenis samazinājās no "
                    + oldLevel + " uz " + wantedLevel + " zvaigznēm ("
                    + getWantedStarsDisplay() + ").";
        }

        return name + " neizdevās paslēpties no policijas. Meklēšanas līmenis paliek "
                + getWantedStarsDisplay() + ".";
    }

    /** Pārrakstāms: vidējā summa, ko dod veikala aplaupīšana (tiek vēl nejauši mainīta ±20%). */
    protected int storeLoot() { return 200; }

    // ---------- KOPĪGĀS metodes ----------
    public String robStore() {
        int base = storeLoot();
        int loot = between(base * 8 / 10, base * 12 / 10);
        int damage = applyWantedDamage(between(10, 20));
        int newKills = between(1, 2);
        addMoney(loot);
        addKills(newKills);
        boolean died = changeHealth(-damage);
        robStoreCount++;
        String msg = name + " aplaupīja veikalu: +" + loot + "$, -" + damage
                + " veselība, +" + newKills + " nogalināti.";
        if (died) msg += " Veselība sasniedza 0 - visa nauda zaudēta, veselība atjaunota uz 100!";
        return msg + " " + checkWantedAfterCrime();
    }

    public String driveToShoeStore() {
        int cost = between(70, 90);
        if (money < cost) {
            return "Nepietiek naudas (vajag " + cost + "$).";
        }
        int km = between(3, 7);
        money -= cost;
        addKm(km);
        shoeStoreCount++;
        return name + " aizbrauca uz kurpju veikalu: -" + cost + "$, +" + km + " km.";
    }

    public String takeIbuprofen() {
        if (health >= MAX_HEALTH) {
            return "Veselība jau ir pilna.";
        }
        int cost = between(15, 25);
        if (money < cost) {
            return "Nepietiek naudas (vajag " + cost + "$).";
        }
        int heal = between(20, 30);
        money -= cost;
        changeHealth(heal);
        ibuprofenCount++;
        return name + " iedzēra ibumetīnu: -" + cost + "$, +" + heal + " veselība.";
    }

    // ---------- UNIKĀLĀ darbība: katrs varonis to realizē savādāk ----------
    public abstract String getSpecialActionName();
    public abstract String useSpecialAction();

    // Katram varonim ir SAVS unikālās darbības skaitītājs (savs nosaukums un savs lauks)
    public abstract String getSpecialCountLabel();
    public abstract int getSpecialCount();
}