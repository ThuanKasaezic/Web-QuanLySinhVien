package com.nhom.studentmgmt.dto;

public class ClassAverageDTO {
    private String className;
    private Double avgScore;

    public ClassAverageDTO(String className, Double avgScore) {
        this.className = className;
        this.avgScore = avgScore;
    }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public Double getAvgScore() { return avgScore; }
    public void setAvgScore(Double avgScore) { this.avgScore = avgScore; }
}