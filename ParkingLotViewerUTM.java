import javax.swing.*;
import java.awt.*;

public class ParkingLotViewerUTM extends JFrame {
    public ParkingLotViewerUTM() {
        super("Parking Lot Viewer");
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background color
        Color bgColor = new Color(37, 174, 193);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgColor);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Title
        String campus = Main.getSelectedCampus();
        JLabel label = new JLabel("Parking Lot Viewer - " + campus);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(Color.BLACK);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        mainPanel.add(label);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        mainPanel.add(Box.createVerticalGlue());

        // Placeholder content
        JLabel contentLabel = new JLabel("Select a parking lot to view");
        contentLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        contentLabel.setForeground(Color.BLACK);
        contentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(contentLabel);

        StyledButton lot1 = new StyledButton("P1" + "♿");
        StyledButton lot4_8 = new StyledButton("P4/P8" + "♿🔋");
        StyledButton lot5 = new StyledButton("P5" + "♿");
        StyledButton lot9 = new StyledButton("P9" + "♿");

        addLotWithAvailability(mainPanel, lot1, "P1");
        addLotWithAvailability(mainPanel, lot4_8, "P4/P8");
        addLotWithAvailability(mainPanel, lot5, "P5");
        addLotWithAvailability(mainPanel, lot9, "P9");
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(Box.createVerticalGlue());

        // Back button
        StyledButton backButton = new StyledButton("Back");
        mainPanel.add(backButton);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        lot1.addActionListener(e -> {
            Main.setSelectedLot("P1");
            dispose();
            new ParkingLotRows().setVisible(true);
        });

        lot4_8.addActionListener(e -> {
            Main.setSelectedLot("P4/P8");
            dispose();
            new ParkingLotRows().setVisible(true);
        });

        lot5.addActionListener(e -> {
            Main.setSelectedLot("P5");
            dispose();
            new ParkingLotRows().setVisible(true);
        });

        lot9.addActionListener(e -> {
            Main.setSelectedLot("P9");
            dispose();
            new ParkingLotRows().setVisible(true);
        });

        // Utility to show available lock data when lots are not loaded yet
        // (The first generated internal dataset may not exist until the lot is open once.)

        // Back button functionality
        backButton.addActionListener(e -> {
            dispose();
            CampusSelector.showPanel();
        });

        add(mainPanel);

    }

    private void addLotWithAvailability(JPanel parent, StyledButton lotButton, String lotCode) {
        JPanel lotPanel = new JPanel();
        lotPanel.setLayout(new BoxLayout(lotPanel, BoxLayout.Y_AXIS));
        lotPanel.setBackground(new Color(37, 174, 193));
        lotPanel.add(lotButton);

        int[] availability = Main.getLotAvailability(lotCode);
        String availText;
        if (availability[1] == 0) {
            availText = "Available: unknown";
        } else {
            availText = "Available: " + availability[0] + " / " + availability[1];
        }
        JLabel availLabel = new JLabel(availText);
        availLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        availLabel.setForeground(Color.BLACK);
        availLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        lotPanel.add(availLabel);

        parent.add(lotPanel);
        parent.add(Box.createRigidArea(new Dimension(0, 20)));
    }

    public static void showPanel() {
        new ParkingLotViewerUTM().setVisible(true);
    }
}