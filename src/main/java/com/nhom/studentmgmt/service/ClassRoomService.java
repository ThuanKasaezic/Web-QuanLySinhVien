package com.nhom.studentmgmt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nhom.studentmgmt.entity.ClassRoom;

public interface ClassRoomService {
    // Lấy danh sách có phân trang và tìm kiếm theo từ khóa
    Page<ClassRoom> findAll(String keyword, Pageable pageable);

    // Lấy toàn bộ danh sách lớp (dùng cho dropdown)
    List<ClassRoom> findAll();

    // Tìm lớp theo ID
    Optional<ClassRoom> findById(Long id);

    // Lưu hoặc cập nhật lớp học
    ClassRoom save(ClassRoom classRoom);

    // Xóa lớp theo ID
    void deleteById(Long id);

    // Đếm sĩ số sinh viên trong lớp
    long countStudents(Long classId);
}