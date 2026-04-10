package Hostel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.*;

public class DeputyWardenDashboard extends JFrame {
    private static final long serialVersionUID = 1L;
    private DatabaseManager db;

    public DeputyWardenDashboard(String username) {
        super("Deputy Warden Dashboard - MSEC Hostel Management");
        db = DatabaseManager.getInstance();
        setSize(900, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(30, 30, 30));

        createHeaderPanel();
        createDashboardPanel();
        createLogoutButton();

        setVisible(true);
    }

    private void createHeaderPanel() {
        JPanel headerPanel = new GradientPanel(new Color(40, 40, 40), new Color(60, 60, 60));
        headerPanel.setBounds(0, 0, 900, 80);
        headerPanel.setLayout(null);

        JLabel titleLabel = new JLabel("Deputy Warden Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(30, 25, 400, 30);
        headerPanel.add(titleLabel);

        add(headerPanel);
    }

    private void createDashboardPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 20, 20));
        panel.setBounds(50, 120, 800, 380);
        panel.setBackground(new Color(50, 50, 50));

        panel.add(createDashboardButton("View All Students", e -> viewAllStudents()));
        panel.add(createDashboardButton("View Complaints", e -> viewComplaints()));
        panel.add(createDashboardButton("View Leave Applications", e -> viewLeaves()));
        panel.add(createDashboardButton("View Notices", e -> viewNotices()));
        panel.add(createDashboardButton("Generate Reports", e -> generateReports()));
        panel.add(createDashboardButton("Hostel Statistics", e -> showStatistics()));
        panel.add(createDashboardButton("Add Student", e -> new AddStudentForm()));
        panel.add(createDashboardButton("Add Warden", e -> new AddWardenForm()));

        add(panel);
    }

    private JButton createDashboardButton(String text, ActionListener listener) {
        JButton button = new GradientButton(text, new Color(50, 50, 150), new Color(70, 70, 170));
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.addActionListener(listener);
        return button;
    }

    private void viewAllStudents() {
        Map<String, StudentData> students = db.getStudentDatabase();

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students in database!");
            return;
        }

        String[] columns = {"Roll No", "Name", "Room", "Building", "Contact"};
        Object[][] data = new Object[students.size()][5];

        int i = 0;
        for (StudentData student : students.values()) {
            data[i][0] = student.rollNo;
            data[i][1] = student.name;
            data[i][2] = student.roomNo;
            data[i][3] = student.building;
            data[i][4] = student.contactNumber;
            i++;
        }

        JTable table = new JTable(data, columns);
        table.setBackground(new Color(50, 50, 50));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(40, 40, 40));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(700, 400));
        JOptionPane.showMessageDialog(this, scrollPane, "All Students", JOptionPane.INFORMATION_MESSAGE);
    }

    private void viewComplaints() {
        ArrayList<ComplaintData> complaints = db.getComplaints();

        if (complaints.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No complaints registered!");
            return;
        }

        String[] columns = {"ID", "Student", "Category", "Status", "Date"};
        Object[][] data = new Object[complaints.size()][5];

        for (int i = 0; i < complaints.size(); i++) {
            ComplaintData comp = complaints.get(i);
            data[i][0] = comp.complaintId;
            data[i][1] = comp.studentName;
            data[i][2] = comp.category;
            data[i][3] = comp.status;
            data[i][4] = comp.date;
        }

        JTable table = new JTable(data, columns);
        table.setBackground(new Color(50, 50, 50));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(40, 40, 40));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(700, 400));
        JOptionPane.showMessageDialog(this, scrollPane, "Complaints", JOptionPane.INFORMATION_MESSAGE);
    }

    private void viewLeaves() {
        ArrayList<LeaveApplication> leaves = db.getLeaveApplications();

        if (leaves.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No leave applications!");
            return;
        }

        String[] columns = {"ID", "Student", "From", "To", "Status"};
        Object[][] data = new Object[leaves.size()][5];

        for (int i = 0; i < leaves.size(); i++) {
            LeaveApplication leave = leaves.get(i);
            data[i][0] = leave.leaveId;
            data[i][1] = leave.studentName;
            data[i][2] = leave.fromDate;
            data[i][3] = leave.toDate;
            data[i][4] = leave.status;
        }

        JTable table = new JTable(data, columns);
        table.setBackground(new Color(50, 50, 50));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(40, 40, 40));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(700, 400));
        JOptionPane.showMessageDialog(this, scrollPane, "Leave Applications", JOptionPane.INFORMATION_MESSAGE);
    }

    private void viewNotices() {
        ArrayList<String> notices = db.getNotices();
        StringBuilder noticeText = new StringBuilder("===== HOSTEL NOTICES =====\n\n");

        int count = 1;
        for (String notice : notices) {
            noticeText.append(count++).append(". ").append(notice).append("\n\n");
        }

        JTextArea textArea = new JTextArea(noticeText.toString());
        textArea.setEditable(false);
        textArea.setBackground(new Color(50, 50, 50));
        textArea.setForeground(Color.WHITE);
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        JOptionPane.showMessageDialog(this, scrollPane, "Notices", JOptionPane.INFORMATION_MESSAGE);
    }

    private void generateReports() {
        String[] options = {"Hostel Stay Report", "Bill Report", "Complaint Report", "Leave Report"};
        String choice = (String) JOptionPane.showInputDialog(this, "Select Report Type:",
            "Generate Report", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice == null) return;

        StringBuilder report = new StringBuilder();
        report.append("===== ").append(choice.toUpperCase()).append(" =====\n");
        report.append("Generated on: ").append(new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date())).append("\n\n");

        switch (choice) {
            case "Hostel Stay Report":
                Map<String, StudentData> students = db.getStudentDatabase();
                report.append("Total Students: ").append(students.size()).append("\n\n");

                Map<String, Integer> buildingCount = new HashMap<>();
                for (StudentData student : students.values()) {
                    buildingCount.put(student.building, buildingCount.getOrDefault(student.building, 0) + 1);
                }

                report.append("Students per Building:\n");
                for (Map.Entry<String, Integer> entry : buildingCount.entrySet()) {
                    report.append(" ").append(entry.getKey()).append(": ").append(entry.getValue()).append(" students\n");
                }
                break;

            case "Bill Report":
                Map<String, StudentData> allStudents = db.getStudentDatabase();
                int paid = 0, pending = 0;
                for (StudentData s : allStudents.values()) {
                    if ("Paid".equals(s.feeStatus)) paid++;
                    else pending++;
                }
                report.append("Total Students: ").append(allStudents.size()).append("\n");
                report.append("Fees Paid: ").append(paid).append("\n");
                report.append("Fees Pending: ").append(pending).append("\n\n");
                report.append("Revenue Collected: ₹").append(paid * 40000).append("\n");
                report.append("Pending Amount: ₹").append(pending * 40000).append("\n");
                break;

            case "Complaint Report":
                ArrayList<ComplaintData> complaints = db.getComplaints();
                int resolved = 0, pendingComplaints = 0;
                Map<String, Integer> categoryCount = new HashMap<>();
                for (ComplaintData c : complaints) {
                    categoryCount.put(c.category, categoryCount.getOrDefault(c.category, 0) + 1);
                    if ("Resolved".equals(c.status)) resolved++;
                    else pendingComplaints++;
                }
                report.append("Total Complaints: ").append(complaints.size()).append("\n");
                report.append("Resolved: ").append(resolved).append("\n");
                report.append("Pending: ").append(pendingComplaints).append("\n\n");
                report.append("Complaints by Category:\n");
                for (Map.Entry<String, Integer> entry : categoryCount.entrySet()) {
                    report.append(" ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
                }
                break;

            case "Leave Report":
                ArrayList<LeaveApplication> leaves = db.getLeaveApplications();
                int approved = 0, rejected = 0, pendingLeaves = 0;

                for (LeaveApplication l : leaves) {
                    switch (l.status) {
                        case "Approved": approved++; break;
                        case "Rejected": rejected++; break;
                        default: pendingLeaves++; break;
                    }
                }

                report.append("Total Leave Applications: ").append(leaves.size()).append("\n");
                report.append("Approved: ").append(approved).append("\n");
                report.append("Rejected: ").append(rejected).append("\n");
                report.append("Pending: ").append(pendingLeaves).append("\n");
                break;
        }

        JTextArea textArea = new JTextArea(report.toString());
        textArea.setEditable(false);
        textArea.setBackground(new Color(50, 50, 50));
        textArea.setForeground(Color.WHITE);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        JOptionPane.showMessageDialog(this, scrollPane, choice, JOptionPane.INFORMATION_MESSAGE);
    }

    private void showStatistics() {
        Map<String, StudentData> students = db.getStudentDatabase();
        ArrayList<ComplaintData> complaints = db.getComplaints();
        ArrayList<LeaveApplication> leaves = db.getLeaveApplications();

        StringBuilder stats = new StringBuilder();
        stats.append("===== HOSTEL STATISTICS =====\n\n");
        stats.append("STUDENT INFORMATION:\n");
        stats.append(" Total Students: ").append(students.size()).append("\n");

        Map<String, Integer> buildingCount = new HashMap<>();
        for (StudentData s : students.values()) {
            buildingCount.put(s.building, buildingCount.getOrDefault(s.building, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : buildingCount.entrySet()) {
            stats.append(" ").append(entry.getKey()).append(": ").append(entry.getValue()).append(" students\n");
        }
        stats.append("\nCOMPLAINTS:\n");
        stats.append(" Total Complaints: ").append(complaints.size()).append("\n");
        int pendingComplaints = 0;
        for (ComplaintData c : complaints) {
            if ("Pending".equals(c.status)) pendingComplaints++;
        }
        stats.append(" Pending Complaints: ").append(pendingComplaints).append("\n");

        stats.append("\nLEAVE APPLICATIONS:\n");
        stats.append(" Total Leaves: ").append(leaves.size()).append("\n");
        int pendingLeaves = 0;
        for (LeaveApplication l : leaves) {
            if ("Pending".equals(l.status)) pendingLeaves++;
        }
        stats.append(" Pending Leaves: ").append(pendingLeaves).append("\n");

        JTextArea textArea = new JTextArea(stats.toString());
        textArea.setEditable(false);
        textArea.setBackground(new Color(50, 50, 50));
        textArea.setForeground(Color.WHITE);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        JOptionPane.showMessageDialog(this, scrollPane, "Hostel Statistics", JOptionPane.INFORMATION_MESSAGE);
    }

    private void createLogoutButton() {
        JButton logoutButton = new GradientButton("Logout", new Color(80,20, 20), new Color(100, 40, 40));
        logoutButton.setBounds(780, 510, 100, 40);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 12));

        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?", "Logout Confirmation",
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginPage();
            }
        });
        add(logoutButton);
    }
}