# Bug Tracking Website - Quick Start Guide

This is a full-stack bug tracking application with Spring Boot backend and Angular frontend.

## Prerequisites

- **Java 17** or higher
- **Maven 3.6+** (for backend)
- **Node.js 18+** and **npm** (for frontend)
- **Angular CLI** (will be installed via npm)

## Running the Application

### Step 1: Start the Backend (Spring Boot)

1. Open a terminal/command prompt
2. Navigate to the backend directory:
   ```bash
   cd backend
   ```

3. Run the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```
   
   Or if you prefer to build first:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. Wait for the application to start. You should see:
   ```
   Started BugTrackerApplication in X.XXX seconds
   ```

5. The backend will be running on: **http://localhost:8080**

6. You can access the H2 database console at: **http://localhost:8080/h2-console**
   - JDBC URL: `jdbc:h2:mem:bugtracker`
   - Username: `sa`
   - Password: (leave empty)

### Step 2: Start the Frontend (Angular)

1. Open a **new** terminal/command prompt (keep the backend running)
2. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```

3. Install dependencies (first time only):
   ```bash
   npm install
   ```

4. Start the Angular development server:
   ```bash
   npm start
   ```
   
   Or if you have Angular CLI installed globally:
   ```bash
   ng serve
   ```

5. Wait for the application to compile. You should see:
   ```
   ** Angular Live Development Server is listening on localhost:4200 **
   ```

6. The frontend will be running on: **http://localhost:4200**

### Step 3: Access the Application

1. Open your web browser
2. Navigate to: **http://localhost:4200**
3. You'll see the login page
4. **Register a new account** or login if you already have one

## First Time Setup

### Creating Your First Account

1. On the login page, click "Need an account? Register"
2. Fill in the registration form:
   - Username
   - Email
   - Name
   - Password
3. Click "Register"
4. You'll be redirected to the login page
5. Login with your credentials

### Getting Started

1. **Create a Project**: Click "Create New Project" on the projects page
2. **Add User Stories**: Open a project and click "Create User Story"
   - Add a title, description, and story points
3. **Assign Stories**: Click on a user story to view details and assign it to a team member
4. **Log Defects**: In the user story detail page, click "Log Defect" to add defects with proper details

## Troubleshooting

### Backend Issues

- **Port 8080 already in use**: 
  - Change the port in `backend/src/main/resources/application.properties`
  - Update `server.port=8081` (or another available port)
  - Update frontend API URLs accordingly

- **Maven not found**: 
  - Install Maven or use Maven wrapper: `./mvnw spring-boot:run` (Linux/Mac) or `mvnw.cmd spring-boot:run` (Windows)

### Frontend Issues

- **Port 4200 already in use**:
  - Angular will automatically ask to use a different port
  - Or specify: `ng serve --port 4201`

- **npm install fails**:
  - Make sure Node.js 18+ is installed
  - Try: `npm cache clean --force` then `npm install`

- **CORS errors**:
  - Make sure backend is running on port 8080
  - Check `backend/src/main/java/com/bugtracker/config/SecurityConfig.java` for CORS settings

### Database

- The H2 database is **in-memory**, meaning all data is lost when you restart the backend
- To persist data, you can change the H2 configuration in `application.properties` to use a file-based database:
  ```
  spring.datasource.url=jdbc:h2:file:./data/bugtracker
  ```

## API Endpoints

The backend provides the following REST API endpoints:

- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration
- `GET /api/projects` - List all projects
- `POST /api/projects` - Create project
- `GET /api/projects/{id}` - Get project details
- `GET /api/user-stories/project/{projectId}` - Get user stories for a project
- `POST /api/user-stories` - Create user story
- `PUT /api/user-stories/{id}/assign` - Assign user story
- `GET /api/defects/user-story/{userStoryId}` - Get defects for a user story
- `POST /api/defects` - Create defect
- `PUT /api/defects/{id}` - Update defect

All endpoints (except auth) require JWT authentication token in the Authorization header.

## Project Structure

```
BT/
├── backend/                 # Spring Boot application
│   ├── src/main/java/      # Java source code
│   ├── src/main/resources/ # Configuration files
│   └── pom.xml             # Maven dependencies
│
└── frontend/               # Angular application
    ├── src/app/            # Angular source code
    ├── angular.json        # Angular configuration
    └── package.json        # npm dependencies
```

## Development Notes

- Backend uses **H2 in-memory database** - data resets on restart
- Frontend uses **Angular 17** with TypeScript
- Authentication uses **JWT tokens** stored in localStorage
- CORS is configured to allow `http://localhost:4200` to access the backend
