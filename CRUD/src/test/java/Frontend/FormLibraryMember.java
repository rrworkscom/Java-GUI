package Frontend;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import Backend.Member;
import Backend.MemberController;

public class FormLibraryMember extends JFrame {

    private JTextField txtName, txtAddress, txtPhoneNum, txtEmail, txtRegDate;
    private JComboBox<String> cmbType, cmbStatus;
    private JTable table;
    private DefaultTableModel model;

    private int idSelected = -1;

    public FormLibraryMember() {
        setTitle("Library Membership Form");
        setSize(900, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        loadData();
    }

    private void initComponents() {
        JLabel lblName = new JLabel("Name");
        JLabel lblAddress = new JLabel("Address");
        JLabel lblPhoneNum = new JLabel("Phone Number");
        JLabel lblEmail = new JLabel("Email");
        JLabel lblType = new JLabel("Membership Type");
        JLabel lblRegDate = new JLabel("Registration Date (YYYY-MM-DD)");
        JLabel lblStatus = new JLabel("Status");

        txtName = new JTextField();
        txtAddress = new JTextField();
        txtPhoneNum = new JTextField();
        txtEmail = new JTextField();
        txtRegDate = new JTextField(LocalDate.now().toString());

        cmbType = new JComboBox<>(new String[]{"Regular", "Premium", "VIP"});
        cmbStatus = new JComboBox<>(new String[]{"Active", "Inactive"});

        JButton btnSave = new JButton("Save");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnReset = new JButton("Reset");

        btnSave.addActionListener(e -> save());
        btnUpdate.addActionListener(e -> update());
        btnDelete.addActionListener(e -> delete());
        btnReset.addActionListener(e -> resetForm());

        model = new DefaultTableModel(
            new String[]{
                "ID", "Name", "Address", "Phone Number", "Email",
                "Membership Type", "Registration Date", "Status"
            }, 0
        );
        table = new JTable(model);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                fillForm();
            }
        });

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        form.add(lblName);
        form.add(txtName);
        form.add(lblAddress);
        form.add(txtAddress);
        form.add(lblPhoneNum);
        form.add(txtPhoneNum);
        form.add(lblEmail);
        form.add(txtEmail);
        form.add(lblType);
        form.add(cmbType);
        form.add(lblRegDate);
        form.add(txtRegDate);
        form.add(lblStatus);
        form.add(cmbStatus);

        JPanel button = new JPanel();
        button.add(btnSave);
        button.add(btnUpdate);
        button.add(btnDelete);
        button.add(btnReset);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(button, BorderLayout.SOUTH);
    }

    private boolean validateInput() {
        String name = txtName.getText().trim();
        String address = txtAddress.getText().trim();
        String phoneNum = txtPhoneNum.getText().trim();
        String email = txtEmail.getText().trim();
        String regDate = txtRegDate.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Name must not be blank!", "Validation Error", JOptionPane.ERROR_MESSAGE
            );
            txtName.requestFocus();
            return false;
        }

        if (phoneNum.isEmpty() || !phoneNum.matches("^\\+?[0-9 ]+$")) {
            JOptionPane.showMessageDialog(
                this, "Phone number must be all number!",
                "Validation Error", JOptionPane.ERROR_MESSAGE
            );
            txtPhoneNum.requestFocus();
            return false;
        }

        if (address.length() < 10) {
            JOptionPane.showMessageDialog(
                this, "Address must be at least 10 characters!",
                "Validation Error", JOptionPane.ERROR_MESSAGE
            );
            txtAddress.requestFocus();
            return false;
        }

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Email must not be blank!", "Validation Error", JOptionPane.ERROR_MESSAGE
            );
            txtEmail.requestFocus();
            return false;
        }

        try {
            Date.valueOf(regDate);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                this, "Registration date must follow YYYY-MM-DD format!",
                "Validation Error", JOptionPane.ERROR_MESSAGE
            );
            txtRegDate.requestFocus();
            return false;
        }

        return true;
    }

    private void loadData() {
        model.setRowCount(0);
        ArrayList<Member> list = MemberController.getAll();
        for (Member m : list) {
            model.addRow(new Object[]{
                m.getId(),
                m.getName(),
                m.getAddress(),
                m.getPhoneNum(),
                m.getEmail(),
                m.getMembershipType(),
                m.getRegistrationDate(),
                m.getStatus()
            });
        }
    }

    private void save() {
        if (!validateInput()) {
            return;
        }

        Member m = new Member(
            txtName.getText().trim(),
            txtAddress.getText().trim(),
            txtPhoneNum.getText().trim(),
            txtEmail.getText().trim(),
            cmbType.getSelectedItem().toString(),
            txtRegDate.getText().trim(),
            cmbStatus.getSelectedItem().toString()
        );

        if (MemberController.add(m)) {
            JOptionPane.showMessageDialog(this, "Successfully saved");
            loadData();
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save data!");
        }
    }

    private void update() {
        if (idSelected == -1) {
            JOptionPane.showMessageDialog(this, "Select data first");
            return;
        }

        if (!validateInput()) {
            return;
        }

        Member m = new Member(
            idSelected,
            txtName.getText().trim(),
            txtAddress.getText().trim(),
            txtPhoneNum.getText().trim(),
            txtEmail.getText().trim(),
            cmbType.getSelectedItem().toString(),
            txtRegDate.getText().trim(),
            cmbStatus.getSelectedItem().toString()
        );

        if (MemberController.update(m)) {
            JOptionPane.showMessageDialog(this, "Successfully updated");
            loadData();
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update data!");
        }
    }

    private void delete() {
        if (idSelected == -1) {
            JOptionPane.showMessageDialog(this, "Select data first");
            return;
        }

        if (MemberController.delete(idSelected)) {
            JOptionPane.showMessageDialog(this, "Successfully deleted");
            loadData();
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete data!");
        }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        idSelected = Integer.parseInt(model.getValueAt(row, 0).toString());
        txtName.setText(model.getValueAt(row, 1).toString());
        txtAddress.setText(model.getValueAt(row, 2).toString());
        txtPhoneNum.setText(model.getValueAt(row, 3).toString());
        txtEmail.setText(model.getValueAt(row, 4).toString());
        cmbType.setSelectedItem(model.getValueAt(row, 5).toString());
        txtRegDate.setText(model.getValueAt(row, 6).toString());
        cmbStatus.setSelectedItem(model.getValueAt(row, 7).toString());
    }

    private void resetForm() {
        txtName.setText("");
        txtAddress.setText("");
        txtPhoneNum.setText("");
        txtEmail.setText("");
        txtRegDate.setText(LocalDate.now().toString());
        cmbType.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);

        idSelected = -1;
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormLibraryMember().setVisible(true));
    }
}