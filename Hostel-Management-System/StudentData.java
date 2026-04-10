package Hostel;

public class StudentData {
    String name, rollNo, adminNo, roomNo, building, address, dob, age;
    String contactNumber, email, messPlan, feeStatus;

    public StudentData(String name, String rollNo, String adminNo, String roomNo,
                      String building, String address, String dob, String age) {
        this.name = name;
        this.rollNo = rollNo;
        this.adminNo = adminNo;
        this.roomNo = roomNo;
        this.building = building;
        this.address = address;
        this.dob = dob;
        this.age = age;
        this.contactNumber = "";
        this.email = "";
        this.messPlan = "Standard Plan";
        this.feeStatus = "Pending";
    }
}