# Academic ERP – Compute Student Specialisation (Use Case 5.2)

An employee of the **Admin department** logs in with Google and can view the
specialisation of every student, filtered by domain, specialisation, or
"only students who have a specialisation".

**Rule:** a student has a specialisation if the credits of the courses they
selected in that specialisation add up to **more than 20**.

A **student** (normal user) logs in with Google and sees only their own
specialisation and credit breakdown.

## Tech stack
| Layer    | Technology |
|----------|------------|
| Frontend | React (Vite), `@react-oauth/google` |
| Backend  | Spring Boot 3, Spring Data JPA, Spring Security (OAuth2 resource server) |
| Database | MySQL |
| Login    | Google OAuth (ID token) with role based access (ADMIN / STUDENT) |

## Folder structure
```
academic-erp/
├── database/            create_tables.sql, alter_tables.sql, insert_data.sql
├── backend/             Spring Boot REST API
│   └── src/main/java/com/erp/backend/
│       ├── entity/        JPA classes mapped to tables
│       ├── repository/    database access (Spring Data JPA)
│       ├── service/       business logic (specialisation rule, role lookup)
│       ├── controller/    REST endpoints
│       ├── dto/           objects returned as JSON
│       ├── config/        security, Google token check, CORS
│       └── exception/     global error handling
└── frontend/            React app
    └── src/
        ├── pages/         Login, AdminPage, StudentPage
        ├── components/    CreditTable
        └── api.js         fetch helper that adds the Google token
```

## How to run

### 1. Database
```bash
mysql -u root -p < database/create_tables.sql
mysql -u root -p < database/alter_tables.sql
mysql -u root -p < database/insert_data.sql
```
Before running `insert_data.sql`, replace `your.admin.email@gmail.com` and
`your.student.email@gmail.com` with the two Google accounts you will log in with.
## Before you run (important)
Open database/insert_data.sql and replace the two emails marked "CHANGE ME":
- your.admin.email@gmail.com   -> a Google account that will log in as ADMIN
- your.student.email@gmail.com -> a different Google account that will log in as STUDENT
Any Google account not in the employees/students tables is rejected with 403.

### 2. Backend (port 8080)
```bash
cd backend
export GOOGLE_CLIENT_ID=<your client id>
export DB_USERNAME=root
export DB_PASSWORD=<your mysql password>
./mvnw spring-boot:run
```

### 3. Frontend (port 5173)
```bash
cd frontend
cp .env.example .env      # then put your client id in .env
npm install
npm run dev
```
Open http://localhost:5173

## REST API
| Method | URL | Role | Description |
|--------|-----|------|-------------|
| GET | `/api/auth/me` | any logged in | returns email, name and role |
| GET | `/api/admin/domains` | ADMIN | domain dropdown |
| GET | `/api/admin/specialisations` | ADMIN | specialisation dropdown |
| GET | `/api/admin/students/specialisations?domainId=&specialisationId=&onlySpecialised=` | ADMIN | all students with computed specialisation |
| GET | `/api/admin/students/{id}/specialisation` | ADMIN | one student |
| GET | `/api/student/specialisation` | STUDENT | logged-in student's own data |

## Error handling
| Situation | Response |
|-----------|----------|
| No / invalid Google token | 401 |
| Email not registered, or student opening an admin URL | 403 |
| Domain / specialisation / student id that does not exist | 404 |
| Wrong type (e.g. `domainId=abc`) or negative id | 400 |
