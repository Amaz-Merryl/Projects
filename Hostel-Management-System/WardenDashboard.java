package Hostel;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.*;

public class WardenDashboard extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;

    private JLabel titleLabel;
    private JLabel sNameLabel, sRollNoLabel, sAdminNoLabel, sRoomNoLabel,
                   sAddressLabel, sBuildingLabel, sDOBLabel, sAgeLabel;

    private JTextField sNameField, sRollNoField, sAdminNoField, sRoomNoField,
                       sAddressField, sAgeField, sDOBField, sBuildingField;

    private JButton saveButton, clearButton, viewButton, updateButton, deleteButton,
                    viewAllButton, complaintsButton, leavesButton, logoutButton;

    private JMenuBar studentMenuBar;
    private JMenu sReport, sManagement, sNotice;
    private JMenuItem sHostelStayReport, sHostelBillReport, sViewComplaints,
                      sViewLeaves, sGenerateNotice, sViewNotices;

    private JPanel mainPanel, formPanel, buttonPanel;
    private DatabaseManager db;

    public WardenDashboard(String username) {
        db = DatabaseManager.getInstance();
        initializeComponents();
        setupLayout();
        setupMenuBar();
        setupFrame();
        setVisible(true);
    }

    private void initializeComponents() {
        // Title with larger, bold font for hierarchy
        titleLabel = new JLabel("STUDENT DETAILS MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0)); // Top/bottom padding

        // Labels with consistent font and color
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Color labelColor = Color.WHITE;

        sNameLabel = new JLabel("Student Name:");
        sNameLabel.setFont(labelFont);
        sNameLabel.setForeground(labelColor);
        sRollNoLabel = new JLabel("Institute Roll Number:");
        sRollNoLabel.setFont(labelFont);
        sRollNoLabel.setForeground(labelColor);
        sAdminNoLabel = new JLabel("Hostel Admission Number:");
        sAdminNoLabel.setFont(labelFont);
        sAdminNoLabel.setForeground(labelColor);
        sRoomNoLabel = new JLabel("Hostel Room Number:");
        sRoomNoLabel.setFont(labelFont);
        sRoomNoLabel.setForeground(labelColor);
        sAddressLabel = new JLabel("Home Address:");
        sAddressLabel.setFont(labelFont);
        sAddressLabel.setForeground(labelColor);
        sBuildingLabel = new JLabel("Hostel Building:");
        sBuildingLabel.setFont(labelFont);
        sBuildingLabel.setForeground(labelColor);
        sDOBLabel = new JLabel("Date of Birth (DD/MM/YYYY):");
        sDOBLabel.setFont(labelFont);
        sDOBLabel.setForeground(labelColor);
        sAgeLabel = new JLabel("Age:");
        sAgeLabel.setFont(labelFont);
        sAgeLabel.setForeground(labelColor);

        // Text fields with consistent styling and preferred size for spacing
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);
        Color fieldBg = new Color(50, 50, 50);
        Color fieldFg = Color.WHITE;
        Dimension fieldSize = new Dimension(250, 25); // Wider for better readability

        sNameField = new JTextField();
        styleTextField(sNameField, fieldFont, fieldBg, fieldFg, fieldSize);
        sRollNoField = new JTextField();
        styleTextField(sRollNoField, fieldFont, fieldBg, fieldFg, fieldSize);
        sAdminNoField = new JTextField();
        styleTextField(sAdminNoField, fieldFont, fieldBg, fieldFg, fieldSize);
        sRoomNoField = new JTextField();
        styleTextField(sRoomNoField, fieldFont, fieldBg, fieldFg, fieldSize);
        sAddressField = new JTextField();
        styleTextField(sAddressField, fieldFont, fieldBg, fieldFg, fieldSize);
        sBuildingField = new JTextField();
        styleTextField(sBuildingField, fieldFont, fieldBg, fieldFg, fieldSize);
        sDOBField = new JTextField();
        styleTextField(sDOBField, fieldFont, fieldBg, fieldFg, fieldSize);
        sAgeField = new JTextField();
        styleTextField(sAgeField, fieldFont, fieldBg, fieldFg, fieldSize);

        // Buttons with existing GradientButton, larger size for touch-friendliness
        Dimension buttonSize = new Dimension(160, 40);
        saveButton = new GradientButton("Save Student", new Color(40, 80, 40), new Color(60, 100, 60));
        styleButton(saveButton, buttonSize);
        clearButton = new GradientButton("Clear Form", new Color(80, 60, 40), new Color(100, 80, 60));
        styleButton(clearButton, buttonSize);
        viewButton = new GradientButton("View Student", new Color(50, 50, 150), new Color(70, 70, 170));
        styleButton(viewButton, buttonSize);
        updateButton = new GradientButton("Update Student", new Color(80, 40, 40), new Color(100, 60, 60));
        styleButton(updateButton, buttonSize);
        deleteButton = new GradientButton("Delete Student", new Color(100, 20, 20), new Color(120, 40, 40));
        styleButton(deleteButton, buttonSize);
        viewAllButton = new GradientButton("View All Students", new Color(80, 60, 120), new Color(100, 80, 140));
        styleButton(viewAllButton, new Dimension(180, 40)); // Slightly wider
        complaintsButton = new GradientButton("View Complaints", new Color(100, 40, 40), new Color(120, 60, 60));
        styleButton(complaintsButton, buttonSize);
        leavesButton = new GradientButton("Manage Leaves", new Color(40, 80, 60), new Color(60, 100, 80));
        styleButton(leavesButton, buttonSize);
        logoutButton = new GradientButton("Logout", new Color(60, 60, 60), new Color(80, 80, 80));
        styleButton(logoutButton, buttonSize);

        // Add listeners (unchanged)
        saveButton.addActionListener(this);
        clearButton.addActionListener(this);
        viewButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        viewAllButton.addActionListener(this);
        complaintsButton.addActionListener(this);
        leavesButton.addActionListener(this);
        logoutButton.addActionListener(this);
    }

    // Helper to style text fields consistently
    private void styleTextField(JTextField field, Font font, Color bg, Color fg, Dimension size) {
        field.setFont(font);
        field.setBackground(bg);
        field.setForeground(fg);
        field.setPreferredSize(size);
        field.setMinimumSize(size);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 70), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10))); // Padding inside border
    }

    // Helper to style buttons (flat-ish with subtle effects already in GradientButton)
    private void styleButton(JButton button, Dimension size) {
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setPreferredSize(size);
        button.setMinimumSize(size);
        button.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0)); // Flat: no border
        button.setFocusPainted(false); // Minimal focus
    }

    private void setupLayout() {
        // Main panel with generous padding
        mainPanel = new JPanel(new BorderLayout(20, 20)); // Larger gaps
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30)); // Overall margins

        // Form panel: Simplified border, larger spacing in GridBag
        formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(50, 50, 50));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 70), 1), // Subtle line
            BorderFactory.createEmptyBorder(20, 20, 20, 20))); // Padding
        JLabel formTitle = new JLabel("Student Information");
        formTitle.setFont(new Font("Arial", Font.BOLD, 18));
        formTitle.setForeground(Color.WHITE);
        formTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0)); // Space below header
        formPanel.add(formTitle, new Cell(0, 0, 2, 1)); // Span row

        // GridBag for fields: Larger insets, weights for expansion
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // Increased spacing
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        int row = 1; // Start after title

        addFormField(formPanel, gbc, sNameLabel, sNameField, 0, row++);
        addFormField(formPanel, gbc, sRollNoLabel, sRollNoField, 0, row++);
        addFormField(formPanel, gbc, sAdminNoLabel, sAdminNoField, 0, row++);
        addFormField(formPanel, gbc, sRoomNoLabel, sRoomNoField, 0, row++);
        addFormField(formPanel, gbc, sBuildingLabel, sBuildingField, 0, row++);
        addFormField(formPanel, gbc, sAddressLabel, sAddressField, 0, row++);
        addFormField(formPanel, gbc, sDOBLabel, sDOBField, 0, row++);
        addFormField(formPanel, gbc, sAgeLabel, sAgeField, 0, row++);

        // Button panel: Vertical BoxLayout for better spacing and responsiveness
        buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(30, 30, 30));
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        // Group 1: Core actions
        JPanel coreGroup = createButtonGroup("Core Actions", 20);
        coreGroup.add(saveButton);
        coreGroup.add(Box.createVerticalStrut(10));
        coreGroup.add(updateButton);
        coreGroup.add(Box.createVerticalStrut(10));
        coreGroup.add(viewButton);
        coreGroup.add(Box.createVerticalStrut(10));
        coreGroup.add(deleteButton);
        coreGroup.add(Box.createVerticalStrut(10));
        coreGroup.add(clearButton);
        buttonPanel.add(coreGroup);
        buttonPanel.add(Box.createVerticalStrut(30)); // Space between groups

        // Group 2: Management
        JPanel mgmtGroup = createButtonGroup("Management", 20);
        mgmtGroup.add(viewAllButton);
        mgmtGroup.add(Box.createVerticalStrut(10));
        mgmtGroup.add(complaintsButton);
        mgmtGroup.add(Box.createVerticalStrut(10));
        mgmtGroup.add(leavesButton);
        buttonPanel.add(mgmtGroup);
        buttonPanel.add(Box.createVerticalStrut(20));

        // Logout at bottom
        JPanel logoutGroup = createButtonGroup("Session", 20);
        logoutGroup.add(logoutButton);
        buttonPanel.add(logoutGroup);

        // Overall layout: Form left, buttons right for spaciousness
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, buttonPanel);
        splitPane.setResizeWeight(0.6); // Form takes 60% width
        splitPane.setBorder(BorderFactory.createEmptyBorder()); // No divider border
        splitPane.setContinuousLayout(true); // Smooth resize
        splitPane.setOneTouchExpandable(false);

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(splitPane, BorderLayout.CENTER);

        this.add(mainPanel);
    }

    // Helper for button groups with headers
    private JPanel createButtonGroup(String title, int strutSize) {
        JPanel group = new JPanel();
        group.setLayout(new BoxLayout(group, BoxLayout.Y_AXIS));
        group.setBackground(new Color(30, 30, 30));
        group.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel header = new JLabel(title);
        header.setFont(new Font("Arial", Font.BOLD, 16));
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        group.add(header);

        return group;
    }

    // Helper Cell class for spanning (simple wrapper)
    private static class Cell extends GridBagConstraints {
        public Cell(int gridx, int gridy, int gridwidth, int gridheight) {
            this.gridx = gridx;
            this.gridy = gridy;
            this.gridwidth = gridwidth;
            this.gridheight = gridheight;
        }
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, JLabel label, JTextField field, int gridx, int gridy) {
        // Reset for each
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }

    private void setupMenuBar() {
        // Unchanged, but set background for consistency
        studentMenuBar = new JMenuBar();
        studentMenuBar.setBackground(new Color(40, 40, 40));
        studentMenuBar.setForeground(Color.WHITE);
        studentMenuBar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5)); // Padding

        sReport = new JMenu("Reports");
        sReport.setForeground(Color.WHITE);
        sManagement = new JMenu("Management");
        sManagement.setForeground(Color.WHITE);
        sNotice = new JMenu("Notices");
        sNotice.setForeground(Color.WHITE);

        sHostelStayReport = new JMenuItem("Hostel Stay Report");
        sHostelStayReport.setForeground(Color.WHITE);
        sHostelBillReport = new JMenuItem("Hostel Bill Report");
        sHostelBillReport.setForeground(Color.WHITE);
        sViewComplaints = new JMenuItem("View All Complaints");
        sViewComplaints.setForeground(Color.WHITE);
        sViewLeaves = new JMenuItem("View Leave Applications");
        sViewLeaves.setForeground(Color.WHITE);
        sGenerateNotice = new JMenuItem("Generate Notice");
        sGenerateNotice.setForeground(Color.WHITE);
        sViewNotices = new JMenuItem("View All Notices");
        sViewNotices.setForeground(Color.WHITE);

        sHostelStayReport.addActionListener(this);
        sHostelBillReport.addActionListener(this);
        sViewComplaints.addActionListener(this);
        sViewLeaves.addActionListener(this);
        sGenerateNotice.addActionListener(this);
        sViewNotices.addActionListener(this);

        sReport.add(sHostelStayReport);
        sReport.add(sHostelBillReport);
        sManagement.add(sViewComplaints);
        sManagement.add(sViewLeaves);
        sNotice.add(sGenerateNotice);
        sNotice.add(sViewNotices);

        studentMenuBar.add(sReport);
        studentMenuBar.add(sManagement);
        studentMenuBar.add(sNotice);

        this.setJMenuBar(studentMenuBar);
    }

    private void setupFrame() {
        this.setTitle("Warden Dashboard - Student Details Management");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 800); // Larger default for spaciousness
        this.setLocationRelativeTo(null);
        this.setResizable(true);
        this.getContentPane().setBackground(new Color(30, 30, 30));
        // Pack to fit components
        pack();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "Save Student":
                saveStudent();
                break;
            case "Clear Form":
                clearForm();
                break;
            case "View Student":
                viewStudent();
                break;
            case "Update Student":
                updateStudent();
                break;
            case "Delete Student":
                deleteStudent();
                break;
            case "View All Students":
                viewAllStudents();
                break;
            case "View Complaints":
            case "View All Complaints":
                viewComplaints();
                break;
            case "Manage Leaves":
            case "View Leave Applications":
                manageLeavesDialog();
                break;
            case "Logout":
                logout();
                break;
            case "Hostel Stay Report":
                generateHostelStayReport();
                break;
            case "Hostel Bill Report":
                generateBillReport();
                break;
            case "Generate Notice":
                generateNotice();
                break;
            case "View All Notices":
                viewAllNotices();
                break;
        }
    }

    private void saveStudent() {
        if (validateInput()) {
            String rollNo = sRollNoField.getText().trim();
            if (db.getStudentDatabase().containsKey(rollNo)) {
                showMessage("Student with this roll number already exists!");
                return;
            }
            StudentData student = new StudentData(
                sNameField.getText().trim(),
                sRollNoField.getText().trim(),
                sAdminNoField.getText().trim(),
                sRoomNoField.getText().trim(),
                sBuildingField.getText().trim(),
                sAddressField.getText().trim(),
                sDOBField.getText().trim(),
                sAgeField.getText().trim()
            );
            db.addStudent(student);
            showMessage("Student details saved successfully!");
            clearForm();
        }
    }

    private void updateStudent() {
        String rollNo = sRollNoField.getText().trim();
        if (rollNo.isEmpty()) {
            showMessage("Please enter roll number to update student!");
            return;
        }
        if (db.getStudent(rollNo) == null) {
            showMessage("Student not found!");
            return;
        }
        if (validateInput()) {
            StudentData student = new StudentData(
                sNameField.getText().trim(),
                sRollNoField.getText().trim(),
                sAdminNoField.getText().trim(),
                sRoomNoField.getText().trim(),
                sBuildingField.getText().trim(),
                sAddressField.getText().trim(),
                sDOBField.getText().trim(),
                sAgeField.getText().trim()
            );
            db.updateStudent(student);
            showMessage("Student details updated successfully!");
        }
    }

    private void deleteStudent() {
        String rollNo = JOptionPane.showInputDialog(this, "Enter Roll Number to delete:");
        if (rollNo != null && !rollNo.trim().isEmpty()) {
            if (db.getStudent(rollNo.trim()) != null) {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    db.deleteStudent(rollNo.trim());
                    showMessage("Student deleted successfully!");
                    clearForm();
                }
            } else {
                showMessage("Student not found!");
            }
        }
    }

    private void viewStudent() {
        String rollNo = JOptionPane.showInputDialog(this,
            "Enter Roll Number to view student details:");
        if (rollNo != null && !rollNo.trim().isEmpty()) {
            StudentData student = db.getStudent(rollNo.trim());
            if (student != null) {
                populateFields(student);
                showMessage("Student details loaded successfully!");
            } else {
                showMessage("Student not found!");
            }
        }
    }

    private void viewAllStudents() {
        Map<String, StudentData> students = db.getStudentDatabase();

        if (students.isEmpty()) {
            showMessage("No students in database!");
            return;
        }

        String[] columns = {"Roll No", "Name", "Room", "Building", "Admission No"};
        Object[][] data = new Object[students.size()][5];

        int i = 0;
        for (StudentData student : students.values()) {
            data[i][0] = student.rollNo;
            data[i][1] = student.name;
            data[i][2] = student.roomNo;
            data[i][3] = student.building;
            data[i][4] = student.adminNo;
            i++;
        }

        JTable table = new JTable(data, columns);
        table.setBackground(new Color(50, 50, 50));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(40, 40, 40));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(700, 400));

        JOptionPane.showMessageDialog(this, scrollPane,
            "All Students (" + students.size() + ")", JOptionPane.INFORMATION_MESSAGE);
    }

    private void viewComplaints() {
        ArrayList<ComplaintData> complaints = db.getComplaints();

        if (complaints.isEmpty()) {
            showMessage("No complaints registered!");
            return;
        }

        String[] columns = {"ID", "Student", "Roll No", "Category", "Status", "Date"};
        Object[][] data = new Object[complaints.size()][6];

        for (int i = 0; i < complaints.size(); i++) {
            ComplaintData comp = complaints.get(i);
            data[i][0] = comp.complaintId;
            data[i][1] = comp.studentName;
            data[i][2] = comp.rollNo;
            data[i][3] = comp.category;
            data[i][4] = comp.status;
            data[i][5] = comp.date;
        }

        JTable table = new JTable(data, columns);
        table.setBackground(new Color(50, 50, 50));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(40, 40, 40));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(800, 400));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 30));
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton resolveButton = new GradientButton("Mark as Resolved", new Color(40, 80, 40), new Color(60, 100, 60));
        resolveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    String id = (String) data[row][0];
                    db.updateComplaintStatus(id, "Resolved");
                    showMessage("Complaint marked as resolved!");
                    dialog.dispose();
                    viewComplaints();
                } else {
                    showMessage("Please select a complaint!");
                }
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(30, 30, 30));
        buttonPanel.add(resolveButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        JDialog dialog = new JDialog(this, "Complaints Management", true);
        dialog.getContentPane().setBackground(new Color(30, 30, 30));
        dialog.add(panel);
        dialog.setSize(850, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void manageLeavesDialog() {
        ArrayList<LeaveApplication> leaves = db.getLeaveApplications();

        if (leaves.isEmpty()) {
            showMessage("No leave applications!");
            return;
        }

        String[] columns = {"ID", "Student", "Roll No", "From", "To", "Status", "Applied"};
        Object[][] data = new Object[leaves.size()][7];

        for (int i = 0; i < leaves.size(); i++) {
            LeaveApplication leave = leaves.get(i);
            data[i][0] = leave.leaveId;
            data[i][1] = leave.studentName;
            data[i][2] = leave.rollNo;
            data[i][3] = leave.fromDate;
            data[i][4] = leave.toDate;
            data[i][5] = leave.status;
            data[i][6] = leave.appliedDate;
        }

        JTable table = new JTable(data, columns);
        table.setBackground(new Color(50, 50, 50));
        table.setForeground(Color.WHITE);
        table.getTableHeader().setBackground(new Color(40, 40, 40));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(900, 400));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 30));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(30, 30, 30));
        JButton approveButton = new GradientButton("Approve", new Color(40, 80, 40), new Color(60, 100, 60));
        JButton rejectButton = new GradientButton("Reject", new Color(100, 20, 20), new Color(120, 40, 40));

        approveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    String id = (String) data[row][0];
                    db.updateLeaveStatus(id, "Approved");
                    showMessage("Leave application approved!");
                    dialog.dispose();
                    manageLeavesDialog();
                } else {
                    showMessage("Please select a leave application!");
                }
            }
        });

        rejectButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    String id = (String) data[row][0];
                    db.updateLeaveStatus(id, "Rejected");
                    showMessage("Leave application rejected!");
                    dialog.dispose();
                    manageLeavesDialog();
                } else {
                    showMessage("Please select a leave application!");
                }
            }
        });

        buttonPanel.add(approveButton);
        buttonPanel.add(rejectButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        JDialog dialog = new JDialog(this, "Leave Applications Management", true);
        dialog.getContentPane().setBackground(new Color(30, 30, 30));
        dialog.add(panel);
        dialog.setSize(950, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void generateHostelStayReport() {
        Map<String, StudentData> students = db.getStudentDatabase();
        StringBuilder report = new StringBuilder();
        report.append("===== HOSTEL STAY REPORT =====\n");
        report.append("Generated on: ").append(new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date())).append("\n\n");
        report.append("Total Students: ").append(students.size()).append("\n\n");

        Map<String, Integer> buildingCount = new HashMap<>();
        for (StudentData student : students.values()) {
            buildingCount.put(student.building, buildingCount.getOrDefault(student.building, 0) + 1);
        }

        report.append("Students per Building:\n");
        for (Map.Entry<String, Integer> entry : buildingCount.entrySet()) {
            report.append(entry.getKey()).append(": ").append(entry.getValue()).append(" students\n");
        }

        JTextArea textArea = new JTextArea(report.toString());
        textArea.setEditable(false);
        textArea.setBackground(new Color(50, 50, 50));
        textArea.setForeground(Color.WHITE);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));
        JOptionPane.showMessageDialog(this, scrollPane, "Hostel Stay Report", JOptionPane.INFORMATION_MESSAGE);
    }

    private void generateBillReport() {
        Map<String, StudentData> students = db.getStudentDatabase();
        StringBuilder report = new StringBuilder();
        report.append("===== HOSTEL BILL REPORT =====\n");
        report.append("Generated on: ").append(new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date())).append("\n\n");

        int totalPaid = 0, totalPending = 0;
        for (StudentData student : students.values()) {
            if ("Paid".equals(student.feeStatus)) totalPaid++;
            else totalPending++;
        }

        report.append("Total Students: ").append(students.size()).append("\n");
        report.append("Fees Paid: ").append(totalPaid).append("\n");
        report.append("Fees Pending: ").append(totalPending).append("\n\n");
        report.append("Total Revenue Collected: ₹").append(totalPaid * 40000).append("\n");
        report.append("Pending Amount: ₹").append(totalPending * 40000).append("\n");

        JTextArea textArea = new JTextArea(report.toString());
        textArea.setEditable(false);
        textArea.setBackground(new Color(50, 50, 50));
        textArea.setForeground(Color.WHITE);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 250));
        JOptionPane.showMessageDialog(this, scrollPane, "Bill Report", JOptionPane.INFORMATION_MESSAGE);
    }

    private void generateNotice() {
        String notice = JOptionPane.showInputDialog(this, "Enter notice text:");
        if (notice != null && !notice.trim().isEmpty()) {
            db.addNotice(notice.trim());
            showMessage("Notice generated successfully!");
        }
    }

    private void viewAllNotices() {
        ArrayList<String> notices = db.getNotices();
        StringBuilder noticeText = new StringBuilder("===== ALL NOTICES =====\n\n");

        int count = 1;
        for (String notice : notices) {
            noticeText.append(count++).append(". ").append(notice).append("\n\n");
        }

        JTextArea textArea = new JTextArea(noticeText.toString());
        textArea.setEditable(false);
        textArea.setBackground(new Color(50, 50, 50));
        textArea.setForeground(Color.WHITE);
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        JOptionPane.showMessageDialog(this, scrollPane, "All Notices", JOptionPane.INFORMATION_MESSAGE);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?", "Logout Confirmation",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginPage();
        }
    }

    private void populateFields(StudentData student) {
        sNameField.setText(student.name);
        sRollNoField.setText(student.rollNo);
        sAdminNoField.setText(student.adminNo);
        sRoomNoField.setText(student.roomNo);
        sBuildingField.setText(student.building);
        sAddressField.setText(student.address);
        sDOBField.setText(student.dob);
        sAgeField.setText(student.age);
    }

    private void clearForm() {
        sNameField.setText("");
        sRollNoField.setText("");
        sAdminNoField.setText("");
        sRoomNoField.setText("");
        sBuildingField.setText("");
        sAddressField.setText("");
        sDOBField.setText("");
        sAgeField.setText("");
        sNameField.requestFocus();
    }

    private boolean validateInput() {
        if (sNameField.getText().trim().isEmpty()) {
            showMessage("Please enter student name!");
            sNameField.requestFocus();
            return false;
        }
        if (sRollNoField.getText().trim().isEmpty()) {
            showMessage("Please enter roll number!");
            sRollNoField.requestFocus();
            return false;
        }
        if (sAdminNoField.getText().trim().isEmpty()) {
            showMessage("Please enter admission number!");
            sAdminNoField.requestFocus();
            return false;
        }
        return true;

    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}