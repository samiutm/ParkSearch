import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public final class UITheme {
    public static final Color PAGE_TOP = new Color(244, 247, 250);
    public static final Color PAGE_BOTTOM = new Color(226, 234, 240);
    public static final Color HERO_TOP = new Color(14, 27, 36);
    public static final Color HERO_BOTTOM = new Color(26, 52, 68);
    public static final Color SURFACE = new Color(255, 255, 255);
    public static final Color SURFACE_MUTED = new Color(245, 248, 250);
    public static final Color SURFACE_BORDER = new Color(213, 221, 228);
    public static final Color TEXT_PRIMARY = new Color(20, 32, 43);
    public static final Color TEXT_MUTED = new Color(95, 112, 124);
    public static final Color TEXT_ON_DARK = new Color(244, 248, 251);
    public static final Color ACCENT = new Color(21, 144, 161);
    public static final Color ACCENT_HOVER = new Color(15, 125, 140);
    public static final Color ACCENT_PRESSED = new Color(11, 102, 115);
    public static final Color DANGER = new Color(183, 71, 77);
    public static final Color DANGER_HOVER = new Color(160, 56, 63);
    public static final Color DANGER_PRESSED = new Color(135, 45, 51);
    public static final Color SUCCESS = new Color(42, 153, 87);
    public static final Color FULL = new Color(210, 89, 75);

    private UITheme() {
    }

    public static JPanel createPagePanel() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(
                    0,
                    0,
                    PAGE_TOP,
                    0,
                    getHeight(),
                    PAGE_BOTTOM
                );
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(32, 32, 32, 32));
        return panel;
    }

    public static JPanel createSurfacePanel(LayoutManager layout) {
        JPanel panel = new RoundedPanel(layout, SURFACE, new Color(18, 32, 43, 22), 28, 6);
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        return panel;
    }

    public static JPanel createMutedPanel(LayoutManager layout) {
        JPanel panel = new RoundedPanel(layout, SURFACE_MUTED, new Color(18, 32, 43, 14), 22, 4);
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(SURFACE_BORDER, 1, true),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));
        return panel;
    }

    public static JPanel createHeroPanel(LayoutManager layout) {
        JPanel panel = new GradientRoundedPanel(layout, HERO_TOP, HERO_BOTTOM, new Color(5, 10, 14, 40), 32, 8);
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));
        return panel;
    }

    public static Border createChipBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 60), 1, true),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        );
    }

    public static JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    public static JLabel createSectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    public static JLabel createBodyLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        label.setForeground(TEXT_MUTED);
        return label;
    }

    public static JLabel createHeroTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 30));
        label.setForeground(TEXT_ON_DARK);
        return label;
    }

    public static JLabel createHeroBody(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        label.setForeground(new Color(215, 227, 233));
        return label;
    }

    public static Color getDisplaySpotColor(Color spotColor) {
        if (Color.GREEN.equals(spotColor)) {
            return SUCCESS;
        }
        if (Color.RED.equals(spotColor)) {
            return FULL;
        }
        return spotColor;
    }

    private static class RoundedPanel extends JPanel {
        private final Color fillColor;
        private final Color shadowColor;
        private final int arc;
        private final int shadowOffset;

        RoundedPanel(LayoutManager layout, Color fillColor, Color shadowColor, int arc, int shadowOffset) {
            super(layout);
            this.fillColor = fillColor;
            this.shadowColor = shadowColor;
            this.arc = arc;
            this.shadowOffset = shadowOffset;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int height = getHeight() - shadowOffset;
            g2.setColor(shadowColor);
            g2.fillRoundRect(0, shadowOffset, getWidth(), height, arc, arc);
            g2.setColor(fillColor);
            g2.fillRoundRect(0, 0, getWidth(), height, arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class GradientRoundedPanel extends JPanel {
        private final Color topColor;
        private final Color bottomColor;
        private final Color shadowColor;
        private final int arc;
        private final int shadowOffset;

        GradientRoundedPanel(LayoutManager layout, Color topColor, Color bottomColor, Color shadowColor, int arc, int shadowOffset) {
            super(layout);
            this.topColor = topColor;
            this.bottomColor = bottomColor;
            this.shadowColor = shadowColor;
            this.arc = arc;
            this.shadowOffset = shadowOffset;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int height = getHeight() - shadowOffset;
            g2.setColor(shadowColor);
            g2.fillRoundRect(0, shadowOffset, getWidth(), height, arc, arc);
            g2.setPaint(new GradientPaint(0, 0, topColor, 0, height, bottomColor));
            g2.fillRoundRect(0, 0, getWidth(), height, arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
