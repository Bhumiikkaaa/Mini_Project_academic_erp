-- Step 3 : sample data
-- IMPORTANT: replace the two emails marked "CHANGE ME" with your own Gmail ids before running
USE academic_erp;

INSERT INTO departments (department_id, name, capacity) VALUES
(1, 'Admin',    10),
(2, 'Accounts', 10);

INSERT INTO employees (first_name, last_name, email, title, department) VALUES
('Admin',  'User',   'your.admin.email@gmail.com', 'Academic Officer', 1),   -- CHANGE ME (admin login)
('Ramesh', 'Kumar',  'ramesh.kumar@erp.edu',       'Registrar',        1),
('Sunita', 'Sharma', 'sunita.sharma@erp.edu',      'Accountant',       2);

INSERT INTO domains (domain_id, program, batch, capacity, qualification) VALUES
(1, 'iMTech CSE', 2022, 120, '12th with PCM'),
(2, 'MTech CSE',  2024,  60, 'BTech/BE in CS or IT'),
(3, 'MTech ECE',  2024,  40, 'BTech/BE in ECE');

INSERT INTO specialisation (specialisation_id, code, name, description, year, credits_required) VALUES
(1, 'TS',   'Theory & Systems',            'Algorithms, compilers, OS',   2024, 20),
(2, 'DS',   'Data Science',                'ML, data mining, NLP',        2024, 20),
(3, 'NC',   'Networking & Communication',  'Networks and wireless',       2024, 20),
(4, 'VLSI', 'VLSI Systems',                'Chip design and embedded',    2024, 20);

INSERT INTO courses (course_id, course_code, name, year, term, credits, capacity) VALUES
(1,  'CS501', 'Machine Learning',                2024, 'T1', 4, 80),
(2,  'CS502', 'Data Mining',                     2024, 'T1', 4, 60),
(3,  'CS503', 'Natural Language Processing',     2024, 'T2', 4, 60),
(4,  'CS504', 'Deep Learning',                   2024, 'T2', 4, 60),
(5,  'CS505', 'Big Data Analytics',              2024, 'T1', 4, 60),
(6,  'CS506', 'Advanced Database Systems',       2024, 'T2', 4, 60),
(7,  'CS601', 'Design and Analysis of Algorithms', 2024, 'T1', 4, 80),
(8,  'CS602', 'Compiler Design',                 2024, 'T2', 4, 60),
(9,  'CS603', 'Operating Systems',               2024, 'T1', 4, 80),
(10, 'CS604', 'Distributed Systems',             2024, 'T2', 4, 60),
(11, 'CS605', 'Theory of Computation',           2024, 'T1', 4, 60),
(12, 'EC501', 'Computer Networks',               2024, 'T1', 4, 60),
(13, 'EC502', 'Wireless Communication',          2024, 'T2', 4, 40),
(14, 'EC503', 'Network Security',                2024, 'T2', 4, 40),
(15, 'EC601', 'Digital VLSI Design',             2024, 'T1', 4, 40),
(16, 'EC602', 'Embedded Systems',                2024, 'T1', 4, 40),
(17, 'EC603', 'Analog IC Design',                2024, 'T2', 4, 40),
(18, 'EC604', 'VLSI Testing',                    2024, 'T2', 4, 40),
(19, 'EC605', 'Low Power VLSI',                  2024, 'T1', 4, 40),
(20, 'EC606', 'Hardware Security',               2024, 'T2', 4, 40),
(21, 'GE501', 'Research Methodology',            2024, 'T1', 2, 120);

-- course -> specialisation (CS506 and EC606 belong to two specialisations, GE501 to none)
INSERT INTO specialisation_course (specialisation_id, course_id) VALUES
(2, 1), (2, 2), (2, 3), (2, 4), (2, 5), (2, 6),
(1, 6), (1, 7), (1, 8), (1, 9), (1, 10), (1, 11),
(3, 12), (3, 13), (3, 14), (3, 20),
(4, 15), (4, 16), (4, 17), (4, 18), (4, 19), (4, 20);

INSERT INTO students (student_id, roll_number, first_name, last_name, email, cgpa, total_credits, graduation_year, domain) VALUES
(1, 'IMT2022001', 'Aarav',  'Mehta',  'your.student.email@gmail.com', 3.60, 24, 2027, 1),  -- CHANGE ME (student login)
(2, 'IMT2022002', 'Diya',   'Rao',    'diya.rao@erp.edu',       3.40, 24, 2027, 1),
(3, 'IMT2022003', 'Rohan',  'Verma',  'rohan.verma@erp.edu',    3.10, 22, 2027, 1),
(4, 'MT2024001',  'Meera',  'Iyer',   'meera.iyer@erp.edu',     3.20, 22, 2026, 2),
(5, 'MT2024002',  'Kabir',  'Singh',  'kabir.singh@erp.edu',    3.80, 24, 2026, 2),
(6, 'MT2024101',  'Ananya', 'Nair',   'ananya.nair@erp.edu',    3.50, 24, 2026, 3),
(7, 'MT2024102',  'Vikram', 'Joshi',  'vikram.joshi@erp.edu',   2.90, 22, 2026, 3),
(8, 'MT2024103',  'Isha',   'Patel',  'isha.patel@erp.edu',     NULL,  0, 2026, 3);

-- selected courses
-- Aarav : 6 DS courses = 24 credits  -> Data Science
-- Diya  : 6 TS courses = 24 credits  -> Theory & Systems
-- Rohan : 5 DS courses = 20 credits  -> NOT specialised (needs more than 20)
-- Meera : mixed courses              -> none
-- Kabir : 6 DS courses               -> Data Science
-- Ananya: 6 VLSI courses             -> VLSI Systems
-- Vikram: NC 16 credits              -> none
-- Isha  : no courses yet             -> none
INSERT INTO student_courses (student_id, course_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6),
(2, 6), (2, 7), (2, 8), (2, 9), (2, 10), (2, 11),
(3, 1), (3, 2), (3, 3), (3, 4), (3, 5), (3, 21),
(4, 1), (4, 2), (4, 7), (4, 8), (4, 12), (4, 21),
(5, 1), (5, 2), (5, 3), (5, 4), (5, 5), (5, 6),
(6, 15), (6, 16), (6, 17), (6, 18), (6, 19), (6, 20),
(7, 12), (7, 13), (7, 14), (7, 20), (7, 15), (7, 21);
