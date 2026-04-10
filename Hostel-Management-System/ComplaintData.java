package Hostel;

public class ComplaintData {
    String complaintId, studentName, rollNo, category, description, status, date;

    public ComplaintData(String complaintId, String studentName, String rollNo,
                        String category, String description, String date) {
        this.complaintId = complaintId;
        this.studentName = studentName;
        this.rollNo = rollNo;
        this.category = category;
        this.description = description;
        this.status = "Pending";
        this.date = date;
    }
}