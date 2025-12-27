USE quiz_management;

-- =========================
-- INSERT ADMIN USER
-- =========================
INSERT INTO users (
    id, name, email, password, role, status
) VALUES (
             1,
             'Admin User',
             'admin@quiz.com',
             '$2a$10$7s5E9pQK0q8ZrZl8jJQmYOFH5K0LJrXPXy5L9z0YtXn8Q8E0y6U4y',
             'ADMIN',
             'ACTIVE'
         );

-- =========================
-- INSERT QUIZZES
-- =========================
INSERT INTO quiz (
    id, title, description, status, created_by, last_updated_by, last_updated_at
) VALUES
      (1, 'Java Basics', 'Basic Java programming questions', 'ACTIVE', 1, 1, NOW()),
      (2, 'Spring Boot', 'Spring Boot fundamentals', 'ACTIVE', 1, 1, NOW()),
      (3, 'React Basics', 'React and JSX basics', 'ACTIVE', 1, 1, NOW()),
      (4, 'General Knowledge', 'Mixed general knowledge questions', 'ACTIVE', 1, 1, NOW()),
      (5, 'SQL Basics', 'Basic SQL concepts', 'ACTIVE', 1, 1, NOW());

-- =========================
-- INSERT QUESTIONS
-- =========================
INSERT INTO question (
    id, quiz_id, type, question_text, correct_answer, score,
    status, last_updated_by, last_updated_at
) VALUES
      (1, 1, 'MCQ', 'Which keyword is used to inherit a class in Java?', 'extends', 2, 'ACTIVE', 1, NOW()),
      (2, 1, 'TRUE_FALSE', 'Java supports multiple inheritance using classes.', 'false', 1, 'ACTIVE', 1, NOW()),
      (3, 1, 'TEXT', 'What is the entry point method of a Java program?', 'main', 2, 'ACTIVE', 1, NOW()),

      (4, 2, 'MCQ', 'Which annotation starts a Spring Boot application?', '@SpringBootApplication', 2, 'ACTIVE', 1, NOW()),
      (5, 2, 'TRUE_FALSE', 'Spring Boot reduces boilerplate code.', 'true', 1, 'ACTIVE', 1, NOW()),

      (6, 3, 'MCQ', 'Which hook manages state in React?', 'useState', 2, 'ACTIVE', 1, NOW()),

      (7, 4, 'MCQ', 'What is the capital of India?', 'New Delhi', 1, 'ACTIVE', 1, NOW()),

      (8, 5, 'MCQ', 'Which SQL command retrieves data?', 'SELECT', 1, 'ACTIVE', 1, NOW());

-- =========================
-- INSERT OPTIONS
-- =========================
INSERT INTO option_table (
    question_id, option_text, status, last_updated_by, last_updated_at
) VALUES
      (1, 'implements', 'ACTIVE', 1, NOW()),
      (1, 'extends', 'ACTIVE', 1, NOW()),
      (1, 'inherits', 'ACTIVE', 1, NOW()),
      (1, 'super', 'ACTIVE', 1, NOW()),

      (4, '@SpringApplication', 'ACTIVE', 1, NOW()),
      (4, '@EnableAutoConfiguration', 'ACTIVE', 1, NOW()),
      (4, '@SpringBootApplication', 'ACTIVE', 1, NOW()),

      (6, 'useEffect', 'ACTIVE', 1, NOW()),
      (6, 'useState', 'ACTIVE', 1, NOW()),

      (7, 'Mumbai', 'ACTIVE', 1, NOW()),
      (7, 'New Delhi', 'ACTIVE', 1, NOW()),

      (8, 'INSERT', 'ACTIVE', 1, NOW()),
      (8, 'SELECT', 'ACTIVE', 1, NOW());