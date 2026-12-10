package com.nhom.studentmgmt.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nhom.studentmgmt.entity.Subject;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    
    // Kiểm tra trùng mã môn khi thêm mới
    boolean existsBySubjectCode(String subjectCode);
    
    // Kiểm tra trùng mã môn khi cập nhật (loại trừ ID hiện tại)[cite: 19]
    boolean existsBySubjectCodeAndIdNot(String subjectCode, Long id);

    // Tìm kiếm môn học theo mã hoặc tên (không phân biệt hoa thường) kèm phân trang[cite: 19]
    @Query("SELECT s FROM Subject s WHERE :keyword IS NULL OR :keyword = '' OR LOWER(s.subjectCode) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(s.subjectName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Subject> searchSubjects(@Param("keyword") String keyword, Pageable pageable);
}