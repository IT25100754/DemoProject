package com.example.demoproject.Model;


import java.awt.*;

public class Student extends User {
    private String status;
    private int studentid;
    private String studentName;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void registerCourse() {
        System.out.println("Course registered");
    }

}