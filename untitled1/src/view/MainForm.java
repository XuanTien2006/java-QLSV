package view;

import dao.ClassDAO;
import dao.ScoreDAO;
import dao.StudentDAO;
import util.UITheme;
import view.components.GradientPanel;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MainForm extends JFrame {

    private final JLabel lblClassCount = createValueLabel();
    private final JLabel lblStudentCount = createValueLabel();
    private final JLabel lblScoreCount = createValueLabel();
    private final JLabel lblStatus = new JLabel("Sẵn sàng");

    private final ClassDAO classDAO = new ClassDAO();
    private final StudentDAO studentDAO = new StudentDAO();
    private final ScoreDAO scoreDAO = new ScoreDAO();

    public MainForm() {
        setTitle("Hệ thống quản lý sinh viên");
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setJMenuBar(buildMenuBar());
        add(buildContent(), BorderLayout.CENTER);
        add(buildStatusBar(), BorderLayout.SOUTH);

        refreshStats();
        setVisible(true);
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();
        bar.setBackground(Color.WHITE);

        JMenu mHeThong = new JMenu("Hệ thống");
        JMenuItem miDangXuat = new JMenuItem("Đăng xuất");
        miDangXuat.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Bạn có muốn đăng xuất?", "Xác nhận",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                dispose();
                new LoginForm();
            }
        });
        mHeThong.add(miDangXuat);

        JMenu mQuanLy = new JMenu("Quản lý");
        JMenuItem miLop = new JMenuItem("Quản lý lớp học");
        JMenuItem miSV = new JMenuItem("Quản lý sinh viên");
        JMenuItem miDiem = new JMenuItem("Quản lý điểm");
        miLop.addActionListener(e -> new ClassForm());
        miSV.addActionListener(e -> new StudentForm());
        miDiem.addActionListener(e -> new ScoreForm());
        mQuanLy.add(miLop);
        mQuanLy.add(miSV);
        mQuanLy.add(miDiem);

        bar.add(mHeThong);
        bar.add(mQuanLy);
        return bar;
    }

    private JPanel buildContent() {
        JPanel container = new JPanel(new BorderLayout(20, 20));
        container.setBorder(BorderFactory.createEmptyBorder(15, 20, 25, 20));
        container.setBackground(UITheme.BACKGROUND);

        GradientPanel hero = new GradientPanel(new Color(12, 76, 140), UITheme.PRIMARY);
        hero.setLayout(new BorderLayout());
        hero.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel welcome = new JLabel("Xin chào! Chúc bạn một ngày làm việc hiệu quả.", SwingConstants.LEFT);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcome.setForeground(Color.WHITE);
        hero.add(welcome, BorderLayout.NORTH);

        JLabel sub = new JLabel("Chọn chức năng bên dưới để tiếp tục quản lý dữ liệu.", SwingConstants.LEFT);
        sub.setForeground(new Color(225, 235, 255));
        hero.add(sub, BorderLayout.SOUTH);

        container.add(hero, BorderLayout.NORTH);
        container.add(buildDashboard(), BorderLayout.CENTER);
        return container;
    }

    private JPanel buildDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout(20, 20));
        dashboard.setOpaque(false);

        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.add(createStatCard("Lớp học", "Đang hoạt động", lblClassCount, new Color(30, 136, 229)));
        statsPanel.add(createStatCard("Sinh viên", "Được quản lý", lblStudentCount, new Color(67, 160, 71)));
        statsPanel.add(createStatCard("Bản ghi điểm", "Đã lưu", lblScoreCount, new Color(255, 143, 0)));

        JPanel actionCard = UITheme.createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.gridx = 0; gbc.weightx = 1.0;

        JLabel actionTitle = new JLabel("Chức năng nhanh");
        actionTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        actionTitle.setForeground(UITheme.PRIMARY);
        gbc.gridy = 0;
        actionCard.add(actionTitle, gbc);

        JButton btnClass = UITheme.createButton("Quản lý lớp học", UITheme.PRIMARY);
        JButton btnStudent = UITheme.createButton("Quản lý sinh viên", UITheme.SUCCESS);
        JButton btnScore = UITheme.createButton("Quản lý điểm", UITheme.WARNING);
        JButton btnRefresh = UITheme.createButton("Làm mới số liệu", new Color(84, 110, 122));

        btnClass.addActionListener(e -> new ClassForm());
        btnStudent.addActionListener(e -> new StudentForm());
        btnScore.addActionListener(e -> new ScoreForm());
        btnRefresh.addActionListener(e -> refreshStats());

        gbc.gridy = 1;
        actionCard.add(btnClass, gbc);
        gbc.gridy = 2;
        actionCard.add(btnStudent, gbc);
        gbc.gridy = 3;
        actionCard.add(btnScore, gbc);
        gbc.gridy = 4;
        actionCard.add(btnRefresh, gbc);

        dashboard.add(statsPanel, BorderLayout.NORTH);
        dashboard.add(actionCard, BorderLayout.CENTER);
        return dashboard;
    }

    private JPanel buildStatusBar() {
        JPanel status = new JPanel(new BorderLayout());
        status.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        status.setBackground(Color.WHITE);

        lblStatus.setForeground(new Color(80, 80, 80));
        status.add(lblStatus, BorderLayout.WEST);

        JLabel time = new JLabel();
        time.setForeground(new Color(120, 120, 120));
        status.add(time, BorderLayout.EAST);

        Timer timer = new Timer(1000, e -> time.setText(LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm:ss dd/MM/yyyy"))));
        timer.start();

        return status;
    }

    private JPanel createStatCard(String title, String subtitle, JLabel valueLabel, Color accent) {
        JPanel card = UITheme.createCard(new BorderLayout());

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(accent);

        valueLabel.setForeground(new Color(45, 45, 45));

        JLabel lblSubtitle = new JLabel(subtitle);
        lblSubtitle.setForeground(new Color(130, 130, 130));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(lblSubtitle, BorderLayout.SOUTH);
        return card;
    }

    private JLabel createValueLabel() {
        JLabel label = new JLabel("--");
        label.setFont(new Font("Segoe UI", Font.BOLD, 32));
        return label;
    }

    private void refreshStats() {
        try {
            lblClassCount.setText(String.valueOf(classDAO.getAll().size()));
            lblStudentCount.setText(String.valueOf(studentDAO.getAll().size()));
            lblScoreCount.setText(String.valueOf(scoreDAO.getAll().size()));
            lblStatus.setText("Đã cập nhật số liệu mới nhất");
        } catch (Exception e) {
            lblStatus.setText("Không thể tải số liệu: " + e.getMessage());
        }
    }
}
