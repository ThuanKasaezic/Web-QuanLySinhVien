package com.nhom.studentmgmt.service;

import com.nhom.studentmgmt.dto.ClassAverageDTO;
import com.nhom.studentmgmt.dto.GradeDistributionDTO;
import com.nhom.studentmgmt.dto.SubjectAverageDTO;
import com.nhom.studentmgmt.dto.TopStudentDTO;
import com.nhom.studentmgmt.entity.Score;
import com.nhom.studentmgmt.repository.ScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisticServiceImpl implements StatisticService {

    @Autowired
    private ScoreRepository scoreRepository;

    @Override
    public List<ClassAverageDTO> getClassAverages(String semester) {
        return scoreRepository.getClassAverageScores(semester);
    }

    @Override
    public List<SubjectAverageDTO> getSubjectAverages(String semester) {
        return scoreRepository.getSubjectAverageScores(semester);
    }

    @Override
    public List<GradeDistributionDTO> getGradeDistribution(String semester, Long classId) {
        return scoreRepository.getGradeDistribution(semester, classId);
    }

    @Override
    public List<TopStudentDTO> getTop10Students(String semester, Long classId) {
        return scoreRepository.getTopStudents(semester, classId, PageRequest.of(0, 10));
    }

    @Override
    public List<Score> getWarningScores(String semester) {
        return scoreRepository.getWarningScores(semester);
    }
}
