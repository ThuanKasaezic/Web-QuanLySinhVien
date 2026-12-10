package com.nhom.studentmgmt.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ScoreCalculator {

    // Điểm tổng kết = giữa kỳ * 0.4 + cuối kỳ * 0.6, làm tròn 1 chữ số thập phân
    public static double calculateTotal(double midterm, double finalScore) {
        double raw = midterm * 0.4 + finalScore * 0.6;
        return BigDecimal.valueOf(raw)
                .setScale(1, RoundingMode.HALF_UP)
                .doubleValue();
    }

    // Xếp loại: Giỏi (>= 8.0), Khá (>= 6.5), Trung bình (>= 5.0), Yếu (< 5.0)
    public static String classify(double total) {
        if (total >= 8.0) {
            return "Giỏi";
        } else if (total >= 6.5) {
            return "Khá";
        } else if (total >= 5.0) {
            return "Trung bình";
        } else {
            return "Yếu";
        }
    }

    // Đạt môn: điểm tổng kết từ 5.0 trở lên
    public static boolean isPassed(double total) {
        return total >= 5.0;
    }
}