-- Dữ liệu mẫu Lớp học
INSERT INTO class_rooms (class_code, class_name, school_year) VALUES ('CNTT1', 'Công nghệ thông tin 1', '2024-2025');
INSERT INTO class_rooms (class_code, class_name, school_year) VALUES ('CNTT2', 'Công nghệ thông tin 2', '2024-2025');
INSERT INTO class_rooms (class_code, class_name, school_year) VALUES ('KTPM1', 'Kỹ thuật phần mềm 1', '2024-2025');
INSERT INTO class_rooms (class_code, class_name, school_year) VALUES ('HTTT1', 'Hệ thống thông tin 1', '2024-2025');
INSERT INTO class_rooms (class_code, class_name, school_year) VALUES ('ANTT1', 'An toàn thông tin 1', '2024-2025');

-- Dữ liệu mẫu Môn học
INSERT INTO subjects (subject_code, subject_name, credits) VALUES ('JAVA101', 'Lập trình Java nâng cao', 3);
INSERT INTO subjects (subject_code, subject_name, credits) VALUES ('DB202', 'Cơ sở dữ liệu', 3);
INSERT INTO subjects (subject_code, subject_name, credits) VALUES ('NET301', 'Mạng máy tính', 3);
INSERT INTO subjects (subject_code, subject_name, credits) VALUES ('WEB102', 'Lập trình Web', 3);
INSERT INTO subjects (subject_code, subject_name, credits) VALUES ('SE401', 'Công nghệ phần mềm', 3);
INSERT INTO subjects (subject_code, subject_name, credits) VALUES ('AI501', 'Trí tuệ nhân tạo', 3);
INSERT INTO subjects (subject_code, subject_name, credits) VALUES ('OS101', 'Hệ điều hành', 2);
INSERT INTO subjects (subject_code, subject_name, credits) VALUES ('DS201', 'Cấu trúc dữ liệu và giải thuật', 3);


-- Dữ liệu mẫu Sinh viên (12 sinh viên thuộc 5 lớp có sẵn id 1..5)
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV001', 'Nguyễn Văn An', '2005-03-15', 'Nam', 'an.nv@student.edu.vn', 1);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV002', 'Trần Thị Bình', '2005-07-22', 'Nữ', 'binh.tt@student.edu.vn', 1);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV003', 'Lê Hoàng Cường', '2005-01-10', 'Nam', 'cuong.lh@student.edu.vn', 1);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV004', 'Phạm Minh Dung', '2005-11-05', 'Nữ', 'dung.pm@student.edu.vn', 2);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV005', 'Hoàng Đức Em', '2005-06-18', 'Nam', 'em.hd@student.edu.vn', 2);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV006', 'Vũ Thị Phương', '2005-09-30', 'Nữ', 'phuong.vt@student.edu.vn', 2);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV007', 'Đặng Quốc Gia', '2005-04-12', 'Nam', 'gia.dq@student.edu.vn', 3);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV008', 'Bùi Thanh Hà', '2005-08-25', 'Nữ', 'ha.bt@student.edu.vn', 3);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV009', 'Đỗ Tuấn Hùng', '2005-02-14', 'Nam', 'hung.dt@student.edu.vn', 4);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV010', 'Ngô Mai Lan', '2005-12-01', 'Nữ', 'lan.nm@student.edu.vn', 4);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV011', 'Dương Văn Minh', '2005-05-19', 'Nam', 'minh.dv@student.edu.vn', 5);
INSERT INTO students (student_code, full_name, date_of_birth, gender, email, class_room_id) VALUES ('SV012', 'Lý Ngọc Oanh', '2005-10-08', 'Nữ', 'oanh.ln@student.edu.vn', 5);

