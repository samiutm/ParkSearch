import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class ParkingLotRows extends JFrame {
    private final Random random = new Random();
    private final JPanel rowsList = new JPanel();

    public ParkingLotRows() {
        super("Parking Lot Rows");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel page = UITheme.createPagePanel();
        JPanel content = new JPanel(new BorderLayout(0, 20));
        content.setOpaque(false);

        content.add(buildHeader(), BorderLayout.NORTH);
        content.add(buildRowsSurface(), BorderLayout.CENTER);
        content.add(buildFooter(), BorderLayout.SOUTH);

        page.add(content, BorderLayout.CENTER);
        add(page);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        String lot = Main.getSelectedLot();
        if (lot == null) {
            lot = "Unknown";
        }

        JLabel title = UITheme.createTitleLabel("Rows for " + lot);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel body = UITheme.createBodyLabel("The row layout stays intact, but the surrounding chrome is cleaner and easier to scan.");
        body.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(title);
        header.add(Box.createRigidArea(new Dimension(0, 8)));
        header.add(body);
        return header;
    }

    private JComponent buildRowsSurface() {
        JPanel surface = UITheme.createSurfacePanel(new BorderLayout());

        rowsList.setOpaque(false);
        rowsList.setLayout(new BoxLayout(rowsList, BoxLayout.Y_AXIS));
        addRowsWithSpots();

        JScrollPane scrollPane = new JScrollPane(rowsList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(14);

        surface.add(scrollPane, BorderLayout.CENTER);
        return surface;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        footer.setOpaque(false);

        StyledButton backButton = new StyledButton("Back", StyledButton.Variant.GHOST);
        backButton.setPreferredSize(new Dimension(120, 48));
        backButton.setMaximumSize(new Dimension(120, 48));

        StyledButton showWatchlistButton = new StyledButton("Show Watchlist");
        showWatchlistButton.setPreferredSize(new Dimension(180, 48));
        showWatchlistButton.setMaximumSize(new Dimension(180, 48));

        backButton.addActionListener(e -> {
            dispose();
            new ParkingLotViewerUTM().setVisible(true);
        });

        showWatchlistButton.addActionListener(e -> {
            dispose();
            Watchlist.showPanel(Main.getSelectedCampus());
        });

        footer.add(backButton);
        footer.add(Box.createRigidArea(new Dimension(12, 0)));
        footer.add(showWatchlistButton);
        return footer;
    }

    private void addRowsWithSpots() {
        String lot = Main.getSelectedLot();
        String[] rows = getRowsForLot(lot);
        int totalAvailable = 0;
        int totalSpaces = 0;

        for (String row : rows) {
            JPanel rowCard = UITheme.createMutedPanel(new BorderLayout(18, 0));
            rowCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 88));
            rowCard.setAlignmentX(Component.LEFT_ALIGNMENT);

            java.util.List<Color> rowColors = new java.util.ArrayList<>();
            for (int i = 0; i < 10; i++) {
                rowColors.add(random.nextBoolean() ? Color.GREEN : Color.RED);
            }

            StyledButton button = new StyledButton(row);
            button.setPreferredSize(new Dimension(170, 48));
            button.setMaximumSize(new Dimension(170, 48));
            button.addActionListener(e -> {
                String lotName = Main.getSelectedLot();
                Main.RowWatchItem watchItem = new Main.RowWatchItem(lotName, row, rowColors);
                Main.addWatchlistItem(watchItem);
                JOptionPane.showMessageDialog(this, row + " added to watchlist");
            });

            JPanel left = new JPanel();
            left.setOpaque(false);
            left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
            left.add(button);

            JPanel spots = new JPanel(new GridLayout(1, 10, 8, 0));
            spots.setOpaque(false);
            for (Color color : rowColors) {
                JPanel spot = new JPanel();
                spot.setPreferredSize(new Dimension(18, 18));
                spot.setBackground(UITheme.getDisplaySpotColor(color));
                spot.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(20, 32, 43, 18), 1, true),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
                ));
                spots.add(spot);
            }

            int available = 0;
            for (Color color : rowColors) {
                if (Color.GREEN.equals(color)) {
                    available++;
                }
            }
            totalAvailable += available;
            totalSpaces += rowColors.size();

            JPanel right = new JPanel();
            right.setOpaque(false);
            right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

            JLabel status = UITheme.createSectionLabel("Available: " + available + " / 10");
            status.setAlignmentX(Component.LEFT_ALIGNMENT);
            JLabel hint = UITheme.createBodyLabel("Tap the row to save it to your watchlist.");
            hint.setAlignmentX(Component.LEFT_ALIGNMENT);

            right.add(status);
            right.add(Box.createRigidArea(new Dimension(0, 10)));
            right.add(spots);
            right.add(Box.createRigidArea(new Dimension(0, 10)));
            right.add(hint);

            rowCard.add(left, BorderLayout.WEST);
            rowCard.add(right, BorderLayout.CENTER);

            rowsList.add(rowCard);
            rowsList.add(Box.createRigidArea(new Dimension(0, 14)));
        }

        Main.setLotAvailability(lot, totalAvailable, totalSpaces);
    }

    private String[] getRowsForLot(String lot) {
        if ("P1".equals(lot)) {
            return new String[]{"Row 1", "Row 2", "Row 3 ♿"};
        } else if ("P4/P8".equals(lot)) {
            return new String[]{"Row 1  ♿🔋", "Row 2", "Row 3", "Row 4", "Row 5", "Row 6", "Row 7", "Row 8", "Row 9", "Row 10"};
        } else if ("P5".equals(lot)) {
            return new String[]{"Row 1", "Row 2", "Row 3", "Row 4", "Row 5"};
        } else if ("P9".equals(lot)) {
            return new String[]{"Row 1 ♿", "Row 2", "Row 3", "Row 4", "Row 5", "Row 6", "Row 7", "Row 8", "Row 9", "Row 10"};
        } else {
            return new String[]{"Row 1", "Row 2", "Row 3"};
        }
    }

    public static void showPanel() {
        new ParkingLotRows().setVisible(true);
    }
}
