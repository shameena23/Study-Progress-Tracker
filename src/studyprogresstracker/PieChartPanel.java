package studyprogresstracker;

import javax.swing.*;
import java.awt.*;

public class PieChartPanel extends JPanel {
    private int percentage; // 0 to 100

    public PieChartPanel(int percentage) {
        this.percentage = percentage;
        setPreferredSize(new Dimension(180, 180));
        setOpaque(false);
    }

    public void setPercentage(int p) {
        this.percentage = p;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int size = Math.min(getWidth(), getHeight()) - 20;
        int x = (getWidth() - size) / 2;
        int y = (getHeight() - size) / 2;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Background circle
        g2.setColor(new Color(60, 120, 180));
        g2.fillOval(x, y, size, size);

        // Progress arc
        g2.setColor(new Color(79, 195, 247));
        int angle = Math.round((float) percentage * 360 / 100);
        g2.fillArc(x, y, size, size, 90, -angle);

        // Inner white circle for donut effect
        int thickness = size / 3;
        g2.setColor(getParent().getBackground());
        g2.fillOval(x + thickness / 2, y + thickness / 2, size - thickness, size - thickness);

        // Draw percentage text
        g2.setColor(new Color(79, 195, 247));
        String txt = percentage + "%";
        Font font = new Font("Segoe UI", Font.BOLD, 25);
        FontMetrics fm = g2.getFontMetrics(font);
        int tx = getWidth() / 2 - fm.stringWidth(txt) / 2;
        int ty = getHeight() / 2 + fm.getAscent() / 3;
        g2.setFont(font);
        g2.drawString(txt, tx, ty);
    }
}
