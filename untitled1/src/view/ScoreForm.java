package view;

import dao.ScoreDAO;
import model.Score;
import util.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ScoreForm extends JFrame {

    private JTextField txtStudentId;
    private JTextField txtSubject;
    private JTextField txtScore;
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "MSSV", "Môn học", "Điểm"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);
    private final ScoreDAO dao = new ScoreDAO();

    public ScoreForm() {
        setTitle("Quản lý điểm sinh viên");
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(UITheme.BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(mainPanel);

        mainPanel.add(buildInputPanel(), BorderLayout.WEST);
        mainPanel.add(buildTablePanel(), BorderLayout.CENTER);

        loadAll();
        setVisible(true);
    }

    private JPanel buildInputPanel() {
        JPanel card = UITheme.createCard(new GridBagLayout());
        card.setPreferredSize(new Dimension(380, 0));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Nhập điểm"),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        txtStudentId = new JTextField();
        txtSubject = new JTextField();
        txtScore = new JTextField();
        styleField(txtStudentId);
        styleField(txtSubject);
        styleField(txtScore);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        addField(card, gbc, 0, "MSSV", txtStudentId);
        addField(card, gbc, 1, "Môn học", txtSubject);
        addField(card, gbc, 2, "Điểm (0-10)", txtScore);

        JPanel buttons = new JPanel(new GridLayout(3, 2, 10, 10));
        buttons.setOpaque(false);

        JButton btnAdd = UITheme.createButton("Thêm", UITheme.SUCCESS);
        JButton btnUpdate = UITheme.createButton("Cập nhật", UITheme.PRIMARY);
        JButton btnDelete = UITheme.createButton("Xóa", UITheme.DANGER);
        JButton btnLoadById = UITheme.createButton("Tải theo MSSV", new Color(23, 162, 184));
        JButton btnLoadAll = UITheme.createButton("Tải tất cả", new Color(84, 110, 122));
        JButton btnClear = UITheme.createButton("Làm mới", new Color(120, 144, 156));

        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnLoadById);
        buttons.add(btnLoadAll);
        buttons.add(btnClear);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        card.add(buttons, gbc);

        btnAdd.addActionListener(e -> addScore());
        btnUpdate.addActionListener(e -> updateScore());
        btnDelete.addActionListener(e -> deleteScore());
        btnLoadById.addActionListener(e -> loadByStudentId());
        btnLoadAll.addActionListener(e -> loadAll());
        btnClear.addActionListener(e -> clear());

        return card;
    }

    private JPanel buildTablePanel() {
        JPanel card = UITheme.createCard(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Danh sách điểm"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        UITheme.beautifyTable(table);
        table.setSelectionBackground(UITheme.PRIMARY);
        table.setSelectionForeground(Color.WHITE);
        table.getSelectionModel().addListSelectionListener(e -> selectRow());

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent comp) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.4;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1; gbc.weightx = 0.6;
        panel.add(comp, gbc);
    }

    private void styleField(JTextField field) {
        field.setFont(UITheme.BASE_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    private void loadAll() {
        try {
            model.setRowCount(0);
            for (Score s : dao.getAll()) {
                model.addRow(s.toObjectArray());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadByStudentId() {
        loadByStudentId(false);
    }

    private void loadByStudentId(boolean silent) {
        String id = txtStudentId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập MSSV để tải điểm!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            model.setRowCount(0);
            List<Score> list = dao.getByStudentId(id);
            if (list.isEmpty()) {
                if (!silent) {
                    JOptionPane.showMessageDialog(this, "Không tìm thấy điểm cho MSSV: " + id, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                for (Score s : list) {
                    model.addRow(s.toObjectArray());
                }
                if (!silent) {
                    JOptionPane.showMessageDialog(this, "Đã tải " + list.size() + " bản ghi cho MSSV: " + id);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addScore() {
        if (!validateInput()) return;
        try {
            double scoreValue = Double.parseDouble(txtScore.getText().trim());
            Score s = new Score(0, txtStudentId.getText().trim(), txtSubject.getText().trim(), scoreValue);
            dao.add(s);
            reloadAfterChange();
            JOptionPane.showMessageDialog(this, "Thêm điểm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm điểm: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateScore() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn bản ghi cần sửa!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validateInput()) return;
        try {
            double scoreValue = Double.parseDouble(txtScore.getText().trim());
            int id = (int) model.getValueAt(row, 0);
            Score s = new Score(id, txtStudentId.getText().trim(), txtSubject.getText().trim(), scoreValue);
            dao.update(s);
            reloadAfterChange();
            JOptionPane.showMessageDialog(this, "Cập nhật điểm thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật điểm: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteScore() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn bản ghi cần xóa!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa bản ghi này?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                int id = (int) model.getValueAt(row, 0);
                dao.delete(id);
                reloadAfterChange();
                JOptionPane.showMessageDialog(this, "Xóa điểm thành công!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi xóa điểm: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void reloadAfterChange() {
        if (txtStudentId.getText().trim().isEmpty()) {
            loadAll();
        } else {
            loadByStudentId(true);
        }
        clear();
    }

    private boolean validateInput() {
        if (txtStudentId.getText().trim().isEmpty() || txtSubject.getText().trim().isEmpty() || txtScore.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            double scoreValue = Double.parseDouble(txtScore.getText().trim());
            if (scoreValue < 0 || scoreValue > 10) {
                JOptionPane.showMessageDialog(this, "Điểm phải nằm trong khoảng 0-10!", "Lỗi", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Điểm phải là số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void selectRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtStudentId.setText(model.getValueAt(row, 1).toString());
            txtSubject.setText(model.getValueAt(row, 2).toString());
            txtScore.setText(model.getValueAt(row, 3).toString());
        }
    }

    private void clear() {
        txtStudentId.setText("");
        txtSubject.setText("");
        txtScore.setText("");
        table.clearSelection();
    }
}
