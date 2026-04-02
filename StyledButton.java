import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * A styled JButton with consistent appearance for the application.
 */
public class StyledButton extends JButton {
    public enum Variant {
        PRIMARY,
        SECONDARY,
        DANGER,
        GHOST
    }

    private static final Color SHADOW_COLOR = new Color(12, 25, 34, 24);
    private static final Color FOCUS_RING_COLOR = new Color(21, 144, 161, 60);

    private boolean hovered;
    private boolean pressed;
    private final Variant variant;

    public StyledButton(String text) {
        this(text, Variant.SECONDARY);
    }

    public StyledButton(String text, Variant variant) {
        super(text);
        this.variant = variant;

        setAlignmentX(Component.CENTER_ALIGNMENT);
        setPreferredSize(new Dimension(228, 52));
        setMaximumSize(new Dimension(228, 52));

        setForeground(resolveForeground());
        setFocusPainted(false);
        setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(13, 22, 13, 22));
        setContentAreaFilled(false);
        setOpaque(false);
        setBorderPainted(false);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                pressed = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                pressed = true;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                pressed = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int shadowOffset = variant == Variant.GHOST ? 0 : (pressed ? 2 : 5);
        int arc = 22;
        int width = getWidth();
        int height = getHeight() - shadowOffset;

        if (isFocusOwner()) {
            g2.setColor(FOCUS_RING_COLOR);
            g2.fillRoundRect(0, 0, width, height + 2, arc + 2, arc + 2);
        }

        if (variant != Variant.GHOST) {
            g2.setColor(SHADOW_COLOR);
            g2.fillRoundRect(0, shadowOffset, width, height, arc, arc);
        }

        g2.setColor(resolveFillColor());
        g2.fillRoundRect(0, 0, width, height, arc, arc);

        if (variant == Variant.GHOST) {
            g2.setColor(hovered ? new Color(21, 144, 161, 32) : new Color(20, 32, 43, 16));
        } else {
            g2.setColor(resolveBorderColor());
        }
        g2.drawRoundRect(0, 0, width - 1, height - 1, arc, arc);

        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    public boolean isContentAreaFilled() {
        return false;
    }

    private Color resolveFillColor() {
        if (variant == Variant.PRIMARY) {
            if (pressed) {
                return UITheme.ACCENT_PRESSED;
            }
            if (hovered) {
                return UITheme.ACCENT_HOVER;
            }
            return UITheme.ACCENT;
        }
        if (variant == Variant.DANGER) {
            if (pressed) {
                return UITheme.DANGER_PRESSED;
            }
            if (hovered) {
                return UITheme.DANGER_HOVER;
            }
            return UITheme.DANGER;
        }
        if (variant == Variant.GHOST) {
            if (pressed) {
                return new Color(20, 32, 43, 24);
            }
            if (hovered) {
                return new Color(20, 32, 43, 18);
            }
            return new Color(0, 0, 0, 0);
        }
        if (pressed) {
            return new Color(232, 238, 242);
        }
        if (hovered) {
            return new Color(248, 250, 252);
        }
        return UITheme.SURFACE;
    }

    private Color resolveBorderColor() {
        if (variant == Variant.PRIMARY || variant == Variant.DANGER) {
            return new Color(255, 255, 255, 28);
        }
        if (variant == Variant.GHOST) {
            return new Color(0, 0, 0, 0);
        }
        return hovered ? new Color(182, 196, 206) : UITheme.SURFACE_BORDER;
    }

    private Color resolveForeground() {
        if (variant == Variant.PRIMARY || variant == Variant.DANGER) {
            return Color.WHITE;
        }
        return UITheme.TEXT_PRIMARY;
    }
}
