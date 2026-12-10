package com.nhom.studentmgmt.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "scores",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"student_id", "subject_id", "semester"})
    }
)
public class Score {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Column(nullable = false, length = 20)
    private String semester; // Ví dụ: HK1-2024

    @Column(nullable = false)
    private Double midterm; // Điểm giữa kỳ

    @Column(nullable = false)
    private Double finalScore; // Điểm cuối kỳ

    @Column(nullable = false)
    private Double total; // Điểm tổng kết

    // Getter và Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }

    public Double getMidterm() { return midterm; }
    public void setMidterm(Double midterm) { this.midterm = midterm; }

    public Double getFinalScore() { return finalScore; }
    public void setFinalScore(Double finalScore) { this.finalScore = finalScore; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
}
