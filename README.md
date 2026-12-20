# Typing Test Full Stack Application

A full-stack web-based typing test application that allows users to practice typing, measure their typing performance, and track their progress over time.

The application includes user authentication, typing tests, performance tracking, and a dashboard to view typing history.

## Technologies Used

### Frontend
- HTML5
- CSS3
- JavaScript

### Backend
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT Authentication
- Maven

### Database
- Microsoft SQL Server

## Features

- User registration and login.
- Secure password encryption using BCrypt.
- JWT-based authentication.
- User profile management.
- Typing practice with separate left-hand and right-hand modes.
- Calculates typing speed (WPM), accuracy, and errors.
- Saves typing test results to the database.
- Displays individual typing test history.
- Dashboard to track typing performance.
- Authenticated access to user-specific results.

## Project Structure

```text
TypingTestFullStack/
│
├── frontend/
│   ├── index.html
│   ├── styles.css
│   └── script.js
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── mvnw
│
├── .gitignore
└── README.md
```

## Prerequisites

Make sure you have the following installed:

- Java JDK 21
- Maven (optional, as Maven Wrapper is included)
- Microsoft SQL Server
- SQL Server Management Studio (SSMS)
- Git
- A modern web browser

## Backend Setup

1. Clone the repository:

```bash
git clone https://github.com/amal-prakashan/TypingTestFullStack.git
```

2. Navigate to the backend folder:

```bash
cd TypingTestFullStack/backend
```

3. Create a SQL Server database named:

```sql
CREATE DATABASE typingSpeedDb;
```

4. Configure the following environment variables before starting the application:

```text
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
JWT_SECRET=your_secure_random_secret
```

The JWT secret should be a securely generated secret of at least 32 bytes.

5. Start the Spring Boot application on Windows:

```cmd
mvnw.cmd spring-boot:run
```

The backend runs at:

```text
http://localhost:8080
```

## Frontend Setup

1. Open the `frontend` folder.
2. Open `index.html` using a local development server, such as the VS Code Live Server extension.
3. Access the application in your browser.

Example:

```text
http://127.0.0.1:5500/index.html
```

Make sure the backend is running while using features that require API access.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users/register` | Register a new user |
| POST | `/api/users/login` | Authenticate a user |
| GET | `/api/users/profile` | Retrieve user profile |
| POST | `/api/results` | Save typing test result |
| GET | `/api/results/history` | Retrieve user's typing history |

Protected endpoints require a valid JWT token in the Authorization header.

```text
Authorization: Bearer your_jwt_token
```

## Security

- Passwords are encrypted using BCrypt.
- JWT tokens are used for authentication.
- Protected API endpoints require authentication.
- Database credentials and JWT secrets are configured through environment variables instead of being stored directly in the source code.

## Future Improvements

- More typing practice modes.
- Additional performance statistics.
- Improved user dashboard.
- Responsive UI enhancements.

## Author

**Amal Prakashan**

GitHub: [amal-prakashan](https://github.com/amal-prakashan)

---

*Built as a full-stack development project using Java, Spring Boot, JavaScript, and Microsoft SQL Server.*
