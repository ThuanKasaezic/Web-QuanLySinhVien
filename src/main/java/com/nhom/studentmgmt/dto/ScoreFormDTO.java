package com.nhom.studentmgmt.dto;

import jakarta.validation.constraints.*;

public class ScoreFormDTO {

    private Long id;

    @NotNull(message = "Vui lòng chọn sinh viên")
    private Long studentId;

    @NotNull(message = "Vui lòng chọn môn học")
    private Long subjectId;

    @NotBlank(message = "Học kỳ không được để trống")
    @Pattern(regexp = "^HK[1-3]-\\d{4}$", message = "Học kỳ phải đúng định dạng (ví dụ: HK1-2024)")
    private String semester;

    @NotNull(message = "Điểm giữa kỳ không được để trống")
    @DecimalMin(value = "0.0", message = "Điểm giữa kỳ phải từ 0 đến 10")
    @DecimalMax(value = "10.0", message = "Điểm giữa kỳ phải từ 0 đến 10")
    private Double midterm;

    @NotNull(message = "Điểm cuối kỳ không được để trống")
    @DecimalMin(value = "0.0", message = "Điểm cuối kỳ phải từ 0 đến 10")
    @DecimalMax(value = "10.0", message = "Điểm cuối kỳ phải từ 0 đến 10")
    private Double finalScore;

    // Getter và Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }

    public Double getMidterm() { return midterm; }
    public void setMidterm(Double midterm) { this.midterm = midterm; }

    public Double getFinalScore() { return finalScore; }
    public void setFinalScore(Double finalScore) { this.finalScore = finalScore; }
}
