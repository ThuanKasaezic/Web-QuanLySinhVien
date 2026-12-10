package com.nhom.studentmgmt.controller;

import com.nhom.studentmgmt.dto.ClassAverageDTO;
import com.nhom.studentmgmt.dto.GradeDistributionDTO;
import com.nhom.studentmgmt.dto.SubjectAverageDTO;
import com.nhom.studentmgmt.dto.TopStudentDTO;
import com.nhom.studentmgmt.service.ClassRoomService;
import com.nhom.studentmgmt.service.StatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.List;

@Controller
public class StatisticController {

    @Autowired
    private StatisticService statisticService;

    @Autowired
    private ClassRoomService classRoomService;

    // Trang giao diện thống kê tổng hợp
    @GetMapping("/statistics")
    public String showStatisticsPage(@RequestParam(required = false) String semester,
                                     Model model) {
        model.addAttribute("classRooms", classRoomService.findAll());
        model.addAttribute("semesters", Arrays.asList("HK1-2024", "HK2-2024", "HK1-2025", "HK2-2025"));
        model.addAttribute("selectedSemester", semester);
        model.addAttribute("warningScores", statisticService.getWarningScores(semester));
        return "statistic/index";
    }

    // API 1: Điểm trung bình theo từng lớp
    @GetMapping("/api/statistics/class-average")
    @ResponseBody
    public List<ClassAverageDTO> getClassAverage(@RequestParam(required = false) String semester) {
        return statisticService.getClassAverages(semester);
    }

    // API 2: Điểm trung bình và tỷ lệ đạt (%) theo từng môn
    @GetMapping("/api/statistics/subject-average")
    @ResponseBody
    public List<SubjectAverageDTO> getSubjectAverage(@RequestParam(required = false) String semester) {
        return statisticService.getSubjectAverages(semester);
    }

    // API 3: Phân bố xếp loại
    @GetMapping("/api/statistics/grade-distribution")
    @ResponseBody
    public List<GradeDistributionDTO> getGradeDistribution(@RequestParam(required = false) String semester,
                                                           @RequestParam(required = false) Long classId) {
        return statisticService.getGradeDistribution(semester, classId);
    }

    // API 4: Top 10 sinh viên có GPA cao nhất
    @GetMapping("/api/statistics/top-students")
    @ResponseBody
    public List<TopStudentDTO> getTopStudents(@RequestParam(required = false) String semester,
                                              @RequestParam(required = false) Long classId) {
        return statisticService.getTop10Students(semester, classId);
    }
}
