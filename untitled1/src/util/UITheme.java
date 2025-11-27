package util;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * Gom toàn bộ cấu hình giao diện để dễ tái sử dụng giữa các form.
 */
public final class UITheme {

    public static final Color BACKGROUND = new Color(245, 246, 250);
    public static final Color CARD_BORDER = new Color(225, 228, 236);
    public static final Color PRIMARY = new Color(21, 101, 192);
    public static final Color SUCCESS = new Color(46, 125, 50);
    public static final Color DANGER = new Color(198, 40, 40);
    public static final Color WARNING = new Color(255, 167, 38);
    public static final Font BASE_FONT = new Font("Segoe UI", Font.PLAIN, 13);

    private UITheme() {}

    public static void installNimbus() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    UIManager.put("defaultFont", BASE_FONT);
                    return;
                }
            }
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Không thể cài đặt giao diện Nimbus: " + e.getMessage());
        }
    }

    public static JButton createButton(String text, Color background) {
        JButton btn = new JButton(text);
        styleButton(btn, background);
        return btn;
    }

    public static void styleButton(AbstractButton btn, Color background) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(background);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static JPanel createCard(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CARD_BORDER),
                BorderFactory.createEmptyBorder(20, 24, 20, 24)
        ));
        return panel;
    }

    public static void beautifyTable(JTable table) {
        table.setRowHeight(28);
        table.setFont(BASE_FONT);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(PRIMARY);
        header.setForeground(Color.WHITE);
    }
}

