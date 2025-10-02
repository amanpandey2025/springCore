package com.example.demo;

public class first {
    private int StudentID;
    private String StudentName;
    private String StudentAddress;

    // This is getters and Setters .
    public int getStudentID() {
        return StudentID;
    }

    public void setStudentID(int studentID) {
        StudentID = studentID;
    }

    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public String getStudentAddress() {
        return StudentAddress;
    }

    public void setStudentAddress(String studentAddress) {
        StudentAddress = studentAddress;
    }
      //  This is parametrised constructor
    public first(int studentID, String studentName, String studentAddress) {
        super();
        StudentID = studentID;
        StudentName = studentName;
        StudentAddress = studentAddress;
    }
    // this is default constructor
    public first(){
        super();
        //TODO auto generated constructor
    }
    // to string method generated here..

    @Override
    public String toString() {
        return "first{" +
                "StudentID=" + StudentID +
                ", StudentName='" + StudentName + '\'' +
                ", StudentAddress='" + StudentAddress + '\'' +
                '}';
    }
}
