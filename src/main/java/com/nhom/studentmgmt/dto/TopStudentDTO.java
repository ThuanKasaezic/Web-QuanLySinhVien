package com.nhom.studentmgmt.dto;

public class TopStudentDTO {
    private String studentCode;
    private String fullName;
    private String className;
    private Double gpa;

    public TopStudentDTO(String studentCode, String fullName, String className, Double gpa) {
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.className = className;
        this.gpa = gpa;
    }

    public String getStudentCode() { return studentCode; }
    public void setStudentCode(String studentCode) { this.studentCode = studentCode; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public Double getGpa() { return gpa; }
    public void setGpa(Double gpa) { this.gpa = gpa; }
}
