package view;

import dao.UserDAO;
import model.User;
import util.UITheme;
import view.components.GradientPanel;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;

    public LoginForm() {
        setTitle("Đăng nhập hệ thống");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        GradientPanel background = new GradientPanel(new Color(10, 48, 130), UITheme.PRIMARY);
        background.setLayout(new GridBagLayout());
        setContentPane(background);

        JPanel container = new JPanel(new GridLayout(1, 2, 30, 0));
        container.setOpaque(false);

        JPanel introCard = new JPanel(new BorderLayout(10, 10));
        introCard.setOpaque(false);
        introCard.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        introCard.add(createIntroPanel(), BorderLayout.CENTER);

        JPanel loginCard = UITheme.createCard(new GridBagLayout());
        loginCard.setPreferredSize(new Dimension(380, 420));
        buildLoginPanel(loginCard);

        container.add(introCard);
        container.add(loginCard);

        background.add(container);

        setVisible(true);
    }

    private JPanel createIntroPanel() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BorderLayout());

        JLabel title = new JLabel("<html><span style='font-size:26px;font-weight:bold;color:white;'>Hệ thống quản lý sinh viên</span></html>");
        title.setHorizontalAlignment(SwingConstants.LEFT);

        JTextArea desc = new JTextArea("Theo dõi lớp học, sinh viên và điểm số tức thời.\n" +
                "- Đồng bộ dữ liệu SQL Server\n" +
                "- Giao diện hiện đại, dễ sử dụng\n" +
                "- Hỗ trợ tìm kiếm và lọc nâng cao");
        desc.setEditable(false);
        desc.setOpaque(false);
        desc.setForeground(new Color(0, 0, 0));
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        desc.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        panel.add(title, BorderLayout.NORTH);
        panel.add(desc, BorderLayout.CENTER);
        return panel;
    }

    private void buildLoginPanel(JPanel panel) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblTitle = new JLabel("Chào mừng trở lại");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(UITheme.PRIMARY);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);

        JLabel lblSubtitle = new JLabel("Đăng nhập để bắt đầu làm việc");
        lblSubtitle.setForeground(new Color(120, 120, 120));
        gbc.gridy = 1;
        panel.add(lblSubtitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 2;
        panel.add(new JLabel("Tài khoản"), gbc);

        txtUser = new JTextField();
        styleField(txtUser);
        gbc.gridy = 3;
        panel.add(txtUser, gbc);

        gbc.gridy = 4;
        panel.add(new JLabel("Mật khẩu"), gbc);

        txtPass = new JPasswordField();
        styleField(txtPass);
        gbc.gridy = 5;
        panel.add(txtPass, gbc);

        JCheckBox remember = new JCheckBox("Ghi nhớ đăng nhập");
        remember.setOpaque(false);
        remember.setForeground(new Color(100, 100, 100));
        gbc.gridy = 6;
        panel.add(remember, gbc);

        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JButton btnLogin = UITheme.createButton("Đăng nhập", UITheme.PRIMARY);
        JButton btnExit = UITheme.createButton("Thoát", UITheme.DANGER);
        actionPanel.setOpaque(false);
        actionPanel.add(btnLogin);
        actionPanel.add(btnExit);

        gbc.gridy = 7;
        panel.add(actionPanel, gbc);

        btnLogin.addActionListener(e -> login());
        btnExit.addActionListener(e -> System.exit(0));
        txtPass.addActionListener(e -> login());
    }

    private void styleField(JTextField field) {
        field.setFont(UITheme.BASE_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
    }

    private void login() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tài khoản và mật khẩu!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            User u = new UserDAO().checkLogin(user, pass);
            if (u != null) {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công! Xin chào " + u.getFullName());
                dispose();
                new MainForm();
            } else {
                JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi kết nối database: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
