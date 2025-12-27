1. Overview

This project is a Quiz Management System that allows admins to create and manage quizzes and questions, while users can take quizzes, submit answers, and view results.
The system is built with Spring Boot (backend) and Next.js with React (frontend) and uses JWT-based authentication for security.

The goal is to keep the system simple, reliable, and production-ready, focusing on clean APIs, proper layering, and extensibility.

2. Assumptions

There are two roles: ADMIN and USER

Only admins can:

Create quizzes

Add/update/delete questions

View quiz-level results

Users can:

View active quizzes

Take quizzes

Submit answers

View their own results

Each quiz can be attempted multiple times by a user

Scoring is calculated only on the backend

Correct answers are never exposed to the frontend

Authentication is stateless using JWT

3. Scope
   In Scope

Quiz CRUD (soft delete using status)

Question management (MCQ, TRUE/FALSE, TEXT)

Per-question scoring

Quiz submission & evaluation

User & Admin results APIs

JWT authentication & authorization

Transaction management

Global exception handling

Out of Scope (for now)

Quiz retake limits

Time-based quizzes

Question randomization

Leaderboards

Email notifications

4. Tech Stack
   Backend

Java 17

Spring Boot

Spring Security + JWT

Spring Data JPA

MySQL

Maven

Frontend

Next.js

React

Fetch/Axios for API calls

Tools

IDE: VS Code / Eclipse

DB: MySQL

Version Control: GitHub

API Testing: Postman

5. High-Level Architecture
   Controller → Service → Repository → Database
   |
   Security (JWT)


Controllers handle HTTP requests

Services contain business logic

Repositories interact with DB

JWT filter authenticates requests

Global exception handler manages errors

6. Database Schema (Simplified)
   users

id (PK)

name

email (unique)

password

role (ADMIN / USER)

quiz

id (PK)

title

description

status (ACTIVE / INACTIVE)

created_by

created_at

last_updated_by

last_updated_at

question

id (PK)

quiz_id (FK → quiz.id)

type (MCQ / TRUE_FALSE / TEXT)

question_text

correct_answer

score

status

last_updated_by

last_updated_at

option_table

id (PK)

question_id (FK → question.id)

option_text

quiz_attempt

id (PK)

user_id

quiz_id (FK → quiz.id)

total_score

obtained_score

attempted_at

answer

id (PK)

attempt_id (FK → quiz_attempt.id)

question_id (FK → question.id)

user_answer

correct

score_awarded

7. REST API Design
   Authentication
   Method	Endpoint	Description
   POST	/api/auth/signup	User registration
   POST	/api/auth/login	Login & JWT generation
   Quiz APIs
   Method	Endpoint	Role	Description
   GET	/api/quizzes	USER	List active quizzes
   GET	/api/quizzes/{id}	USER	Quiz details
   POST	/api/admin/quizzes	ADMIN	Create quiz
   DELETE	/api/admin/quizzes/{id}	ADMIN	Deactivate quiz
   Question APIs
   Method	Endpoint	Role	Description
   POST	/api/admin/questions	ADMIN	Add question
   GET	/api/quizzes/{quizId}/questions	USER	Get quiz questions
   DELETE	/api/admin/questions/{id}	ADMIN	Soft delete question
   Quiz Submission & Results
   Method	Endpoint	Role	Description
   POST	/api/quizzes/submit	USER	Submit quiz
   GET	/api/users/me/results	USER	View own results
   GET	/api/admin/quizzes/{id}/results	ADMIN	View quiz results
8. Security Approach

JWT-based stateless authentication

JWT contains:

userId

email

role

Spring Security enforces role-based access

Admin APIs protected using ROLE_ADMIN

User identity extracted from JWT (no hardcoding)

9. Transaction Management

Quiz submission is wrapped in @Transactional

Ensures:

Attempt creation

Answer persistence

Score calculation

Automatic rollback on failure

10. Error Handling

Centralized using @RestControllerAdvice

Custom exceptions for:

Resource not found

Invalid requests

Clean JSON error responses

11. Scope Changes During Implementation

Added quiz attempt & answer tables to support scoring

Introduced soft deletes instead of hard deletes

Added user-level and admin-level results APIs

Extended JWT to include userId

Added transaction management for submissions

12. Reflection & Next Steps

If more time were available, the next improvements would be:

Pagination for results

Swagger/OpenAPI documentation

Quiz retake rules

Time-limited quizzes

Frontend UI polish

Deployment using Docker + cloud hosting