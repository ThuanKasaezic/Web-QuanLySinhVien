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

import com.nhom.studentmgmt.entity.ClassRoom;
import com.nhom.studentmgmt.service.ClassRoomService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/classes")
public class ClassController {

    @Autowired
    private ClassRoomService classRoomService;

    // 1. GET /classes: danh sách, có tìm kiếm và phân trang
    @GetMapping
    public String listClasses(Model model,
                              @RequestParam(value = "keyword", required = false) String keyword,
                              @RequestParam(value = "page", defaultValue = "0") int page) {
        int pageSize = 5; // Số dòng mỗi trang
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<ClassRoom> classPage = classRoomService.findAll(keyword, pageable);

        model.addAttribute("classPage", classPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", classPage.getTotalPages());

        return "class/list";
    }

    // 2. GET /classes/new: form thêm mới[cite: 1, 17]
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("classRoom", new ClassRoom());
        return "class/form";
    }

    // 3. POST /classes/save: lưu (dùng chung cho thêm và sửa)[cite: 1, 17]
    @PostMapping("/save")
    public String saveClass(@Valid @ModelAttribute("classRoom") ClassRoom classRoom,
                            BindingResult result,
                            RedirectAttributes redirectAttributes) {
        // Validate niên khóa đúng dạng YYYY-YYYY và năm sau lớn hơn năm trước 1 đơn vị
        if (classRoom.getSchoolYear() != null && classRoom.getSchoolYear().matches("\\d{4}-\\d{4}")) {
            String[] years = classRoom.getSchoolYear().split("-");
            int startYear = Integer.parseInt(years[0]);
            int endYear = Integer.parseInt(years[1]);
            if (endYear != startYear + 1) {
                result.rejectValue("schoolYear", "error.schoolYear", "Năm sau phải lớn hơn năm trước đúng 1 đơn vị (ví dụ: 2024-2025)");
            }
        } else if (classRoom.getSchoolYear() != null && !classRoom.getSchoolYear().isEmpty()) {
            result.rejectValue("schoolYear", "error.schoolYear", "Niên khóa phải đúng định dạng YYYY-YYYY");
        }

        if (result.hasErrors()) {
            return "class/form";
        }

        classRoomService.save(classRoom);
        redirectAttributes.addFlashAttribute("successMessage", "Lưu thông tin lớp học thành công!");
        return "redirect:/classes";
    }

    // 4. GET /classes/edit/{id}: form sửa[cite: 1, 17]
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        ClassRoom classRoom = classRoomService.findById(id).orElse(null);
        if (classRoom == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy lớp học!");
            return "redirect:/classes";
        }
        model.addAttribute("classRoom", classRoom);
        return "class/form";
    }

    // 5. POST /classes/delete/{id}: xóa lớp học[cite: 1, 17]
    @PostMapping("/delete/{id}")
    public String deleteClass(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        long studentCount = classRoomService.countStudents(id);
        if (studentCount > 0) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lớp còn " + studentCount + " sinh viên, không thể xóa!");
            return "redirect:/classes";
        }
        classRoomService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Xóa lớp học thành công!");
        return "redirect:/classes";
    }

    // 6. GET /classes/{id}: chi tiết lớp[cite: 1, 17]
    @GetMapping("/{id}")
    public String detailClass(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        ClassRoom classRoom = classRoomService.findById(id).orElse(null);
        if (classRoom == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy lớp học!");
            return "redirect:/classes";
        }
        model.addAttribute("classRoom", classRoom);
        return "class/detail";
    }
}