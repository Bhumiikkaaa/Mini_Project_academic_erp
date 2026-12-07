-- Step 2 : add unique keys, checks and foreign keys
USE academic_erp;

-- unique constraints
ALTER TABLE employees      ADD CONSTRAINT uk_employee_email   UNIQUE (email);
ALTER TABLE students       ADD CONSTRAINT uk_student_roll     UNIQUE (roll_number);
ALTER TABLE students       ADD CONSTRAINT uk_student_email    UNIQUE (email);
ALTER TABLE courses        ADD CONSTRAINT uk_course_code      UNIQUE (course_code);
ALTER TABLE specialisation ADD CONSTRAINT uk_specialisation_code UNIQUE (code);
ALTER TABLE departments    ADD CONSTRAINT uk_department_name  UNIQUE (name);
ALTER TABLE specialisation_course ADD CONSTRAINT uk_spec_course    UNIQUE (specialisation_id, course_id);
ALTER TABLE student_courses       ADD CONSTRAINT uk_student_course UNIQUE (student_id, course_id);

-- simple checks
ALTER TABLE courses  ADD CONSTRAINT chk_course_credits CHECK (credits > 0);
ALTER TABLE students ADD CONSTRAINT chk_student_cgpa   CHECK (cgpa BETWEEN 0 AND 4);

-- foreign keys
ALTER TABLE employees
    ADD CONSTRAINT fk_employee_department FOREIGN KEY (department) REFERENCES departments (department_id);

ALTER TABLE students
    ADD CONSTRAINT fk_student_domain FOREIGN KEY (domain) REFERENCES domains (domain_id);

ALTER TABLE specialisation_course
    ADD CONSTRAINT fk_sc_specialisation FOREIGN KEY (specialisation_id) REFERENCES specialisation (specialisation_id) ON DELETE CASCADE,
    ADD CONSTRAINT fk_sc_course         FOREIGN KEY (course_id)         REFERENCES courses (course_id)               ON DELETE CASCADE;

ALTER TABLE student_courses
    ADD CONSTRAINT fk_stc_student FOREIGN KEY (student_id) REFERENCES students (student_id) ON DELETE CASCADE,
    ADD CONSTRAINT fk_stc_course  FOREIGN KEY (course_id)  REFERENCES courses (course_id)   ON DELETE CASCADE;
