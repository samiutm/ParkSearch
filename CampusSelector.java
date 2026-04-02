import javax.swing.*;
import java.awt.*;

public class CampusSelector extends JFrame {
    public CampusSelector() {
        super("Campus Selector");
        setSize(560, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel page = UITheme.createPagePanel();
        JPanel wrapper = new JPanel();
        wrapper.setOpaque(false);
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));

        wrapper.add(Box.createVerticalGlue());
        wrapper.add(buildCampusCard());
        wrapper.add(Box.createVerticalGlue());

        page.add(wrapper, BorderLayout.CENTER);
        add(page);
    }

    private JPanel buildCampusCard() {
        JPanel card = UITheme.createSurfacePanel(new BorderLayout(0, 24));
        card.setMaximumSize(new Dimension(480, 420));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = UITheme.createTitleLabel("Choose your campus");
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel body = UITheme.createBodyLabel("Keep this simple: select a campus first, then move into the parking viewer.");
        body.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(title);
        header.add(Box.createRigidArea(new Dimension(0, 8)));
        header.add(body);

        JPanel campusGrid = new JPanel(new GridLayout(1, 2, 16, 0));
        campusGrid.setOpaque(false);

        StyledButton campus1 = new StyledButton("UTM", StyledButton.Variant.PRIMARY);
        StyledButton campus2 = new StyledButton("UTSC");
        campusGrid.add(campus1);
        campusGrid.add(campus2);

        StyledButton backButton = new StyledButton("Back", StyledButton.Variant.GHOST);
        backButton.setPreferredSize(new Dimension(120, 48));
        backButton.setMaximumSize(new Dimension(120, 48));

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        footer.setOpaque(false);
        footer.add(backButton);

        campus1.addActionListener(e -> {
            Main.setSelectedCampus("UTM");
            dispose();
            ParkingLotViewerUTM.showPanel();
        });

        campus2.addActionListener(e -> {
            Main.setSelectedCampus("UTSC");
            dispose();
            ParkingLotViewerUTM.showPanel();
        });

        backButton.addActionListener(e -> {
            dispose();
            new HomePage().setVisible(true);
        });

        card.add(header, BorderLayout.NORTH);
        card.add(campusGrid, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);
        return card;
    }

    public static void showPanel() {
        new CampusSelector().setVisible(true);
    }
}

