package Hostel;

public class LeaveApplication {
    String leaveId, studentName, rollNo, fromDate, toDate, reason, status, appliedDate;

    public LeaveApplication(String leaveId, String studentName, String rollNo,
                           String fromDate, String toDate, String reason, String appliedDate) {
        this.leaveId = leaveId;
        this.studentName = studentName;
        this.rollNo = rollNo;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reason = reason;
        this.status = "Pending";
        this.appliedDate = appliedDate;
    }
}