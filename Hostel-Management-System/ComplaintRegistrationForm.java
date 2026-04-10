package Hostel;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ComplaintRegistrationForm extends JFrame {
    private JTextArea descriptionArea;
    private String studentName, rollNo;

    public ComplaintRegistrationForm(String studentName, String rollNo) {
        this.studentName = studentName;
        this.rollNo = rollNo;

        setTitle("Register Complaint");
        setSize(500, 400);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 30, 30));

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Complaint Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        String[] categories = {"Maintenance", "Electrical", "Plumbing", "Food Quality", "Cleanliness", "Other"};
        JComboBox categoryBox = new JComboBox(categories);
        categoryBox.setBackground(new Color(50, 50, 50));
        categoryBox.setForeground(Color.WHITE);
        mainPanel.add(categoryBox, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Description:"), gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        descriptionArea = new JTextArea(8, 30);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBackground(new Color(50, 50, 50));
        descriptionArea.setForeground(Color.WHITE);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        mainPanel.add(scrollPane, gbc);

        add(mainPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(new Color(30, 30, 30));
        JButton submitButton = new GradientButton("Submit Complaint", new Color(40, 80, 40), new Color(60, 100, 60));
        submitButton.addActionListener(e -> submitComplaint(categoryBox.getSelectedItem().toString()));
        JButton cancelButton = new GradientButton("Cancel", new Color(80, 20, 20), new Color(100, 40, 40));
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(submitButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void submitComplaint(String category) {
        String description = descriptionArea.getText().trim();
        if (description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter complaint description!");
            return;
        }

        String complaintId = "C" + System.currentTimeMillis();
        String date = new SimpleDateFormat("dd/MM/yyyy").format(new Date());

        ComplaintData complaint = new ComplaintData(complaintId, studentName, rollNo, category, description, date);
        DatabaseManager.getInstance().addComplaint(complaint);

        JOptionPane.showMessageDialog(this, "Complaint registered successfully!\nComplaint ID: " + complaintId);
        dispose();
    }
}