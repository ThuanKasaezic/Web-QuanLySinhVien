package com.nhom.studentmgmt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nhom.studentmgmt.entity.Subject;
import com.nhom.studentmgmt.service.SubjectService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    // 1. Hiển thị danh sách môn học có tìm kiếm và phân trang
    @GetMapping
    public String listSubjects(
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "page", defaultValue = "0") int page,
            Model model) {
        int pageSize = 5; // Số dòng trên mỗi trang
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<Subject> subjectPage = subjectService.findAll(keyword, pageable);

        model.addAttribute("subjects", subjectPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", subjectPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        return "subject/list";
    }

    // 2. Form thêm mới môn học
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("subject", new Subject());
        return "subject/form";
    }

    // 3. Xử lý lưu (Thêm hoặc Sửa) kèm validate trùng mã môn
    @PostMapping("/save")
    public String saveSubject(@Valid @ModelAttribute("subject") Subject subject,
                              BindingResult result,
                              RedirectAttributes redirectAttributes) {
        // Kiểm tra trùng mã môn học (cả khi thêm mới lẫn cập nhật)
        if (subject.getId() == null) {
            if (subjectService.existsBySubjectCode(subject.getSubjectCode())) {
                result.rejectValue("subjectCode", "error.subject", "Mã môn học đã tồn tại trong hệ thống");
            }
        } else {
            if (subjectService.existsBySubjectCodeAndIdNot(subject.getSubjectCode(), subject.getId())) {
                result.rejectValue("subjectCode", "error.subject", "Mã môn học đã tồn tại trong hệ thống");
            }
        }

        if (result.hasErrors()) {
            return "subject/form"; // Trả về form và hiển thị lỗi validate màu đỏ
        }

        subjectService.save(subject);
        redirectAttributes.addFlashAttribute("successMessage", "Lưu thông tin môn học thành công!");
        return "redirect:/subjects";
    }

    // 4. Form sửa môn học
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        Subject subject = subjectService.findById(id);
        if (subject == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy môn học!");
            return "redirect:/subjects";
        }
        model.addAttribute("subject", subject);
        return "subject/form";
    }

    // 5. Xóa môn học
    @PostMapping("/delete/{id}")
    public String deleteSubject(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            subjectService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa môn học thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể xóa môn học này vì đã phát sinh điểm số!");
        }
        return "redirect:/subjects";
    }
}