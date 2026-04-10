package Hostel;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LeaveApplicationForm extends JFrame {
    private JTextField fromDateField, toDateField;
    private JTextArea reasonArea;
    private String studentName, rollNo;

    public LeaveApplicationForm(String studentName, String rollNo) {
        this.studentName = studentName;
        this.rollNo = rollNo;

        setTitle("Apply for Leave");
        setSize(500, 450);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 30, 30));

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Leave Application");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("From Date (DD/MM/YYYY):"), gbc);
        gbc.gridx = 1;
        fromDateField = new JTextField(15);
        fromDateField.setBackground(new Color(50, 50, 50));
        fromDateField.setForeground(Color.WHITE);
        mainPanel.add(fromDateField, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("To Date (DD/MM/YYYY):"), gbc);
        gbc.gridx = 1;
        toDateField = new JTextField(15);
        toDateField.setBackground(new Color(50, 50, 50));
        toDateField.setForeground(Color.WHITE);
        mainPanel.add(toDateField, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Reason:"), gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        reasonArea = new JTextArea(8, 30);
        reasonArea.setLineWrap(true);
        reasonArea.setWrapStyleWord(true);
        reasonArea.setBackground(new Color(50, 50, 50));
        reasonArea.setForeground(Color.WHITE);
        reasonArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(reasonArea);
        mainPanel.add(scrollPane, gbc);

        add(mainPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(new Color(30, 30, 30));
        JButton submitButton = new GradientButton("Submit Application", new Color(40, 80, 40), new Color(60, 100, 60));
        submitButton.addActionListener(e -> submitLeaveApplication());
        JButton cancelButton = new GradientButton("Cancel", new Color(80, 20, 20), new Color(100, 40, 40));
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(submitButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void submitLeaveApplication() {
        String fromDate = fromDateField.getText().trim();
        String toDate = toDateField.getText().trim();
        String reason = reasonArea.getText().trim();

        if (fromDate.isEmpty() || toDate.isEmpty() || reason.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        String leaveId = "L" + System.currentTimeMillis();
        String appliedDate = new SimpleDateFormat("dd/MM/yyyy").format(new Date());

        LeaveApplication leave = new LeaveApplication(leaveId, studentName, rollNo, fromDate, toDate, reason, appliedDate);
        DatabaseManager.getInstance().addLeaveApplication(leave);

        JOptionPane.showMessageDialog(this, "Leave application submitted successfully!\nApplication ID: " + leaveId);
        dispose();
    }
}