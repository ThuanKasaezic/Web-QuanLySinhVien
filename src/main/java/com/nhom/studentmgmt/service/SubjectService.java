package com.nhom.studentmgmt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nhom.studentmgmt.entity.Subject;
import com.nhom.studentmgmt.repository.SubjectRepository;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    // Lấy danh sách môn học có tìm kiếm và phân trang[cite: 19]
    public Page<Subject> findAll(String keyword, Pageable pageable) {
        return subjectRepository.searchSubjects(keyword, pageable);
    }

    // Lấy tất cả danh sách môn học (Dùng cho dropdown chọn môn ở form điểm sau này)[cite: 19]
    public List<Subject> findAll() {
        return subjectRepository.findAll();
    }

    // Tìm môn học theo ID (dùng khi sửa)[cite: 19]
    public Subject findById(Long id) {
        Optional<Subject> optional = subjectRepository.findById(id);
        return optional.orElse(null);
    }

    // Lưu hoặc cập nhật môn học[cite: 19]
    public Subject save(Subject subject) {
        return subjectRepository.save(subject);
    }

    // Xóa môn học theo ID[cite: 19]
    public void deleteById(Long id) {
        subjectRepository.deleteById(id);
    }

    // Kiểm tra trùng mã môn khi thêm mới[cite: 19]
    public boolean existsBySubjectCode(String subjectCode) {
        return subjectRepository.existsBySubjectCode(subjectCode);
    }

    // Kiểm tra trùng mã môn khi cập nhật (loại trừ ID hiện tại)[cite: 19]
    public boolean existsBySubjectCodeAndIdNot(String subjectCode, Long id) {
        return subjectRepository.existsBySubjectCodeAndIdNot(subjectCode, id);
    }
}