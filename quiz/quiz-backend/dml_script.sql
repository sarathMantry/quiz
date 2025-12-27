USE quiz_management;

-- =========================
-- INSERT ADMIN USER
-- =========================
-- Password is "admin123" (bcrypt hash example)
INSERT INTO users (id, name, email, password, role)
VALUES
    (1, 'Admin User', 'admin@quiz.com',
     '$2a$10$7s5E9pQK0q8ZrZl8jJQmYOFH5K0LJrXPXy5L9z0YtXn8Q8E0y6U4y',
     'ADMIN');

-- =========================
-- INSERT QUIZZES
-- =========================
INSERT INTO quiz (id, title, description, created_by) VALUES
                                                          (1, 'Java Basics', 'Basic Java programming questions', 1),
                                                          (2, 'Spring Boot', 'Spring Boot fundamentals', 1),
                                                          (3, 'React Basics', 'React and JSX basics', 1),
                                                          (4, 'General Knowledge', 'Mixed general knowledge questions', 1),
                                                          (5, 'SQL Basics', 'Basic SQL queries and concepts', 1);

-- =========================
-- INSERT QUESTIONS
-- =========================
INSERT INTO question (id, quiz_id, type, question_text, correct_answer, score) VALUES
-- Java Basics
(1, 1, 'MCQ', 'Which keyword is used to inherit a class in Java?', 'extends', 2),
(2, 1, 'TRUE_FALSE', 'Java supports multiple inheritance using classes.', 'false', 1),
(3, 1, 'TEXT', 'What is the entry point method of a Java program?', 'main', 2),

-- Spring Boot
(4, 2, 'MCQ', 'Which annotation is used to start a Spring Boot application?', '@SpringBootApplication', 2),
(5, 2, 'TRUE_FALSE', 'Spring Boot eliminates the need for XML configuration.', 'true', 1),

-- React Basics
(6, 3, 'MCQ', 'Which hook is used to manage state in React?', 'useState', 2),
(7, 3, 'TRUE_FALSE', 'JSX is mandatory in React.', 'false', 1),

-- General Knowledge
(8, 4, 'MCQ', 'What is the capital of India?', 'New Delhi', 1),
(9, 4, 'TRUE_FALSE', 'The sun revolves around the earth.', 'false', 1),

-- SQL Basics
(10, 5, 'MCQ', 'Which SQL command is used to retrieve data?', 'SELECT', 1),
(11, 5, 'TEXT', 'Which clause is used to filter records in SQL?', 'WHERE', 2);

-- =========================
-- INSERT OPTIONS (MCQ)
-- =========================
INSERT INTO option_table (question_id, option_text) VALUES
-- Q1
(1, 'implements'),
(1, 'extends'),
(1, 'inherits'),
(1, 'super'),

-- Q4
(4, '@SpringApplication'),
(4, '@EnableAutoConfiguration'),
(4, '@SpringBootApplication'),
(4, '@Configuration'),

-- Q6
(6, 'useEffect'),
(6, 'useContext'),
(6, 'useState'),
(6, 'useReducer'),

-- Q8
(8, 'Mumbai'),
(8, 'New Delhi'),
(8, 'Kolkata'),
(8, 'Chennai'),

-- Q10
(10, 'INSERT'),
(10, 'UPDATE'),
(10, 'SELECT'),
(10, 'DELETE');