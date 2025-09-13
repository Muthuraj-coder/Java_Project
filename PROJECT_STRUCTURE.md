# Participant Management System - Project Structure

## Overview
Complete participant management system for technical fests with Java backend, PostgreSQL database, and modern web frontend.

## Directory Structure
```
ParticipantSystem/
├── src/main/java/com/oracle/participant/
│   ├── bean/
│   │   └── ParticipantBean.java          # Data storage class
│   ├── util/
│   │   └── InvalidInputException.java    # Custom exception handling
│   ├── dao/
│   │   └── ParticipantDAO.java          # Database operations & JDBC
│   └── service/
│       ├── Administrator.java           # Business logic & validation
│       └── ParticipantProcessor.java    # Java bridge processor
├── frontend/
│   ├── index.html                       # Modern web interface
│   ├── script.js                        # Frontend JavaScript
│   └── styles.css                       # Responsive CSS styling
├── pom.xml                              # Maven configuration
├── package.json                         # Node.js dependencies
├── server.js                            # Express.js web server
├── java-bridge.js                       # Java-Node.js communication
├── database_schema.sql                  # PostgreSQL schema
├── run-final.bat                        # Main application launcher
├── setup-database.bat                   # Database setup script
└── README.md                            # Documentation
```

## Key Components

### Java Backend Classes
1. **ParticipantBean** - Data storage with getters/setters
2. **InvalidInputException** - Custom validation exception
3. **ParticipantDAO** - Database operations and ID generation
4. **Administrator** - Business logic and validation
5. **ParticipantProcessor** - Bridge communication handler

### Web Frontend
- **Modern UI** - Bootstrap-inspired responsive design
- **Real-time validation** - Client-side form validation
- **AJAX communication** - Seamless API integration
- **Test cases** - Built-in test case buttons

### Database
- **PostgreSQL** - Production-ready database
- **Sequence-based IDs** - Automatic ID generation
- **Constraints** - Data integrity validation
- **Indexes** - Performance optimization

## Business Rules

### Validation
- Name: Minimum 2 characters
- Theory marks: 0-50 each (two marks)
- Practical marks: 0-100 each (two marks)
- Sports quota: "Yes" or "No"

### Scoring
- Total = (Theory1 + Theory2)/2 + (Practical1 + Practical2)/2
- Sports quota "Yes": Pass ≥ 70
- Sports quota "No": Pass ≥ 75

### ID Generation
- Format: Last 2 letters + sequence number
- Example: "Veena" → "NA101"

## API Endpoints
- `POST /api/participant/add` - Register new participant
- `GET /api/participants` - Get all participants
- `GET /api/participant/:id` - Get participant by ID
- `GET /api/test-connection` - Test database connection
- `GET /health` - System health check

## Setup Instructions

1. **Database Setup**
   ```bash
   setup-database.bat
   ```

2. **Run Application**
   ```bash
   run-final.bat
   ```

3. **Access System**
   - Web Interface: http://localhost:3000
   - API: http://localhost:3000/api/*

## Test Cases Included

1. **Veena** - Theory: 30,20 | Practical: 40,60 | Sports: No → Expected: PASS
2. **Invalid Input** - Empty name → Expected: "Invalid Data in Input"
3. **Arjun** - Theory: 35,40 | Practical: 55,60 | Sports: Yes → Expected: PASS

## Technologies Used
- **Backend**: Java 11, JDBC, PostgreSQL
- **Frontend**: HTML5, CSS3, JavaScript ES6+
- **Server**: Node.js, Express.js
- **Build**: Maven, npm
- **Database**: PostgreSQL 12+
