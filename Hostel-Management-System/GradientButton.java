package Hostel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class GradientButton extends JButton {
    private Color color1, color2, originalColor1, originalColor2;

    public GradientButton(String text, Color c1, Color c2) {
        super(text);
        this.originalColor1 = c1;
        this.originalColor2 = c2;
        this.color1 = c1;
        this.color2 = c2;
        setForeground(Color.WHITE);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setFont(new Font("Arial", Font.BOLD, 12));

        // Add hover effect
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                color1 = lighten(c1);
                color2 = lighten(c2);
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                color1 = originalColor1;
                color2 = originalColor2;
                repaint();
            }
        });

        // Optional: Pressed effect
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                color1 = darken(c1);
                color2 = darken(c2);
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (getMousePosition(true) != null) { // Still over the button
                    color1 = lighten(originalColor1);
                    color2 = lighten(originalColor2);
                } else {
                    color1 = originalColor1;
                    color2 = originalColor2;
                }
                repaint();
            }
        });
    }

    private Color lighten(Color c) {
        float[] hsb = Color.RGBtoHSB(c.getRed(), c.getGreen(), c.getBlue(), null);
        float brightness = Math.min(1.0f, hsb[2] + 0.2f);
        return Color.getHSBColor(hsb[0], hsb[1], brightness);
    }

    private Color darken(Color c) {
        float[] hsb = Color.RGBtoHSB(c.getRed(), c.getGreen(), c.getBlue(), null);
        float brightness = Math.max(0.0f, hsb[2] - 0.2f);
        return Color.getHSBColor(hsb[0], hsb[1], brightness);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        int w = getWidth();
        int h = getHeight();
        GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
        g2d.setPaint(gp);
        g2d.fillRoundRect(0, 0, w, h, 10, 10);
        g2d.dispose();
        super.paintComponent(g);
    }
}