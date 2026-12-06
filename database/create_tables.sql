-- Academic ERP : 5.2 Compute Student Specialisation
-- Step 1 : create the database and all tables (no foreign keys here, they are added in alter_tables.sql)

CREATE DATABASE IF NOT EXISTS academic_erp;
USE academic_erp;

CREATE TABLE departments (
    department_id INT          NOT NULL AUTO_INCREMENT,
    name          VARCHAR(50)  NOT NULL,
    capacity      INT          NOT NULL,
    PRIMARY KEY (department_id)
);

CREATE TABLE employees (
    employee_id     INT          NOT NULL AUTO_INCREMENT,
    first_name      VARCHAR(50)  NOT NULL,
    last_name       VARCHAR(50),
    email           VARCHAR(100) NOT NULL,
    title           VARCHAR(50),
    photograph_path VARCHAR(255),
    department      INT          NOT NULL,
    PRIMARY KEY (employee_id)
);

CREATE TABLE domains (
    domain_id     INT          NOT NULL AUTO_INCREMENT,
    program       VARCHAR(50)  NOT NULL,
    batch         INT          NOT NULL,
    capacity      INT          NOT NULL,
    qualification VARCHAR(100),
    PRIMARY KEY (domain_id)
);

CREATE TABLE students (
    student_id      INT          NOT NULL AUTO_INCREMENT,
    roll_number     VARCHAR(20)  NOT NULL,
    first_name      VARCHAR(50)  NOT NULL,
    last_name       VARCHAR(50),
    email           VARCHAR(100) NOT NULL,
    photograph_path VARCHAR(255),
    cgpa            DECIMAL(3,2),
    total_credits   INT          DEFAULT 0,
    graduation_year INT,
    domain          INT          NOT NULL,
    PRIMARY KEY (student_id)
);

CREATE TABLE courses (
    course_id   INT          NOT NULL AUTO_INCREMENT,
    course_code VARCHAR(20)  NOT NULL,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    year        INT,
    term        VARCHAR(10),
    credits     INT          NOT NULL,
    capacity    INT,
    PRIMARY KEY (course_id)
);

CREATE TABLE specialisation (
    specialisation_id INT          NOT NULL AUTO_INCREMENT,
    code              VARCHAR(20)  NOT NULL,
    name              VARCHAR(100) NOT NULL,
    description       VARCHAR(255),
    year              INT,
    credits_required  INT          NOT NULL DEFAULT 20,
    PRIMARY KEY (specialisation_id)
);

-- which courses belong to which specialisation (many-to-many)
CREATE TABLE specialisation_course (
    id                INT NOT NULL AUTO_INCREMENT,
    specialisation_id INT NOT NULL,
    course_id         INT NOT NULL,
    PRIMARY KEY (id)
);

-- which courses a student has selected (many-to-many)
CREATE TABLE student_courses (
    id         INT NOT NULL AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id  INT NOT NULL,
    comments   VARCHAR(255),
    PRIMARY KEY (id)
);
