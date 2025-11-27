-- database_script.sql
CREATE DATABASE StudentDB;
GO
USE StudentDB;
GO

-- B?ng User (dang nh?p)
CREATE TABLE Users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(100) NOT NULL,
    fullName NVARCHAR(100)
);

-- B?ng L?p
CREATE TABLE ClassRoom (
    classId VARCHAR(10) PRIMARY KEY,
    className NVARCHAR(100) NOT NULL
);

-- B?ng Sinh viên
CREATE TABLE Student (
    studentId VARCHAR(10) PRIMARY KEY,
    fullName NVARCHAR(100) NOT NULL,
    gender BIT NOT NULL, -- 1: Nam, 0: N?
    classId VARCHAR(10) FOREIGN KEY REFERENCES ClassRoom(classId)
);

-- B?ng Ði?m
CREATE TABLE Score (
    scoreId INT IDENTITY(1,1) PRIMARY KEY,
    studentId VARCHAR(10) FOREIGN KEY REFERENCES Student(studentId),
    subject NVARCHAR(50) NOT NULL,
    score FLOAT CHECK (score >= 0 AND score <= 10)
);

-- D? li?u m?u
INSERT INTO Users VALUES ('admin', 'admin123', N'Qu?n tr? viên');
INSERT INTO ClassRoom VALUES ('CNTT1', N'Công ngh? thông tin K68A');
INSERT INTO ClassRoom VALUES ('CNTT2', N'Công ngh? thông tin K68B');

INSERT INTO Student VALUES ('2110310001', N'Nguy?n Van An', 1, 'CNTT1');
INSERT INTO Student VALUES ('2110310002', N'Tr?n Th? Lan', 0, 'CNTT1');

INSERT INTO Score (studentId, subject, score) VALUES 
('2110310001', 'L?p trình Java', 8.5),
('2110310001', 'Co s? d? li?u', 9.0),
('2110310002', 'L?p trình Java', 7.5);


INSERT INTO Users VALUES 
('teacher1', '123', N'Nguy?n Minh Hòa'),
('teacher2', '123', N'Tr?n Qu?c Ð?t'),
('student1', '123', N'Lê Hà My'),
('student2', '123', N'Ph?m Hoàng Nam'),
('manager', 'admin', N'Qu?n lý dào t?o');
INSERT INTO ClassRoom VALUES    
('CNTT3', N'Công ngh? thông tin K68C'),
('CNTT4', N'Công ngh? thông tin K68D'),
('CNTT5', N'Công ngh? thông tin K68E');
INSERT INTO Student VALUES
('2110310003', N'Ph?m Van Bình', 1, 'CNTT2'),
('2110310004', N'Hoàng Thu Trang', 0, 'CNTT2'),
('2110310005', N'Ð? Ð?c Khánh', 1, 'CNTT3'),
('2110310006', N'Vu Thúy Nga', 0, 'CNTT3'),
('2110310007', N'Nguy?n M?nh Hùng', 1, 'CNTT4'),
('2110310008', N'Bùi Thanh Hà', 0, 'CNTT4'),
('2110310009', N'Tr?n H?u Long', 1, 'CNTT5'),
('2110310010', N'Ð?ng M? Linh', 0, 'CNTT5');
    INSERT INTO Score (studentId, subject, score) VALUES
('2110310003', 'L?p trình Java', 8.0),
('2110310003', 'Co s? d? li?u', 7.8),
('2110310004', 'L?p trình Java', 9.2),
('2110310004', 'Co s? d? li?u', 8.0),

('2110310005', 'L?p trình Java', 6.5),
('2110310005', 'M?ng máy tính', 7.5),
('2110310006', 'L?p trình Java', 8.8),
('2110310006', 'M?ng máy tính', 9.0),

('2110310007', 'C?u trúc d? li?u', 7.2),
('2110310007', 'L?p trình Web', 8.0),
('2110310008', 'C?u trúc d? li?u', 9.0),
('2110310008', 'L?p trình Web', 8.6),

('2110310009', 'Toán r?i r?c', 7.0),
('2110310009', 'Xác su?t th?ng kê', 8.2),
('2110310010', 'Toán r?i r?c', 8.5),
('2110310010', 'Xác su?t th?ng kê', 9.1);
