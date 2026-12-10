package com.nhom.studentmgmt.service;

import com.nhom.studentmgmt.dto.ScoreFormDTO;
import com.nhom.studentmgmt.entity.Score;
import com.nhom.studentmgmt.entity.Student;
import com.nhom.studentmgmt.entity.Subject;
import com.nhom.studentmgmt.repository.ScoreRepository;
import com.nhom.studentmgmt.repository.StudentRepository;
import com.nhom.studentmgmt.repository.SubjectRepository;
import com.nhom.studentmgmt.util.ScoreCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class ScoreServiceImpl implements ScoreService {

    @Autowired
    private ScoreRepository scoreRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public Page<Score> findAll(Long classId, Long subjectId, String semester, String keyword, Pageable pageable) {
        return scoreRepository.searchScores(classId, subjectId, semester, keyword, pageable);
    }

    @Override
    public Score findById(Long id) {
        return scoreRepository.findById(id).orElse(null);
    }

    @Override
    public ScoreFormDTO getFormDTOById(Long id) {
        Score score = findById(id);
        if (score == null) {
            return null;
        }
        ScoreFormDTO dto = new ScoreFormDTO();
        dto.setId(score.getId());
        dto.setStudentId(score.getStudent().getId());
        dto.setSubjectId(score.getSubject().getId());
        dto.setSemester(score.getSemester());
        dto.setMidterm(score.getMidterm());
        dto.setFinalScore(score.getFinalScore());
        return dto;
    }

    @Override
    public Score save(ScoreFormDTO dto) {
        Score score;
        String cleanSemester = dto.getSemester().trim().toUpperCase();

        if (dto.getId() == null) {
            // Thêm mới: kiểm tra trùng bộ (sinh viên, môn, học kỳ)
            if (scoreRepository.existsByStudentIdAndSubjectIdAndSemester(
                    dto.getStudentId(), dto.getSubjectId(), cleanSemester)) {
                throw new IllegalArgumentException("Sinh viên đã có điểm môn này trong học kỳ này");
            }
            score = new Score();
            Student student = studentRepository.findById(dto.getStudentId())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sinh viên"));
            Subject subject = subjectRepository.findById(dto.getSubjectId())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy môn học"));
            score.setStudent(student);
            score.setSubject(subject);
            score.setSemester(cleanSemester);
        } else {
            // Chỉnh sửa: chỉ cập nhật điểm (khóa sinh viên, môn, học kỳ)
            score = scoreRepository.findById(dto.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy bản ghi điểm"));
        }

        score.setMidterm(dto.getMidterm());
        score.setFinalScore(dto.getFinalScore());

        // Tự động tính điểm tổng kết bằng ScoreCalculator trước khi lưu
        double total = ScoreCalculator.calculateTotal(dto.getMidterm(), dto.getFinalScore());
        score.setTotal(total);

        return scoreRepository.save(score);
    }

    @Override
    public void delete(Long id) {
        scoreRepository.deleteById(id);
    }

    @Override
    public List<Score> findByStudent(Long studentId) {
        return scoreRepository.findByStudentId(studentId);
    }

    @Override
    public double calculateGpa(Long studentId) {
        List<Score> scores = findByStudent(studentId);
        if (scores.isEmpty()) {
            return 0.0;
        }
        double weightedSum = 0.0;
        int totalCredits = 0;

        for (Score s : scores) {
            int credits = s.getSubject().getCredits();
            weightedSum += s.getTotal() * credits;
            totalCredits += credits;
        }

        if (totalCredits == 0) {
            return 0.0;
        }
        return BigDecimal.valueOf(weightedSum / totalCredits)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    @Override
    public int calculatePassedCredits(Long studentId) {
        List<Score> scores = findByStudent(studentId);
        int passedCredits = 0;
        for (Score s : scores) {
            if (ScoreCalculator.isPassed(s.getTotal())) {
                passedCredits += s.getSubject().getCredits();
            }
        }
        return passedCredits;
    }
}