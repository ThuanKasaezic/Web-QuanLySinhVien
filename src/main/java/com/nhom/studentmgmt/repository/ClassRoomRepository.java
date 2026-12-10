package com.nhom.studentmgmt.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nhom.studentmgmt.entity.ClassRoom;

@Repository
public interface ClassRoomRepository extends JpaRepository<ClassRoom, Long> {

    // Kiểm tra trùng mã lớp khi thêm mới[cite: 1, 17]
    boolean existsByClassCode(String classCode);

    // Kiểm tra trùng mã lớp khi sửa (trừ id hiện tại ra)[cite: 1, 17]
    boolean existsByClassCodeAndIdNot(String classCode, Long id);

    // Tìm theo mã hoặc tên (không phân biệt hoa thường) có phân trang[cite: 1, 17]
    Page<ClassRoom> findByClassCodeContainingIgnoreCaseOrClassNameContainingIgnoreCase(
            String classCode, String className, Pageable pageable);
}