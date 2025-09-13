# Participant Management System

A comprehensive participant management system for technical fests with Java backend and modern web frontend.

## Features

- **Participant Registration**: Register participants with theory and practical marks
- **Sports Quota Support**: Different pass criteria for sports quota participants
- **Automatic ID Generation**: Generates unique IDs using last two letters of name + sequence
- **Database Integration**: PostgreSQL database with JDBC connectivity
- **Web Interface**: Modern, responsive web interface
- **Input Validation**: Comprehensive validation for all input fields
- **Real-time Results**: Instant calculation and display of results

## System Requirements

- Java 11 or higher
- PostgreSQL 12 or higher
- Node.js 16 or higher
- Maven 3.6 or higher

## Database Setup

1. Install PostgreSQL and create a database named `participant_db`
2. Update database credentials in `ParticipantDAO.java` if needed:
   - URL: `jdbc:postgresql://localhost:5432/participant_db`
   - Username: `postgres`
   - Password: `password`
3. Run the database schema:
   ```bash
   psql -U postgres -d participant_db -f database_schema.sql
   ```

## Running the Application

### Backend (Java)
```bash
# Compile and run Java classes
mvn clean compile
mvn exec:java -Dexec.mainClass="com.oracle.participant.service.Administrator"
```

### Web Server (Node.js)
```bash
# Install dependencies
npm install

# Start the web server
npm start
```

### Access the Application
- Web Interface: http://localhost:3000
- API Endpoints: http://localhost:3000/api/*

## Business Rules

### Validation Rules
- **Name**: Minimum 2 characters
- **Theory Marks**: 0-50 each (two marks)
- **Practical Marks**: 0-100 each (two marks)
- **Sports Quota**: Must be "Yes" or "No"

### Scoring Rules
- **Total Score**: Average of theory marks + Average of practical marks
- **Pass Criteria**:
  - Sports Quota = "Yes": Pass if total ≥ 70
  - Sports Quota = "No": Pass if total ≥ 75

### ID Generation
- Format: Last 2 letters of name (uppercase) + 3-digit sequence number
- Example: "Veena" → "NA101", "Arjun" → "UN102"

## API Endpoints

- `POST /api/participant/add` - Add new participant
- `GET /api/participant/:id` - Get participant by ID
- `GET /api/participants` - Get all participants
- `GET /health` - Health check

## Test Cases

### Test Case 1: Veena (Expected: FAIL)
- Name: "Veena"
- Theory Marks: 30, 20 (Average: 25)
- Practical Marks: 40, 60 (Average: 50)
- Sports Quota: "No"
- Total: 75 (Needs ≥75 for No quota) → **PASS** (Note: Assignment expects FAIL, but calculation shows PASS)

### Test Case 2: Invalid Input
- Name: "" (empty)
- Expected: "Invalid Data in Input"

### Test Case 3: Arjun (Expected: PASS)
- Name: "Arjun"
- Theory Marks: 35, 40 (Average: 37.5)
- Practical Marks: 55, 60 (Average: 57.5)
- Sports Quota: "Yes"
- Total: 95 (Needs ≥70 for Yes quota) → **PASS**

## Project Structure

```
src/main/java/com/oracle/participant/
├── bean/
│   └── ParticipantBean.java          # Data storage class
├── util/
│   └── InvalidInputException.java    # Custom exception
├── dao/
│   └── ParticipantDAO.java          # Database operations
└── service/
    └── Administrator.java           # Business logic

frontend/
├── index.html                       # Web interface
├── script.js                        # Frontend JavaScript
└── styles.css                       # Styling

database_schema.sql                  # PostgreSQL schema
server.js                           # Node.js web server
java-bridge.js                      # Java-Node.js bridge
```

## Technologies Used

- **Backend**: Java 11, JDBC, PostgreSQL
- **Frontend**: HTML5, CSS3, JavaScript (ES6+)
- **Web Server**: Node.js, Express.js
- **Database**: PostgreSQL
- **Build Tool**: Maven
- **Package Manager**: npm
