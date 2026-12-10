package com.nhom.studentmgmt.dto;

public class SubjectAverageDTO {
    private String subjectName;
    private Double avgScore;
    private Double passRate;

    public SubjectAverageDTO(String subjectName, Double avgScore, Double passRate) {
        this.subjectName = subjectName;
        this.avgScore = avgScore;
        this.passRate = passRate;
    }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public Double getAvgScore() { return avgScore; }
    public void setAvgScore(Double avgScore) { this.avgScore = avgScore; }

    public Double getPassRate() { return passRate; }
    public void setPassRate(Double passRate) { this.passRate = passRate; }
}
