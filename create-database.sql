-- Create database and setup schema for Participant Management System
-- Run this in PostgreSQL as superuser (postgres)

-- Create the database
CREATE DATABASE java_project;

-- Connect to the new database
\c java_project;

-- Create sequence for participant ID generation
CREATE SEQUENCE IF NOT EXISTS participant_seq START 101;

-- Create participants table
CREATE TABLE IF NOT EXISTS participants (
    id VARCHAR(10) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    theory_mark1 INTEGER NOT NULL CHECK (theory_mark1 >= 0 AND theory_mark1 <= 50),
    theory_mark2 INTEGER NOT NULL CHECK (theory_mark2 >= 0 AND theory_mark2 <= 50),
    practical_mark1 INTEGER NOT NULL CHECK (practical_mark1 >= 0 AND practical_mark1 <= 100),
    practical_mark2 INTEGER NOT NULL CHECK (practical_mark2 >= 0 AND practical_mark2 <= 100),
    sports_quota_present VARCHAR(3) NOT NULL CHECK (sports_quota_present IN ('Yes', 'No')),
    total INTEGER NOT NULL,
    result VARCHAR(10) NOT NULL CHECK (result IN ('PASS', 'FAIL')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_participants_name ON participants(name);
CREATE INDEX IF NOT EXISTS idx_participants_result ON participants(result);
CREATE INDEX IF NOT EXISTS idx_participants_sports_quota ON participants(sports_quota_present);

-- Display table structure
\d participants;

-- Display sequence info
\d participant_seq;

-- Show confirmation
SELECT 'Database java_project setup completed successfully!' as status;
