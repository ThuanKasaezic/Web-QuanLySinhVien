package com.nhom.studentmgmt.service;

import com.nhom.studentmgmt.dto.ScoreFormDTO;
import com.nhom.studentmgmt.entity.Score;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ScoreService {

    Page<Score> findAll(Long classId, Long subjectId, String semester, String keyword, Pageable pageable);

    Score findById(Long id);

    ScoreFormDTO getFormDTOById(Long id);

    Score save(ScoreFormDTO formDTO);

    void delete(Long id);

    List<Score> findByStudent(Long studentId);

    double calculateGpa(Long studentId);

    int calculatePassedCredits(Long studentId);
}