-- Dữ liệu mẫu Điểm số (48 dòng: đa dạng Giỏi, Khá, TB, Yếu qua 2 học kỳ HK1-2024 và HK2-2024)
-- Học kỳ HK1-2024 (24 dòng - khớp môn id 1..4 của Thành: JAVA101, DB202, NET301, WEB102)
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (1, 1, 'HK1-2024', 9.0, 9.5, 9.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (1, 2, 'HK1-2024', 8.5, 8.5, 8.5);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (2, 1, 'HK1-2024', 7.0, 7.5, 7.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (2, 2, 'HK1-2024', 6.5, 6.5, 6.5);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (3, 1, 'HK1-2024', 4.0, 4.5, 4.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (3, 2, 'HK1-2024', 5.0, 5.5, 5.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (4, 1, 'HK1-2024', 8.0, 8.5, 8.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (4, 3, 'HK1-2024', 7.5, 8.0, 7.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (5, 1, 'HK1-2024', 5.5, 5.0, 5.2);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (5, 3, 'HK1-2024', 3.5, 4.0, 3.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (6, 1, 'HK1-2024', 6.0, 7.0, 6.6);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (6, 3, 'HK1-2024', 8.0, 9.0, 8.6);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (7, 2, 'HK1-2024', 9.5, 9.0, 9.2);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (7, 4, 'HK1-2024', 8.5, 9.0, 8.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (8, 2, 'HK1-2024', 4.5, 4.0, 4.2);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (8, 4, 'HK1-2024', 5.5, 6.0, 5.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (9, 3, 'HK1-2024', 7.0, 6.5, 6.7);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (9, 4, 'HK1-2024', 6.0, 6.0, 6.0);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (10, 3, 'HK1-2024', 8.0, 8.0, 8.0);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (10, 4, 'HK1-2024', 7.5, 7.0, 7.2);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (11, 1, 'HK1-2024', 3.0, 4.5, 3.9);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (11, 2, 'HK1-2024', 5.0, 5.0, 5.0);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (12, 1, 'HK1-2024', 8.5, 9.5, 9.1);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (12, 2, 'HK1-2024', 7.5, 8.5, 8.1);

-- Học kỳ HK2-2024 (24 dòng - khớp môn id 5..8 của Thành: SE401, AI501, OS101, DS201)
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (1, 5, 'HK2-2024', 8.5, 9.0, 8.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (1, 6, 'HK2-2024', 8.0, 8.5, 8.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (2, 5, 'HK2-2024', 6.5, 7.0, 6.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (2, 6, 'HK2-2024', 5.5, 6.5, 6.1);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (3, 5, 'HK2-2024', 4.5, 5.0, 4.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (3, 6, 'HK2-2024', 6.0, 6.5, 6.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (4, 5, 'HK2-2024', 7.5, 8.5, 8.1);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (4, 7, 'HK2-2024', 7.0, 7.5, 7.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (5, 5, 'HK2-2024', 5.0, 6.0, 5.6);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (5, 7, 'HK2-2024', 4.0, 4.0, 4.0);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (6, 5, 'HK2-2024', 8.0, 7.5, 7.7);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (6, 7, 'HK2-2024', 8.5, 8.5, 8.5);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (7, 6, 'HK2-2024', 9.0, 9.5, 9.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (7, 8, 'HK2-2024', 8.5, 9.0, 8.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (8, 6, 'HK2-2024', 6.0, 5.5, 5.7);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (8, 8, 'HK2-2024', 3.5, 4.5, 4.1);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (9, 7, 'HK2-2024', 7.0, 7.5, 7.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (9, 8, 'HK2-2024', 6.5, 7.0, 6.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (10, 7, 'HK2-2024', 8.0, 8.5, 8.3);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (10, 8, 'HK2-2024', 7.5, 8.0, 7.8);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (11, 5, 'HK2-2024', 5.5, 5.0, 5.2);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (11, 8, 'HK2-2024', 4.5, 4.5, 4.5);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (12, 5, 'HK2-2024', 9.0, 8.5, 8.7);
INSERT INTO scores (student_id, subject_id, semester, midterm, final_score, total) VALUES (12, 8, 'HK2-2024', 8.0, 9.0, 8.6);