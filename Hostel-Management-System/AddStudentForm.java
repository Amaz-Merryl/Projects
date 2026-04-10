package Hostel;

import javax.swing.*;
import java.awt.*;

public class AddStudentForm extends JFrame {
    private JTextField nameField, rollNoField, adminNoField, roomNoField, buildingField, addressField, dobField, ageField;
    private DatabaseManager db = DatabaseManager.getInstance();

    public AddStudentForm() {
        setTitle("Add Student");
        setSize(500, 500);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 30, 30));

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Add New Student");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        nameField.setBackground(new Color(50, 50, 50));
        nameField.setForeground(Color.WHITE);
        mainPanel.add(nameField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Roll No:"), gbc);
        gbc.gridx = 1;
        rollNoField = new JTextField(20);
        rollNoField.setBackground(new Color(50, 50, 50));
        rollNoField.setForeground(Color.WHITE);
        mainPanel.add(rollNoField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Admin No:"), gbc);
        gbc.gridx = 1;
        adminNoField = new JTextField(20);
        adminNoField.setBackground(new Color(50, 50, 50));
        adminNoField.setForeground(Color.WHITE);
        mainPanel.add(adminNoField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Room No:"), gbc);
        gbc.gridx = 1;
        roomNoField = new JTextField(20);
        roomNoField.setBackground(new Color(50, 50, 50));
        roomNoField.setForeground(Color.WHITE);
        mainPanel.add(roomNoField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Building:"), gbc);
        gbc.gridx = 1;
        buildingField = new JTextField(20);
        buildingField.setBackground(new Color(50, 50, 50));
        buildingField.setForeground(Color.WHITE);
        mainPanel.add(buildingField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        addressField = new JTextField(20);
        addressField.setBackground(new Color(50, 50, 50));
        addressField.setForeground(Color.WHITE);
        mainPanel.add(addressField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("DOB (DD/MM/YYYY):"), gbc);
        gbc.gridx = 1;
        dobField = new JTextField(20);
        dobField.setBackground(new Color(50, 50, 50));
        dobField.setForeground(Color.WHITE);
        mainPanel.add(dobField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 1;
        ageField = new JTextField(20);
        ageField.setBackground(new Color(50, 50, 50));
        ageField.setForeground(Color.WHITE);
        mainPanel.add(ageField, gbc);

        add(mainPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(new Color(30, 30, 30));
        JButton saveButton = new GradientButton("Save", new Color(40, 80, 40), new Color(60, 100, 60));
        saveButton.addActionListener(e -> saveStudent());
        JButton cancelButton = new GradientButton("Cancel", new Color(80, 20, 20), new Color(100, 40, 40));
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void saveStudent() {
        String name = nameField.getText().trim();
        String rollNo = rollNoField.getText().trim();
        String adminNo = adminNoField.getText().trim();
        String roomNo = roomNoField.getText().trim();
        String building = buildingField.getText().trim();
        String address = addressField.getText().trim();
        String dob = dobField.getText().trim();
        String age = ageField.getText().trim();

        if (name.isEmpty() || rollNo.isEmpty() || adminNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill required fields!");
            return;
        }

        if (db.getStudent(rollNo) != null) {
            JOptionPane.showMessageDialog(this, "Student with this roll number already exists!");
            return;
        }

        StudentData student = new StudentData(name, rollNo, adminNo, roomNo, building, address, dob, age);
        db.addStudent(student);

        JOptionPane.showMessageDialog(this, "Student added successfully!");
        dispose();
    }
}