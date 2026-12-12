package gui;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class BarChartPanel extends JPanel {
    private Map<String, Double> data;
    private final String title;

    public BarChartPanel(String title) {
        this.title = title;
        setBackground(Color.WHITE);
    }

    public void setData(Map<String, Double> d) { this.data = d; repaint(); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.drawString(title, 10, 20);

        if (data == null || data.isEmpty()) {
            g2.drawString("No data to display", getWidth() / 2 - 50, getHeight() / 2);
            return;
        }

        int chartX = 60, chartY = 40, chartW = getWidth() - 100, chartH = getHeight() - 90;
        double max = data.values().stream().mapToDouble(Double::doubleValue).max().orElse(1);

        g2.setColor(Color.GRAY);
        g2.drawLine(chartX, chartY, chartX, chartY + chartH);
        g2.drawLine(chartX, chartY + chartH, chartX + chartW, chartY + chartH);

        int n = data.size();
        int barW = Math.max(20, chartW / (n * 2));
        int gap = barW;
        int i = 0;
        for (Map.Entry<String, Double> e : data.entrySet()) {
            int barH = (int) ((e.getValue() / max) * chartH);
            int x = chartX + gap / 2 + i * (barW + gap);
            int y = chartY + chartH - barH;
            g2.setColor(new Color(70, 130, 180));
            g2.fillRect(x, y, barW, barH);
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.PLAIN, 10));
            g2.drawString(e.getKey(), x - 3, chartY + chartH + 15);
            g2.drawString(String.format("%.0f", e.getValue()), x, y - 5);
            i++;
        }
    }
}