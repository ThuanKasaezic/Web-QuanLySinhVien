package com.nhom.studentmgmt.controller;

import com.nhom.studentmgmt.dto.ScoreFormDTO;
import com.nhom.studentmgmt.entity.Score;
import com.nhom.studentmgmt.entity.Student;
import com.nhom.studentmgmt.repository.StudentRepository;
import com.nhom.studentmgmt.service.ClassRoomService;
import com.nhom.studentmgmt.service.ScoreService;
import com.nhom.studentmgmt.service.SubjectService;
import com.nhom.studentmgmt.util.ScoreCalculator;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/scores")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    @Autowired
    private ClassRoomService classRoomService;

    @Autowired
    private SubjectService subjectService;

    @Autowired
    private StudentRepository studentRepository;

    // 1. Danh sách điểm kèm bộ lọc & phân trang
    @GetMapping
    public String listScores(@RequestParam(required = false) Long classId,
                             @RequestParam(required = false) Long subjectId,
                             @RequestParam(required = false) String semester,
                             @RequestParam(required = false) String keyword,
                             @RequestParam(defaultValue = "0") int page,
                             Model model) {

        Pageable pageable = PageRequest.of(page, 10, Sort.by("id").descending());
        Page<Score> scorePage = scoreService.findAll(classId, subjectId, semester, keyword, pageable);

        model.addAttribute("scores", scorePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", scorePage.getTotalPages());
        model.addAttribute("totalItems", scorePage.getTotalElements());

        // Dữ liệu cho bộ lọc
        model.addAttribute("classRooms", classRoomService.findAll());
        model.addAttribute("subjects", subjectService.findAll());
        model.addAttribute("semesters", Arrays.asList("HK1-2024", "HK2-2024", "HK1-2025", "HK2-2025"));

        // Giữ lại giá trị đang lọc
        model.addAttribute("selectedClassId", classId);
        model.addAttribute("selectedSubjectId", subjectId);
        model.addAttribute("selectedSemester", semester);
        model.addAttribute("keyword", keyword);

        return "score/list";
    }

    // 2. Form thêm điểm mới
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("scoreForm", new ScoreFormDTO());
        loadFormDropdowns(model);
        return "score/form";
    }

    // 3. Lưu điểm (dùng chung cho Thêm mới & Sửa)
    @PostMapping("/save")
    public String saveScore(@Valid @ModelAttribute("scoreForm") ScoreFormDTO scoreForm,
                            BindingResult result,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            loadFormDropdowns(model);
            return "score/form";
        }

        try {
            scoreService.save(scoreForm);
            redirectAttributes.addFlashAttribute("successMessage",
                    scoreForm.getId() == null ? "Thêm điểm thành công!" : "Cập nhật điểm thành công!");
            return "redirect:/scores";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            loadFormDropdowns(model);
            return "score/form";
        }
    }

    // 4. Form sửa điểm
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        ScoreFormDTO formDTO = scoreService.getFormDTOById(id);
        if (formDTO == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy bản ghi điểm!");
            return "redirect:/scores";
        }
        model.addAttribute("scoreForm", formDTO);
        loadFormDropdowns(model);
        return "score/form";
    }

    // 5. Xóa điểm
    @PostMapping("/delete/{id}")
    public String deleteScore(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        scoreService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Xóa điểm thành công!");
        return "redirect:/scores";
    }

    // 6. Bảng điểm cá nhân của sinh viên
    @GetMapping("/student/{studentId}")
    public String viewStudentTranscript(@PathVariable Long studentId, Model model, RedirectAttributes redirectAttributes) {
        Student student = studentRepository.findById(studentId).orElse(null);
        if (student == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy sinh viên!");
            return "redirect:/scores";
        }

        List<Score> scores = scoreService.findByStudent(studentId);
        double gpa = scoreService.calculateGpa(studentId);
        int passedCredits = scoreService.calculatePassedCredits(studentId);
        String academicRank = scores.isEmpty() ? "Chưa có điểm" : ScoreCalculator.classify(gpa);

        model.addAttribute("student", student);
        model.addAttribute("scores", scores);
        model.addAttribute("gpa", gpa);
        model.addAttribute("passedCredits", passedCredits);
        model.addAttribute("academicRank", academicRank);

        return "score/student-transcript";
    }

    private void loadFormDropdowns(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("subjects", subjectService.findAll());
    }
}
