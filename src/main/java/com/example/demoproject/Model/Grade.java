package com.example.demoproject.Model;

public class Grade {
    private String studentId;
    private String courseId;
    private int marks;

    public Grade(String studentId,String courseId,int marks){
        this.studentId=studentId;
        this.courseId=courseId;
        this.marks=marks;

    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public int getMarks() {
        return marks;
    }


    @Override
    public String toString() {
        return "Grade{" +
                "studentId='" + studentId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", marks=" + marks +
                '}';
    }

    public String getGrade() {
        if (marks >= 75) return "A";
        else if (marks >= 50) return "B";
        return "C";
    }
}
