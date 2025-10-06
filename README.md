# Login App with Spring Boot, Spring Security, JWT, and React

A complete authentication system with JWT tokens stored in HTTP-only cookies for enhanced security.

## Features

- **Backend**: Spring Boot with Spring Security
- **Authentication**: JWT tokens with HTTP-only cookies
- **Frontend**: React with modern UI
- **Database**: H2 in-memory database
- **Security**: Password encryption, CORS configuration, secure cookie handling

## Project Structure

```
├── src/main/java/com/example/loginapp/
│   ├── config/          # Configuration classes
│   ├── controller/      # REST controllers
│   ├── dto/            # Data Transfer Objects
│   ├── entity/         # JPA entities
│   ├── repository/     # Data repositories
│   ├── security/       # Security configuration
│   ├── service/        # Business logic
│   └── util/           # Utility classes
├── frontend/
│   ├── public/         # Static files
│   ├── src/
│   │   ├── components/ # React components
│   │   ├── services/   # API services
│   │   └── App.js      # Main app component
│   └── package.json    # Frontend dependencies
└── pom.xml            # Backend dependencies
```

## How to Run

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- Maven 3.6 or higher (or use the included Maven wrapper)

### Quick Start (Windows)
1. Set JAVA_HOME environment variable:
   ```cmd
   set JAVA_HOME=C:\Program Files\Java\jdk-24
   ```
   (Adjust path based on your Java installation)

2. Run the batch script:
   ```cmd
   run.bat
   ```
   This will start both backend and frontend automatically.

### Manual Setup

#### Backend Setup
1. Navigate to the project root directory
2. Set JAVA_HOME (if not already set):
   ```cmd
   set JAVA_HOME=C:\Program Files\Java\jdk-24
   ```
3. Run the Spring Boot application:
   ```cmd
   .\mvnw.cmd spring-boot:run
   ```
4. The backend will start on `http://localhost:8090`

#### Frontend Setup
1. Navigate to the frontend directory:
   ```cmd
   cd frontend
   ```
2. Install dependencies:
   ```cmd
   npm install
   ```
3. Start the React development server:
   ```cmd
   npm start
   ```
4. The frontend will start on `http://localhost:3000`

### PowerShell Execution Policy Issue
If you encounter PowerShell execution policy errors, run PowerShell as Administrator and execute:
```powershell
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
```

## API Endpoints

- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login user (sets HTTP-only cookie)
- `POST /api/auth/logout` - Logout user (clears cookie)
- `GET /api/auth/validate` - Validate JWT token

## Security Features

1. **JWT Tokens**: Secure token-based authentication
2. **HTTP-Only Cookies**: Tokens stored in HTTP-only cookies (not accessible via JavaScript)
3. **Password Encryption**: BCrypt password hashing
4. **CORS Configuration**: Proper cross-origin resource sharing
5. **Input Validation**: Server-side validation for all inputs

## Usage

1. Open `http://localhost:3000` in your browser
2. Register a new account or login with existing credentials
3. Upon successful login, you'll be redirected to the dashboard
4. The JWT token is automatically stored in an HTTP-only cookie
5. All subsequent requests include the token automatically

## Database

The application uses H2 in-memory database for simplicity. You can access the H2 console at `http://localhost:8090/h2-console` with:
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `Username`
- Password: `password`

## Testing

You can test the authentication flow:
1. Register a new user
2. Login with the credentials
3. Access protected routes
4. Logout to clear the session

The JWT token is automatically managed through HTTP-only cookies, providing a secure authentication mechanism.
"# Spring-Security-Using-JWT" 
