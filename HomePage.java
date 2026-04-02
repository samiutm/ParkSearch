import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {
    public static String campus;

    public HomePage() {
        super("ParkSearch");
        setSize(560, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel page = UITheme.createPagePanel();
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        content.add(buildHeroSection());
        content.add(Box.createRigidArea(new Dimension(0, 20)));
        content.add(buildActionSection());
        content.add(Box.createVerticalGlue());

        page.add(content, BorderLayout.CENTER);
        add(page);
    }

    private JPanel buildHeroSection() {
        JPanel hero = UITheme.createHeroPanel(new FlowLayout());
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));

        ImageIcon logoIcon = new ImageIcon("logo.png");
        JLabel imageLabel = new JLabel(logoIcon);
        imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel eyebrow = new JLabel("Parking dashboard");
        eyebrow.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        eyebrow.setForeground(new Color(165, 214, 220));
        eyebrow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = UITheme.createHeroTitle("Plan campus parking without the old-school clutter.");
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel body = UITheme.createHeroBody("Choose a campus, check row availability, and keep the lots you care about close at hand.");
        body.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel campusChip = new JLabel(getCampusStatusText());
        campusChip.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        campusChip.setForeground(UITheme.TEXT_ON_DARK);
        campusChip.setBorder(UITheme.createChipBorder());
        campusChip.setAlignmentX(Component.LEFT_ALIGNMENT);

        hero.add(imageLabel);
        hero.add(Box.createRigidArea(new Dimension(0, 18)));
        hero.add(eyebrow);
        hero.add(Box.createRigidArea(new Dimension(0, 10)));
        hero.add(title);
        hero.add(Box.createRigidArea(new Dimension(0, 10)));
        hero.add(body);
        hero.add(Box.createRigidArea(new Dimension(0, 18)));
        hero.add(campusChip);
        hero.setAlignmentX(Component.CENTER_ALIGNMENT);
        return hero;
    }

    private JPanel buildActionSection() {
        JPanel actions = UITheme.createSurfacePanel(new FlowLayout());
        actions.setLayout(new BoxLayout(actions, BoxLayout.Y_AXIS));
        actions.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sectionTitle = UITheme.createTitleLabel("Start here");
        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel sectionBody = UITheme.createBodyLabel("Keep the primary action up front, then jump into lots or your saved rows.");
        sectionBody.setAlignmentX(Component.LEFT_ALIGNMENT);

        StyledButton chooseCampus = new StyledButton("Choose Campus", StyledButton.Variant.PRIMARY);
        chooseCampus.setAlignmentX(Component.LEFT_ALIGNMENT);
        chooseCampus.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        JPanel quickActions = new JPanel(new GridLayout(1, 2, 16, 0));
        quickActions.setOpaque(false);
        quickActions.setAlignmentX(Component.LEFT_ALIGNMENT);
        quickActions.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        StyledButton viewParkingLot = new StyledButton("View Parking Lot");
        StyledButton watchlistButton = new StyledButton("Watchlist");
        quickActions.add(viewParkingLot);
        quickActions.add(watchlistButton);

        StyledButton logoutButton = new StyledButton("Logout", StyledButton.Variant.GHOST);
        logoutButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoutButton.setMaximumSize(new Dimension(148, 48));

        chooseCampus.addActionListener(e -> {
            dispose();
            CampusSelector.showPanel();
        });

        viewParkingLot.addActionListener(e -> {
            if (Main.getSelectedCampus() == null) {
                JOptionPane.showMessageDialog(this, "Please select a campus first!");
                return;
            }
            dispose();
            ParkingLotViewerUTM.showPanel();
        });

        watchlistButton.addActionListener(e -> {
            dispose();
            Watchlist.showPanel(campus);
        });

        logoutButton.addActionListener(e -> {
            dispose();
            System.exit(0);
        });

        actions.add(sectionTitle);
        actions.add(Box.createRigidArea(new Dimension(0, 8)));
        actions.add(sectionBody);
        actions.add(Box.createRigidArea(new Dimension(0, 24)));
        actions.add(chooseCampus);
        actions.add(Box.createRigidArea(new Dimension(0, 16)));
        actions.add(quickActions);
        actions.add(Box.createRigidArea(new Dimension(0, 18)));
        actions.add(logoutButton);

        return actions;
    }

    private String getCampusStatusText() {
        String selectedCampus = Main.getSelectedCampus();
        if (selectedCampus == null) {
            return "No campus selected";
        }
        return "Current campus: " + selectedCampus;
    }
}
