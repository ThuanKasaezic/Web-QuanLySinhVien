package com.nhom.studentmgmt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nhom.studentmgmt.entity.ClassRoom;
import com.nhom.studentmgmt.repository.ClassRoomRepository;

@Service
public class ClassRoomServiceImpl implements ClassRoomService {

    @Autowired
    private ClassRoomRepository classRoomRepository;

    @Override
    public Page<ClassRoom> findAll(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return classRoomRepository.findAll(pageable);
        } else {
            return classRoomRepository.findByClassCodeContainingIgnoreCaseOrClassNameContainingIgnoreCase(
                    keyword, keyword, pageable);
        }
    }

    @Override
    public List<ClassRoom> findAll() {
        return classRoomRepository.findAll();
    }

    @Override
    public Optional<ClassRoom> findById(Long id) {
        return classRoomRepository.findById(id);
    }

    @Override
    public ClassRoom save(ClassRoom classRoom) {
        return classRoomRepository.save(classRoom);
    }

    @Override
    public void deleteById(Long id) {
        classRoomRepository.deleteById(id);
    }

    @Override
    public long countStudents(Long classId) {
        // Tạm thời trả về 0, sẽ cập nhật logic đếm sĩ số sau
        return 0;
    }
}
