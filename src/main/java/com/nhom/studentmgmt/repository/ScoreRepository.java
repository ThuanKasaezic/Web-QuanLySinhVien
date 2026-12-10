package com.nhom.studentmgmt.repository;

import com.nhom.studentmgmt.dto.ClassAverageDTO;
import com.nhom.studentmgmt.dto.GradeDistributionDTO;
import com.nhom.studentmgmt.dto.SubjectAverageDTO;
import com.nhom.studentmgmt.dto.TopStudentDTO;

import com.nhom.studentmgmt.entity.Score;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScoreRepository extends JpaRepository<Score, Long> {

    // Kiểm tra trùng bộ (sinh viên, môn, học kỳ) khi thêm mới
    boolean existsByStudentIdAndSubjectIdAndSemester(Long studentId, Long subjectId, String semester);

    // Bàn giao cho Thành (kiểm tra trước khi xóa môn học)
    boolean existsBySubjectId(Long subjectId);

    // Lấy toàn bộ điểm của một sinh viên (dùng cho bảng điểm cá nhân & tính GPA)
    List<Score> findByStudentId(Long studentId);

    // Lọc nhiều điều kiện (lớp, môn, học kỳ, từ khóa tên/mã SV), mỗi tham số có thể null, có Pageable
    @Query("SELECT s FROM Score s " +
           "WHERE (:classId IS NULL OR s.student.classRoom.id = :classId) " +
           "AND (:subjectId IS NULL OR s.subject.id = :subjectId) " +
           "AND (:semester IS NULL OR :semester = '' OR s.semester = :semester) " +
           "AND (:keyword IS NULL OR :keyword = '' OR " +
           "     LOWER(s.student.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "     LOWER(s.student.studentCode) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Score> searchScores(@Param("classId") Long classId,
                             @Param("subjectId") Long subjectId,
                             @Param("semester") String semester,
                             @Param("keyword") String keyword,
                             Pageable pageable);

                             // 1. Điểm trung bình theo từng lớp (lọc theo học kỳ)
    @Query("SELECT new com.nhom.studentmgmt.dto.ClassAverageDTO(" +
           "s.student.classRoom.className, ROUND(AVG(s.total), 2)) " +
           "FROM Score s " +
           "WHERE (:semester IS NULL OR :semester = '' OR s.semester = :semester) " +
           "GROUP BY s.student.classRoom.id, s.student.classRoom.className")
    List<ClassAverageDTO> getClassAverageScores(@Param("semester") String semester);

    // 2. Điểm trung bình và tỷ lệ đạt (%) theo từng môn (lọc theo học kỳ)
    @Query("SELECT new com.nhom.studentmgmt.dto.SubjectAverageDTO(" +
           "s.subject.subjectName, " +
           "ROUND(AVG(s.total), 2), " +
           "ROUND(SUM(CASE WHEN s.total >= 5.0 THEN 1.0 ELSE 0.0 END) * 100.0 / COUNT(s), 2)) " +
           "FROM Score s " +
           "WHERE (:semester IS NULL OR :semester = '' OR s.semester = :semester) " +
           "GROUP BY s.subject.id, s.subject.subjectName")
    List<SubjectAverageDTO> getSubjectAverageScores(@Param("semester") String semester);

    // 3. Phân bố xếp loại theo số lượt điểm (lọc theo học kỳ và lớp)
    @Query("SELECT new com.nhom.studentmgmt.dto.GradeDistributionDTO(" +
           "CASE " +
           "  WHEN s.total >= 8.0 THEN 'Giỏi' " +
           "  WHEN s.total >= 6.5 THEN 'Khá' " +
           "  WHEN s.total >= 5.0 THEN 'Trung bình' " +
           "  ELSE 'Yếu' " +
           "END, COUNT(s)) " +
           "FROM Score s " +
           "WHERE (:semester IS NULL OR :semester = '' OR s.semester = :semester) " +
           "AND (:classId IS NULL OR s.student.classRoom.id = :classId) " +
           "GROUP BY CASE " +
           "  WHEN s.total >= 8.0 THEN 'Giỏi' " +
           "  WHEN s.total >= 6.5 THEN 'Khá' " +
           "  WHEN s.total >= 5.0 THEN 'Trung bình' " +
           "  ELSE 'Yếu' " +
           "END")
    List<GradeDistributionDTO> getGradeDistribution(@Param("semester") String semester,
                                                    @Param("classId") Long classId);

    // 4. Top sinh viên có GPA cao nhất (lọc theo học kỳ và lớp, dùng Pageable lấy Top 10)
    @Query("SELECT new com.nhom.studentmgmt.dto.TopStudentDTO(" +
           "s.student.studentCode, s.student.fullName, s.student.classRoom.className, " +
           "ROUND(SUM(s.total * s.subject.credits) * 1.0 / SUM(s.subject.credits), 2)) " +
           "FROM Score s " +
           "WHERE (:semester IS NULL OR :semester = '' OR s.semester = :semester) " +
           "AND (:classId IS NULL OR s.student.classRoom.id = :classId) " +
           "GROUP BY s.student.id, s.student.studentCode, s.student.fullName, s.student.classRoom.className " +
           "ORDER BY SUM(s.total * s.subject.credits) * 1.0 / SUM(s.subject.credits) DESC")
    List<TopStudentDTO> getTopStudents(@Param("semester") String semester,
                                       @Param("classId") Long classId,
                                       Pageable pageable);

    // 5. Danh sách bài điểm Yếu (cảnh báo học vụ, lọc theo học kỳ)
    @Query("SELECT s FROM Score s " +
           "WHERE s.total < 5.0 " +
           "AND (:semester IS NULL OR :semester = '' OR s.semester = :semester) " +
           "ORDER BY s.total ASC")
    List<Score> getWarningScores(@Param("semester") String semester);
}