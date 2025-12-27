1. Description

This project is a Quiz Management System built using Next.js with React for the frontend, Spring Boot for the backend, and MySQL as the database.
It allows an admin to create and manage quizzes, while users can log in, take quizzes, and view their results.

Authentication is implemented using JWT, with role-based access for ADMIN and USER.

2. Scope & Assumptions

Two roles: ADMIN and USER

Users must log in to take quizzes

Admin can create quizzes and view all quiz results

Users can view only their own results

Supported question types:

MCQ

True / False

One quiz attempt per user

Focus on core functionality and reliability

3. High-Level Architecture
   Next.js (React Frontend)
   |
   Spring Boot REST APIs
   |
   MySQL Database

4. Database Schema
   users

Stores registered users and their roles.

Column	Type
id	BIGINT (PK)
name	VARCHAR
email	VARCHAR (UNIQUE)
password	VARCHAR
role	ENUM (ADMIN, USER)
created_at	TIMESTAMP
quiz

Stores quizzes created by admins.

Column	Type
id	BIGINT (PK)
title	VARCHAR
description	TEXT
created_by	BIGINT (FK → users.id)
created_at	TIMESTAMP
question

Stores questions for each quiz.

Column	Type
id	BIGINT (PK)
quiz_id	BIGINT (FK)
type	ENUM (MCQ, TRUE_FALSE)
question_text	TEXT
correct_answer	VARCHAR
option

Stores options for MCQ questions.

Column	Type
id	BIGINT (PK)
question_id	BIGINT (FK)
option_text	VARCHAR
quiz_attempt

Stores quiz attempts made by users.

Column	Type
id	BIGINT (PK)
user_id	BIGINT (FK)
quiz_id	BIGINT (FK)
score	INT
attempted_at	TIMESTAMP
answer

Stores answers submitted by users.

Column	Type
id	BIGINT (PK)
attempt_id	BIGINT (FK)
question_id	BIGINT (FK)
given_answer	VARCHAR
is_correct	BOOLEAN
5. REST APIs
   Authentication

Used for user login and registration.

POST /api/auth/register – Register new user

POST /api/auth/login – Login and receive JWT

Admin APIs (ADMIN role)

Used to manage quizzes and view results.

POST /api/admin/quizzes – Create a quiz

POST /api/admin/quizzes/{id}/questions – Add questions

GET /api/admin/quizzes – List quizzes

GET /api/admin/quizzes/{id}/results – View all quiz results

User APIs (USER role)

Used to take quizzes and view results.

GET /api/quizzes – List available quizzes

GET /api/quizzes/{id} – Get quiz details

POST /api/quizzes/{id}/submit – Submit quiz

GET /api/quizzes/{id}/results – View own result

6. UI Components / Pages (Next.js + React)
   Authentication UI

Used for user access.

Login Page

Register Page

Admin UI

Used by admins to manage quizzes.

Quiz List Page

Create Quiz Page

Add Questions Form

Quiz Results Page (all users)

User UI

Used by users to participate in quizzes.

Quiz List Page

Quiz Attempt Page

Quiz Result Page

7. Development Plan

Setup Spring Boot backend and MySQL

Implement JWT authentication

Build admin quiz management

Build user quiz flow

Connect frontend with backend APIs

Test, demo, and deploy

8. Future Enhancements

Timed quizzes

Multiple attempts

Question randomization

Analytics dashboard

Password reset and email verification