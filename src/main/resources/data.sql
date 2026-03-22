CREATE TABLE students (
             student_id SERIAL PRIMARY KEY,
             student_name VARCHAR(100) NOT NULL,
             email VARCHAR(100) NOT NULL,
             phone_number VARCHAR(15) NOT NULL
);

CREATE TABLE instructors (
            instructor_id SERIAL PRIMARY KEY,
            instructor_name VARCHAR(100) NOT NULL,
            email VARCHAR(100) NOT NULL
);

CREATE TABLE courses (
            course_id SERIAL PRIMARY KEY,
            course_name VARCHAR(100) NOT NULL,
            description TEXT,
            instructor_id INT REFERENCES
                             students(student_id)
            ON DELETE CASCADE
            ON UPDATE CASCADE
            NOT NULL
);

CREATE TABLE student_course (
             student_id INT REFERENCES students(student_id)
               ON DELETE CASCADE
               ON UPDATE CASCADE
               NOT NULL,
             course_id INT REFERENCES courses(course_id)
               ON DELETE CASCADE
               ON UPDATE CASCADE
               NOT NULL
);

INSERT INTO students (student_name, email, phone_number) VALUES
            ('Alice Johnson', 'alice.j@example.com', '555-0101'),
            ('Bob Smith', 'bob.smith@example.com', '555-0102'),
            ('Charlie Davis', 'charlie.d@example.com', '555-0103');

INSERT INTO instructors (instructor_name, email) VALUES
            ('Dr. Aris Totle', 'aristotle@university.edu'),
            ('Prof. Ada Lovelace', 'ada.l@university.edu');

INSERT INTO courses (course_name, description, instructor_id) VALUES
            ('Intro to Philosophy', 'A deep dive into ethics and logic.', 1),
            ('Advanced Algorithms', 'Complexity theory and data structures.', 2),
            ('Database Design', 'Learning SQL and relational modeling.', 2);

INSERT INTO student_course (student_id, course_id) VALUES
            (1, 1), -- Alice in Philosophy
            (1, 3), -- Alice in Database Design
            (2, 2), -- Bob in Algorithms
            (2, 3), -- Bob in Database Design
            (3, 1); -- Charlie in Philosophy

SELECT
    s.student_name,
    c.course_name,
    i.instructor_name
FROM students s
         JOIN student_course sc ON s.student_id = sc.student_id
         JOIN courses c ON sc.course_id = c.course_id
         JOIN instructors i ON c.instructor_id = i.instructor_id;
