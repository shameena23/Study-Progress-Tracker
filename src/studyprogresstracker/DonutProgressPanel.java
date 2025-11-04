package studyprogresstracker;

import javax.swing.*;
import java.awt.*;

public class DonutProgressPanel extends JPanel {
    private int firstHalfPct;
    private int lastHalfPct;
    private int totalPct;
    private int completedTopics;
    private int totalTopics;

    public DonutProgressPanel(int firstHalfPct, int lastHalfPct, int totalPct, int completedTopics, int totalTopics) {
        this.firstHalfPct = firstHalfPct;
        this.lastHalfPct = lastHalfPct;
        this.totalPct = totalPct;
        this.completedTopics = completedTopics;
        this.totalTopics = totalTopics;
        setPreferredSize(new Dimension(200, 200));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int size = Math.min(getWidth(), getHeight()) - 18;
        int x = (getWidth() - size) / 2;
        int y = (getHeight() - size) / 2;
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw left (First Half) background arc
        //g2.setColor(new Color(60,120,180)); // background
        g2.setColor(new Color(10, 26, 58));
        g2.fillArc(x, y, size, size, 90, 180);

        // Draw right (Last Half) background arc
        g2.setColor(new Color(10, 26, 58));// background
        g2.fillArc(x, y, size, size, 270, 180);

        // Draw First Half arc (left semicircle)
        int angleFH = Math.round(firstHalfPct * 180 / 100f); // max 180°
        if (firstHalfPct > 0) {
        	g2.setColor(new Color(60,120,180));
            g2.fillArc(x, y, size, size, 90, angleFH);
        }

        // Draw Last Half arc (right semicircle)
        int angleLH = Math.round(lastHalfPct * 180 / 100f); // max 180°
        if (lastHalfPct > 0) {
        	g2.setColor(new Color(0x80DEEA));
            g2.fillArc(x, y, size, size, 270, angleLH);
        }

        // Donut center "hole"
        int donut = size / 2;
        g2.setColor(getParent() != null ? getParent().getBackground() : Color.DARK_GRAY);
        g2.fillOval(x + donut/2, y + donut/2, size - donut, size - donut);

        // Percent labels (left and right) and center details -- keep your same logic
        g2.setColor(new Color(0x000000));
        g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g2.drawString(firstHalfPct + "%", x + 12, y + size / 2 - 4);

        g2.setColor(new Color(0x000000));
        g2.drawString(lastHalfPct + "%", x + size - 28, y + size / 2 - 4);

        g2.setColor(new Color(0x4FC3F7));
        g2.setFont(new Font("Segoe UI", Font.BOLD, 24));
        String centerStr = totalPct + "%";
        int centerWidth = g2.getFontMetrics().stringWidth(centerStr);
        g2.drawString(centerStr, getWidth()/2 - centerWidth/2, getHeight()/2 - 4);

        g2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        String done = "completed";
        int doneWidth = g2.getFontMetrics().stringWidth(done);
        g2.drawString(done, getWidth()/2 - doneWidth/2, getHeight()/2 + 18);

        String ratio = completedTopics + "/" + totalTopics + " topics done";
        int ratioWidth = g2.getFontMetrics().stringWidth(ratio);
        g2.drawString(ratio, getWidth()/2 - ratioWidth/2, getHeight()/2 + 34);
    }
}