import javax.swing.*;
import java.awt.*;

public class Watchlist extends JFrame {
    public Watchlist(String campus) {
        super("Watchlist");
        setSize(560, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel page = UITheme.createPagePanel();
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BorderLayout(0, 20));

        content.add(buildHeader(), BorderLayout.NORTH);
        content.add(buildBody(), BorderLayout.CENTER);
        content.add(buildFooter(), BorderLayout.SOUTH);

        page.add(content, BorderLayout.CENTER);
        add(page);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = UITheme.createTitleLabel("Saved rows");
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel body = UITheme.createBodyLabel("Keep the watchlist readable and scannable instead of stacking everything directly on the page.");
        body.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(title);
        header.add(Box.createRigidArea(new Dimension(0, 8)));
        header.add(body);
        return header;
    }

    private JComponent buildBody() {
        java.util.List<Main.RowWatchItem> entries = Main.getWatchlist();
        if (entries.isEmpty()) {
            JPanel emptyState = UITheme.createSurfacePanel(new GridBagLayout());
            emptyState.add(UITheme.createBodyLabel("No rows saved yet. Add a row from the lot view to pin it here."));
            return emptyState;
        }

        JPanel list = new JPanel();
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

        for (Main.RowWatchItem item : entries) {
            list.add(createWatchlistCard(item));
            list.add(Box.createRigidArea(new Dimension(0, 16)));
        }

        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(14);
        return scrollPane;
    }

    private JPanel createWatchlistCard(Main.RowWatchItem item) {
        JPanel card = UITheme.createSurfacePanel(new BorderLayout(0, 16));

        JPanel textBlock = new JPanel();
        textBlock.setOpaque(false);
        textBlock.setLayout(new BoxLayout(textBlock, BoxLayout.Y_AXIS));

        JLabel title = UITheme.createSectionLabel(item.getLot() + "  " + item.getRow());
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel body = UITheme.createBodyLabel(item.getAvailableCount() + " of " + item.getSpotColors().size() + " spaces available");
        body.setAlignmentX(Component.LEFT_ALIGNMENT);

        textBlock.add(title);
        textBlock.add(Box.createRigidArea(new Dimension(0, 6)));
        textBlock.add(body);

        JPanel spots = new JPanel(new GridLayout(1, item.getSpotColors().size(), 8, 0));
        spots.setOpaque(false);
        for (Color spotColor : item.getSpotColors()) {
            JPanel spot = new JPanel();
            spot.setPreferredSize(new Dimension(20, 20));
            spot.setBackground(UITheme.getDisplaySpotColor(spotColor));
            spot.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(20, 32, 43, 18), 1, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            spots.add(spot);
        }

        card.add(textBlock, BorderLayout.NORTH);
        card.add(spots, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        footer.setOpaque(false);

        StyledButton backButton = new StyledButton("Back", StyledButton.Variant.GHOST);
        backButton.setPreferredSize(new Dimension(120, 48));
        backButton.setMaximumSize(new Dimension(120, 48));
        backButton.addActionListener(e -> {
            dispose();
            new HomePage().setVisible(true);
        });

        footer.add(backButton);
        return footer;
    }

    public static void showPanel(String campus) {
        new Watchlist(campus).setVisible(true);
    }
}
