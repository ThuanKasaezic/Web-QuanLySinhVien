package com.nhom.studentmgmt.dto;

public class GradeDistributionDTO {
    private String grade;
    private Long count;

    public GradeDistributionDTO(String grade, Long count) {
        this.grade = grade;
        this.count = count;
    }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public Long getCount() { return count; }
    public void setCount(Long count) { this.count = count; }
}
