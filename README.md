# Effort Estimate Backend

A Spring Boot REST API backend for effort estimation, helping teams estimate project tasks based on skill profiles and task complexity.

## Tech Stack

- **Java 17**
- **Spring Boot 4.0.0**
- **Spring Data JPA** - Database ORM
- **PostgreSQL** - Database
- **Lombok** - Reduce boilerplate code
- **Gradle** - Build tool

## Prerequisites

Before you begin, ensure you have the following installed:

- [Java 17+](https://adoptium.net/) (JDK)
- [PostgreSQL 14+](https://www.postgresql.org/download/)
- [Gradle](https://gradle.org/install/) (or use the included Gradle wrapper)

## PostgreSQL Setup

### 1. Install PostgreSQL

**macOS (using Homebrew):**
```bash
brew install postgresql@14
brew services start postgresql@14
```

**Ubuntu/Debian:**
```bash
sudo apt update
sudo apt install postgresql postgresql-contrib
sudo systemctl start postgresql
sudo systemctl enable postgresql
```

**Windows:**
Download and run the installer from [PostgreSQL Downloads](https://www.postgresql.org/download/windows/)

### 2. Create the Database

Connect to PostgreSQL and create the required database:

```bash
# Connect to PostgreSQL as the postgres user
psql -U postgres
```

Once connected, run the following SQL commands:

```sql
-- Create the database
CREATE DATABASE effort_db;

-- (Optional) Create a dedicated user
CREATE USER effort_user WITH PASSWORD 'your_password';
GRANT ALL PRIVILEGES ON DATABASE effort_db TO effort_user;

-- Exit psql
\q
```

### 3. Verify Database Connection

```bash
psql -U postgres -d effort_db
```

If successful, you should see the `effort_db=#` prompt.

## Project Setup

### 1. Clone the Repository

```bash
git clone https://github.com/Sarthak-Raut/effort_estimate-backend.git
cd effort_estimate-backend
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties` to match your PostgreSQL setup:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/effort_db
spring.datasource.username=postgres
spring.datasource.password=your_password
```

| Property | Description |
|----------|-------------|
| `spring.datasource.url` | JDBC URL (change `localhost:5432` if your PostgreSQL runs elsewhere) |
| `spring.datasource.username` | PostgreSQL username |
| `spring.datasource.password` | PostgreSQL password |

### 3. Build the Project

```bash
# Using Gradle wrapper (recommended)
./gradlew build

# Or if Gradle is installed globally
gradle build
```

## Running the Application

### Development Mode

```bash
./gradlew bootRun
```

The server will start at `http://localhost:8080`

### Production Build

```bash
# Build the JAR
./gradlew build

# Run the JAR
java -jar build/libs/effort_estimate-backend-0.0.1-SNAPSHOT.jar
```

## API Endpoints

### Profile Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/profile` | Save a skill profile |

**POST /api/profile** - Create a new skill profile

Request Body:
```json
{
  "overallExperienceLevel": "Intermediate",
  "skillData": "{\"JavaScript\": \"3\", \"Python\": \"4\", \"Java\": \"3\"}"
}
```

Response (201 Created):
```json
{
  "id": 1,
  "overallExperienceLevel": "Intermediate",
  "skillData": "{\"JavaScript\": \"3\", \"Python\": \"4\", \"Java\": \"3\"}"
}
```

### Task Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/tasks` | Retrieve all tasks |

**GET /api/tasks** - Get all tasks

Response (200 OK):
```json
[
  {
    "id": 1,
    "title": "Implement REST API",
    "complexity": "Medium",
    "baseHours": "20h base",
    "category": "Backend Development",
    "technologies": "Node.js, Express.js, MongoDB"
  }
]
```

Response (204 No Content): Returned when no tasks exist.

## Data Models

### Profile
| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Auto-generated primary key |
| `overallExperienceLevel` | String | Experience level (e.g., "Beginner", "Intermediate", "Expert") |
| `skillData` | String (TEXT) | JSON string containing skill-level mappings |

### Task
| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Auto-generated primary key |
| `title` | String | Task title |
| `complexity` | String | Complexity level (e.g., "Low", "Medium", "High") |
| `baseHours` | String | Estimated base hours |
| `category` | String | Task category |
| `technologies` | String (TEXT) | Required technologies (comma-separated) |

## Troubleshooting

### Common Issues

**1. Database Connection Refused**
```
org.postgresql.util.PSQLException: Connection refused
```
- Ensure PostgreSQL is running: `brew services list` (macOS) or `sudo systemctl status postgresql` (Linux)
- Verify the port (default: 5432)

**2. Authentication Failed**
```
FATAL: password authentication failed for user "postgres"
```
- Double-check your username and password in `application.properties`
- Reset PostgreSQL password if needed:
  ```bash
  sudo -u postgres psql
  ALTER USER postgres PASSWORD 'new_password';
  ```

**3. Database Does Not Exist**
```
FATAL: database "effort_db" does not exist
```
- Create the database: `CREATE DATABASE effort_db;`

**4. Permission Denied**
- Grant privileges to your user:
  ```sql
  GRANT ALL PRIVILEGES ON DATABASE effort_db TO your_user;
  ```

## Testing the API

Using **curl**:

```bash
# Create a profile
curl -X POST http://localhost:8080/api/profile \
  -H "Content-Type: application/json" \
  -d '{"overallExperienceLevel": "Intermediate", "skillData": "{\"Java\": \"4\"}"}'

# Get all tasks
curl http://localhost:8080/api/tasks
```

Using **HTTPie**:

```bash
# Create a profile
http POST localhost:8080/api/profile overallExperienceLevel="Intermediate" skillData='{"Java": "4"}'

# Get all tasks
http localhost:8080/api/tasks
```

## License

This project is developed for educational purposes at Virginia Tech.

