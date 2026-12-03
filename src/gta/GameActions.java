package gta;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

import javax.swing.*;

/** Spēles logs: izvēlas varoni no saraksta, redz datus un izpilda darbības. */
public class GameActions {

    private final User user;
    private final ArrayList<User> users;
    private final String fileName;

    private CharacterTemplate current;

    private final JComboBox<String> combo = new JComboBox<>(
            new String[] { "Izvēlies varoni...", "Franklins", "Maikls", "Trevors" });
    private final JLabel stats = new JLabel(" ");
    private final JLabel message = new JLabel(" ");
    private final JButton robBtn = new JButton("Aplaupīt veikalu");
    private final JButton shoeBtn = new JButton("Aizbraukt uz kurpju veikalu");
    private final JButton ibuBtn = new JButton("Iedzert ibumetīnu");
    private final JButton specialBtn = new JButton("-");
    private final JButton hideBtn = new JButton("Paslēpties no policijas");
    private final JButton logoutBtn = new JButton("Atslēgties");
    private JFrame frame;

    private final CountDownLatch logoutLatch = new CountDownLatch(1);
    
    private GameActions(User user, ArrayList<User> users, String fileName) {
        this.user = user;
        this.users = users;
        this.fileName = fileName;
        build();
    }

    /** Šo izsauc no GrandTheftAutoV pēc veiksmīgas pieslēgšanās. */
    public static void open(User user, ArrayList<User> users, String fileName) {
    	try {
        GameActions game = new GameActions(user, users, fileName);
        game.logoutLatch.await();
    	}catch(InterruptedException e) {
    		Thread.currentThread().interrupt();
    	}
    }

    private void build() {
        frame = new JFrame("GTA V - " + user.getUsername());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        top.add(new JLabel("Varonis:"), BorderLayout.WEST);
        top.add(combo, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        center.add(stats, BorderLayout.CENTER);
        center.add(message, BorderLayout.SOUTH);

        JPanel buttons = new JPanel(new GridLayout(6, 1, 5, 5));
        buttons.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        buttons.add(robBtn);
        buttons.add(shoeBtn);
        buttons.add(ibuBtn);
        buttons.add(specialBtn);
        buttons.add(hideBtn);
        buttons.add(logoutBtn);

        frame.add(top, BorderLayout.NORTH);
        frame.add(center, BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);

        combo.addActionListener(e -> selectCharacter());
        robBtn.addActionListener(e -> act(current.robStore()));
        shoeBtn.addActionListener(e -> act(current.driveToShoeStore()));
        ibuBtn.addActionListener(e -> act(current.takeIbuprofen()));
        specialBtn.addActionListener(e -> act(current.useSpecialAction()));
        hideBtn.addActionListener(e -> act(current.hideFromCops()));

        logoutBtn.addActionListener(e -> logout());

        setButtonsEnabled(false);
        frame.setSize(480, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /** Saglabā datus, aizver spēles logu un atgriežas sākuma izvēlnē. */
    private void logout() {
        Serialization.Serialize(users, fileName);
        frame.dispose();
        logoutLatch.countDown();
    }

    private void selectCharacter() {
        switch (combo.getSelectedIndex()) {
            case 1 -> current = user.getFranklins();
            case 2 -> current = user.getMaikls();
            case 3 -> current = user.getTrevors();
            default -> current = null;
        }
        if (current == null) {
            setButtonsEnabled(false);
            stats.setText(" ");
            message.setText(" ");
            return;
        }
        specialBtn.setText(current.getSpecialActionName());
        setButtonsEnabled(true);
        message.setText(" ");
        refresh();
    }

    private void act(String result) {
        message.setText("<html>" + result + "</html>");
        Serialization.Serialize(users, fileName); // saglabā uzreiz, lai dati nepazustu
        refresh();
    }

    private void refresh() {
        CharacterTemplate c = current;
        hideBtn.setEnabled(c.getWantedLevel() > 0);
        stats.setText("<html><table cellpadding='2'>"
                + row("Nauda", c.getMoney() + "$")
                + row("Veselība", c.getHealth() + " / 100")
                + row("Meklēšanas līmenis", c.getWantedStarsDisplay())
                + row("Nogalināti", String.valueOf(c.getKills()))
                + row("Nobraukti km", String.valueOf(c.getKmDriven()))
                + "<tr><td colspan='2'><hr></td></tr>"
                + row("Veikali aplaupīti", c.getRobStoreCount() + " x")
                + row("Kurpju veikalā", c.getShoeStoreCount() + " x")
                + row("Ibumetīns iedzerts", c.getIbuprofenCount() + " x")
                + row(c.getSpecialCountLabel(), c.getSpecialCount() + " x")
                + "</table></html>");
    }

    private static String row(String label, String value) {
        return "<tr><td>" + label + ":</td><td><b>" + value + "</b></td></tr>";
    }

    private void setButtonsEnabled(boolean on) {
        robBtn.setEnabled(on);
        shoeBtn.setEnabled(on);
        ibuBtn.setEnabled(on);
        specialBtn.setEnabled(on);
        hideBtn.setEnabled(on && current != null && current.getWantedLevel() > 0);
    }
}
