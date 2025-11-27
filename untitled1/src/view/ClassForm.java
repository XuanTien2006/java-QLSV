package view;

import dao.ClassDAO;
import model.ClassRoom;
import util.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClassForm extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"Mã lớp", "Tên lớp"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);
    private final ClassDAO dao = new ClassDAO();

    public ClassForm() {
        setTitle("Quản lý lớp học");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(UITheme.BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(mainPanel);

        mainPanel.add(buildFormPanel(), BorderLayout.NORTH);
        mainPanel.add(buildTablePanel(), BorderLayout.CENTER);

        loadData();
        setVisible(true);
    }

    private JPanel buildFormPanel() {
        JPanel card = UITheme.createCard(new GridBagLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Thông tin lớp"),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        txtId = new JTextField();
        txtName = new JTextField();
        styleField(txtId);
        styleField(txtName);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        card.add(new JLabel("Mã lớp"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.8;
        card.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        card.add(new JLabel("Tên lớp"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.8;
        card.add(txtName, gbc);

        JPanel buttons = new JPanel(new GridLayout(1, 4, 10, 0));
        buttons.setOpaque(false);

        JButton btnAdd = UITheme.createButton("Thêm", UITheme.SUCCESS);
        JButton btnUpdate = UITheme.createButton("Cập nhật", UITheme.PRIMARY);
        JButton btnDelete = UITheme.createButton("Xóa", UITheme.DANGER);
        JButton btnClear = UITheme.createButton("Làm mới", new Color(84, 110, 122));

        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnClear);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        card.add(buttons, gbc);

        btnAdd.addActionListener(e -> addClass());
        btnUpdate.addActionListener(e -> updateClass());
        btnDelete.addActionListener(e -> deleteClass());
        btnClear.addActionListener(e -> clear());

        return card;
    }

    private JPanel buildTablePanel() {
        JPanel card = UITheme.createCard(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Danh sách lớp"),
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

    private void styleField(JTextField field) {
        field.setFont(UITheme.BASE_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    private void loadData() {
        model.setRowCount(0);
        for (ClassRoom c : dao.getAll()) {
            model.addRow(new Object[]{c.getClassId(), c.getClassName()});
        }
        txtId.setEnabled(true);
    }

    private void addClass() {
        if (!validateInput()) return;
        try {
            dao.add(new ClassRoom(txtId.getText().trim(), txtName.getText().trim()));
            loadData();
            clear();
            JOptionPane.showMessageDialog(this, "Thêm lớp thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm lớp: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateClass() {
        if (!validateInput()) return;
        try {
            dao.update(new ClassRoom(txtId.getText().trim(), txtName.getText().trim()));
            loadData();
            JOptionPane.showMessageDialog(this, "Cập nhật lớp thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật lớp: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteClass() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn lớp cần xóa!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Bạn chắc chắn muốn xóa lớp này?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                dao.delete(txtId.getText().trim());
                loadData();
                clear();
                JOptionPane.showMessageDialog(this, "Xóa lớp thành công!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi xóa lớp: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void selectRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(model.getValueAt(row, 0).toString());
            txtName.setText(model.getValueAt(row, 1).toString());
            txtId.setEnabled(false);
        }
    }

    private boolean validateInput() {
        if (txtId.getText().trim().isEmpty() || txtName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã lớp và Tên lớp không được để trống!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void clear() {
        txtId.setText("");
        txtName.setText("");
        txtId.setEnabled(true);
        table.clearSelection();
    }
}
