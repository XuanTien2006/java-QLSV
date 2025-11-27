package view;

import dao.ClassDAO;
import dao.StudentDAO;
import model.ClassRoom;
import model.Student;
import util.UITheme;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentForm extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtSearch;
    private JComboBox<String> cbGender;
    private JComboBox<ClassRoom> cbClass;
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"MSSV", "Họ tên", "Giới tính", "Lớp"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    private final StudentDAO studentDAO = new StudentDAO();
    private final ClassDAO classDAO = new ClassDAO();

    public StudentForm() {
        setTitle("Quản lý sinh viên");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(UITheme.BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(mainPanel);

        mainPanel.add(buildSearchPanel(), BorderLayout.NORTH);
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, buildFormPanel(), buildTablePanel());
        split.setBorder(null);
        split.setResizeWeight(0.38);
        mainPanel.add(split, BorderLayout.CENTER);

        loadClassCombo();
        loadData();
        attachListeners();

        setVisible(true);
    }

    private JPanel buildSearchPanel() {
        JPanel card = UITheme.createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 8, 0, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblTitle = new JLabel("Tìm kiếm sinh viên");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(UITheme.PRIMARY);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3; gbc.insets = new Insets(0, 0, 10, 0);
        card.add(lblTitle, gbc);

        gbc.gridy = 1; gbc.gridwidth = 1; gbc.insets = new Insets(0, 0, 0, 8);
        txtSearch = new JTextField();
        styleField(txtSearch);
        card.add(txtSearch, gbc);

        JButton btnSearch = UITheme.createButton("Tìm", UITheme.PRIMARY);
        gbc.gridx = 1; gbc.weightx = 0;
        card.add(btnSearch, gbc);

        JButton btnShowAll = UITheme.createButton("Hiển thị tất cả", new Color(84, 110, 122));
        gbc.gridx = 2;
        card.add(btnShowAll, gbc);

        btnSearch.addActionListener(e -> search());
        btnShowAll.addActionListener(e -> loadData());

        return card;
    }

    private JPanel buildFormPanel() {
        JPanel card = UITheme.createCard(new GridBagLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Thông tin sinh viên"),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        txtId = new JTextField();
        txtName = new JTextField();
        cbGender = new JComboBox<>(new String[]{"Nam", "Nữ"});
        cbClass = new JComboBox<>();

        addField(card, gbc, 0, "MSSV", txtId);
        addField(card, gbc, 1, "Họ tên", txtName);
        addField(card, gbc, 2, "Giới tính", cbGender);
        addField(card, gbc, 3, "Lớp", cbClass);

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

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        card.add(buttons, gbc);

        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clear());

        return card;
    }

    private JPanel buildTablePanel() {
        JPanel card = UITheme.createCard(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Danh sách sinh viên"),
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
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.2;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1; gbc.weightx = 0.8;
        if (comp instanceof JTextField textField) {
            styleField(textField);
        } else if (comp instanceof JComboBox<?>) {
            comp.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));
            comp.setFont(UITheme.BASE_FONT);
        }
        panel.add(comp, gbc);
    }

    private void styleField(JTextField field) {
        field.setFont(UITheme.BASE_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    private void attachListeners() {
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { search(); }
            @Override
            public void removeUpdate(DocumentEvent e) { search(); }
            @Override
            public void changedUpdate(DocumentEvent e) { search(); }
        });
    }

    private void loadClassCombo() {
        cbClass.removeAllItems();
        for (ClassRoom c : classDAO.getAll()) {
            cbClass.addItem(c);
        }
    }

    private void loadData() {
        model.setRowCount(0);
        for (Student s : studentDAO.getAll()) {
            model.addRow(new Object[]{s.getStudentId(), s.getFullName(), s.getGender(), s.getClassId()});
        }
        txtId.setEnabled(true);
    }

    private void addStudent() {
        if (!validateInput()) return;
        try {
            Student s = new Student(txtId.getText().trim(), txtName.getText().trim(),
                    cbGender.getSelectedIndex() == 0, ((ClassRoom) cbClass.getSelectedItem()).getClassId());
            studentDAO.add(s);
            loadData();
            clear();
            JOptionPane.showMessageDialog(this, "Thêm sinh viên thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm sinh viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        if (!validateInput()) return;
        try {
            Student s = new Student(txtId.getText().trim(), txtName.getText().trim(),
                    cbGender.getSelectedIndex() == 0, ((ClassRoom) cbClass.getSelectedItem()).getClassId());
            studentDAO.update(s);
            loadData();
            JOptionPane.showMessageDialog(this, "Cập nhật sinh viên thành công!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật sinh viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần xóa!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa sinh viên này?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                studentDAO.delete(txtId.getText().trim());
                loadData();
                clear();
                JOptionPane.showMessageDialog(this, "Xóa sinh viên thành công!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi xóa sinh viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void search() {
        String key = txtSearch.getText().trim();
        List<Student> list = key.isEmpty() ? studentDAO.getAll() : studentDAO.search(key);
        model.setRowCount(0);
        for (Student s : list) {
            model.addRow(new Object[]{s.getStudentId(), s.getFullName(), s.getGender(), s.getClassId()});
        }
    }

    private void selectRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(model.getValueAt(row, 0).toString());
            txtName.setText(model.getValueAt(row, 1).toString());
            cbGender.setSelectedItem(model.getValueAt(row, 2));
            cbClass.setSelectedItem(findClassById(model.getValueAt(row, 3).toString()));
            txtId.setEnabled(false);
        }
    }

    private ClassRoom findClassById(String id) {
        for (int i = 0; i < cbClass.getItemCount(); i++) {
            ClassRoom room = cbClass.getItemAt(i);
            if (room.getClassId().equals(id)) {
                return room;
            }
        }
        return null;
    }

    private boolean validateInput() {
        if (txtId.getText().trim().isEmpty() || txtName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "MSSV và Họ tên không được để trống!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (cbClass.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn lớp!", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void clear() {
        txtId.setText("");
        txtName.setText("");
        cbGender.setSelectedIndex(0);
        if (cbClass.getItemCount() > 0) {
            cbClass.setSelectedIndex(0);
        } else {
            cbClass.setSelectedItem(null);
        }
        txtId.setEnabled(true);
        table.clearSelection();
    }
}
