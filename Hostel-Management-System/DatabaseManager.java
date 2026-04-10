package Hostel;

import javax.swing.*;
import java.sql.*;
import java.util.*;

public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection conn;

    private DatabaseManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hostel_db", "root", "Amaz@2006"
            );
            createTables();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Database connection failed:\n" + e.getMessage());
            System.exit(1);
        }
    }

    private void createTables() {
        try {
            Statement st = conn.createStatement();
            st.execute("CREATE TABLE IF NOT EXISTS users (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "username VARCHAR(50) UNIQUE NOT NULL," +
                "password VARCHAR(255) NOT NULL," +
                "role ENUM('Hosteller', 'Warden', 'Deputy Warden') NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")");
            st.execute("CREATE TABLE IF NOT EXISTS students (" +
                "rollNo VARCHAR(20) PRIMARY KEY," +
                "name VARCHAR(100) NOT NULL," +
                "adminNo VARCHAR(20) NOT NULL," +
                "roomNo VARCHAR(10) NOT NULL," +
                "building VARCHAR(50) NOT NULL," +
                "address TEXT," +
                "dob VARCHAR(10)," +
                "age VARCHAR(10)," +
                "contactNumber VARCHAR(15)," +
                "email VARCHAR(100)," +
                "messPlan VARCHAR(50) DEFAULT 'Standard Plan'," +
                "feeStatus VARCHAR(20) DEFAULT 'Pending'," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")");
            st.execute("CREATE TABLE IF NOT EXISTS complaints (" +
                "complaintId VARCHAR(20) PRIMARY KEY," +
                "studentName VARCHAR(100) NOT NULL," +
                "rollNo VARCHAR(20) NOT NULL," +
                "category VARCHAR(50) NOT NULL," +
                "description TEXT NOT NULL," +
                "status VARCHAR(20) DEFAULT 'Pending'," +
                "date VARCHAR(10) NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (rollNo) REFERENCES students(rollNo) ON DELETE CASCADE" +
                ")");
            st.execute("CREATE TABLE IF NOT EXISTS leave_applications (" +
                "leaveId VARCHAR(20) PRIMARY KEY," +
                "studentName VARCHAR(100) NOT NULL," +
                "rollNo VARCHAR(20) NOT NULL," +
                "fromDate VARCHAR(10) NOT NULL," +
                "toDate VARCHAR(10) NOT NULL," +
                "reason TEXT NOT NULL," +
                "status VARCHAR(20) DEFAULT 'Pending'," +
                "appliedDate VARCHAR(10) NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (rollNo) REFERENCES students(rollNo) ON DELETE CASCADE" +
                ")");
            st.execute("CREATE TABLE IF NOT EXISTS notices (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "notice TEXT NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")");
            st.execute("CREATE TABLE IF NOT EXISTS wardens (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "username VARCHAR(50) UNIQUE NOT NULL," +
                "name VARCHAR(100) NOT NULL," +
                "building_assigned VARCHAR(50) NOT NULL," +
                "contact_number VARCHAR(15)," +
                "email VARCHAR(100)," +
                "join_date DATE DEFAULT CURDATE()," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE" +
                ")");
            st.execute("CREATE TABLE IF NOT EXISTS buildings (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "block_name VARCHAR(10) UNIQUE NOT NULL," +
                "total_rooms INT NOT NULL," +
                "capacity INT NOT NULL," +
                "warden_username VARCHAR(50)," +
                "description TEXT," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (warden_username) REFERENCES users(username) ON DELETE SET NULL" +
                ")");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error creating tables: " + e.getMessage());
        }
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    // ===== User Authentication =====
    public String authenticateUser(String username, String password, String role) {
        try {
            String sql = "SELECT * FROM users WHERE username=? AND password=? AND role=?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, role); // Now uses the selected role directly (e.g., 'Hosteller', 'Warden', 'Deputy Warden')
                ResultSet rs = ps.executeQuery();
                if (rs.next()) return role; // Return the matched role
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Authentication error: " + e.getMessage());
        }
        return null;
    }

    // ===== Student CRUD =====
    public void addStudent(StudentData student) {
        // Add user to users table if Hosteller
        addUser(student.rollNo, "1234", "Hosteller"); // Default password; prompt in UI if needed

        String sql = "INSERT INTO students (rollNo, name, adminNo, roomNo, building, address, dob, age, contactNumber, email, messPlan, feeStatus) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.rollNo);
            ps.setString(2, student.name);
            ps.setString(3, student.adminNo);
            ps.setString(4, student.roomNo);
            ps.setString(5, student.building);
            ps.setString(6, student.address);
            ps.setString(7, student.dob);
            ps.setString(8, student.age);
            ps.setString(9, student.contactNumber);
            ps.setString(10, student.email);
            ps.setString(11, student.messPlan);
            ps.setString(12, student.feeStatus);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
        }
    }

    public void updateStudent(StudentData student) {
        String sql = "UPDATE students SET name=?, adminNo=?, roomNo=?, building=?, address=?, dob=?, age=?, contactNumber=?, email=?, messPlan=?, feeStatus=? WHERE rollNo=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.name);
            ps.setString(2, student.adminNo);
            ps.setString(3, student.roomNo);
            ps.setString(4, student.building);
            ps.setString(5, student.address);
            ps.setString(6, student.dob);
            ps.setString(7, student.age);
            ps.setString(8, student.contactNumber);
            ps.setString(9, student.email);
            ps.setString(10, student.messPlan);
            ps.setString(11, student.feeStatus);
            ps.setString(12, student.rollNo);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error updating student: " + e.getMessage());
        }
    }

    public void deleteStudent(String rollNo) {
        // Delete from users as well
        String userSql = "DELETE FROM users WHERE username=? AND role='Hosteller'";
        try (PreparedStatement userPs = conn.prepareStatement(userSql)) {
            userPs.setString(1, rollNo);
            userPs.executeUpdate();
        } catch (Exception e) {
            // Ignore if user not found
        }
        String sql = "DELETE FROM students WHERE rollNo=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rollNo);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error deleting student: " + e.getMessage());
        }
    }

    public StudentData getStudent(String rollNo) {
        String sql = "SELECT * FROM students WHERE rollNo = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rollNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                StudentData s = new StudentData(
                    rs.getString("name"),
                    rs.getString("rollNo"),
                    rs.getString("adminNo"),
                    rs.getString("roomNo"),
                    rs.getString("building"),
                    rs.getString("address"),
                    rs.getString("dob"),
                    rs.getString("age")
                );
                s.contactNumber = rs.getString("contactNumber");
                s.email = rs.getString("email");
                s.messPlan = rs.getString("messPlan");
                s.feeStatus = rs.getString("feeStatus");
                return s;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error retrieving student: " + e.getMessage());
        }
        return null;
    }

    public Map<String, StudentData> getStudentDatabase() {
        Map<String, StudentData> students = new HashMap<>();
        String sql = "SELECT * FROM students";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                StudentData s = new StudentData(
                    rs.getString("name"),
                    rs.getString("rollNo"),
                    rs.getString("adminNo"),
                    rs.getString("roomNo"),
                    rs.getString("building"),
                    rs.getString("address"),
                    rs.getString("dob"),
                    rs.getString("age")
                );
                s.contactNumber = rs.getString("contactNumber");
                s.email = rs.getString("email");
                s.messPlan = rs.getString("messPlan");
                s.feeStatus = rs.getString("feeStatus");
                students.put(s.rollNo, s);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error retrieving students: " + e.getMessage());
        }
        return students;
    }

    // ===== Complaints CRUD =====
    public void addComplaint(ComplaintData complaint) {
        String sql = "INSERT INTO complaints (complaintId, studentName, rollNo, category, description, status, date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, complaint.complaintId);
            ps.setString(2, complaint.studentName);
            ps.setString(3, complaint.rollNo);
            ps.setString(4, complaint.category);
            ps.setString(5, complaint.description);
            ps.setString(6, complaint.status);
            ps.setString(7, complaint.date);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error adding complaint: " + e.getMessage());
        }
    }

    public void updateComplaintStatus(String complaintId, String status) {
        String sql = "UPDATE complaints SET status=? WHERE complaintId=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, complaintId);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error updating complaint: " + e.getMessage());
        }
    }

    public ArrayList<ComplaintData> getComplaints() {
        ArrayList<ComplaintData> complaints = new ArrayList<>();
        String sql = "SELECT * FROM complaints";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                ComplaintData c = new ComplaintData(
                    rs.getString("complaintId"),
                    rs.getString("studentName"),
                    rs.getString("rollNo"),
                    rs.getString("category"),
                    rs.getString("description"),
                    rs.getString("date")
                );
                c.status = rs.getString("status");
                complaints.add(c);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error retrieving complaints: " + e.getMessage());
        }
        return complaints;
    }

    // ===== Leave Applications CRUD =====
    public void addLeaveApplication(LeaveApplication leave) {
        String sql = "INSERT INTO leave_applications (leaveId, studentName, rollNo, fromDate, toDate, reason, status, appliedDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, leave.leaveId);
            ps.setString(2, leave.studentName);
            ps.setString(3, leave.rollNo);
            ps.setString(4, leave.fromDate);
            ps.setString(5, leave.toDate);
            ps.setString(6, leave.reason);
            ps.setString(7, leave.status);
            ps.setString(8, leave.appliedDate);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error adding leave application: " + e.getMessage());
        }
    }

    public void updateLeaveStatus(String leaveId, String status) {
        String sql = "UPDATE leave_applications SET status=? WHERE leaveId=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, leaveId);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error updating leave status: " + e.getMessage());
        }
    }

    public ArrayList<LeaveApplication> getLeaveApplications() {
        ArrayList<LeaveApplication> leaves = new ArrayList<>();
        String sql = "SELECT * FROM leave_applications";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                LeaveApplication l = new LeaveApplication(
                    rs.getString("leaveId"),
                    rs.getString("studentName"),
                    rs.getString("rollNo"),
                    rs.getString("fromDate"),
                    rs.getString("toDate"),
                    rs.getString("reason"),
                    rs.getString("appliedDate")
                );
                l.status = rs.getString("status");
                leaves.add(l);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error retrieving leave applications: " + e.getMessage());
        }
        return leaves;
    }

    // ===== Notices =====
    public void addNotice(String notice) {
        String sql = "INSERT INTO notices (notice) VALUES (?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, notice);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error adding notice: " + e.getMessage());
        }
    }

    public ArrayList<String> getNotices() {
        ArrayList<String> notices = new ArrayList<>();
        String sql = "SELECT notice FROM notices ORDER BY id DESC";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                notices.add(rs.getString("notice"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error retrieving notices: " + e.getMessage());
        }
        return notices;
    }

    // ===== Add User (for Warden/Deputy) =====
    public void addUser(String username, String password, String role) {
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error adding user: " + e.getMessage());
        }
    }

    public void initializeDefaultUsers() {
        try {
            // Check and insert Wardens/Deputy if missing (matches SQL)
            String sql = "SELECT COUNT(*) as total FROM users WHERE role='Warden'";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            rs.next();
            if (rs.getInt("total") == 0) {
                String insertWarden1 = "INSERT INTO users (username, password, role) VALUES ('warden1', '5678', 'Warden')";
                st.executeUpdate(insertWarden1);
                // Add more wardens as per SQL
                String insertWarden2 = "INSERT INTO users (username, password, role) VALUES ('warden2', '5678', 'Warden')";
                st.executeUpdate(insertWarden2);
                String insertWarden3 = "INSERT INTO users (username, password, role) VALUES ('warden3', '5678', 'Warden')";
                st.executeUpdate(insertWarden3);
                String insertWarden4 = "INSERT INTO users (username, password, role) VALUES ('warden4', '5678', 'Warden')";
                st.executeUpdate(insertWarden4);
                String insertWarden5 = "INSERT INTO users (username, password, role) VALUES ('warden5', '5678', 'Warden')";
                st.executeUpdate(insertWarden5);
                String insertDeputy = "INSERT INTO users (username, password, role) VALUES ('deputy1', '9999', 'Deputy Warden')";
                st.executeUpdate(insertDeputy);
            }
            // Students handled via SQL inserts; no need here
        } catch (Exception e) {
            // Silent if already exists
        }
    }
}