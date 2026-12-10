package com.nhom.studentmgmt.service;

import com.nhom.studentmgmt.dto.ClassAverageDTO;
import com.nhom.studentmgmt.dto.GradeDistributionDTO;
import com.nhom.studentmgmt.dto.SubjectAverageDTO;
import com.nhom.studentmgmt.dto.TopStudentDTO;
import com.nhom.studentmgmt.entity.Score;

import java.util.List;

public interface StatisticService {
    List<ClassAverageDTO> getClassAverages(String semester);
    List<SubjectAverageDTO> getSubjectAverages(String semester);
    List<GradeDistributionDTO> getGradeDistribution(String semester, Long classId);
    List<TopStudentDTO> getTop10Students(String semester, Long classId);
    List<Score> getWarningScores(String semester);
}