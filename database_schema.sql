-- PostgreSQL Database Schema for Participant Management System

-- Create database (run this manually if needed)
-- CREATE DATABASE java_project;

-- Connect to the database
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

-- Create index for better performance
CREATE INDEX IF NOT EXISTS idx_participants_name ON participants(name);
CREATE INDEX IF NOT EXISTS idx_participants_result ON participants(result);
CREATE INDEX IF NOT EXISTS idx_participants_sports_quota ON participants(sports_quota_present);

-- Insert sample data for testing (optional)
-- INSERT INTO participants (id, name, theory_mark1, theory_mark2, practical_mark1, practical_mark2, sports_quota_present, total, result)
-- VALUES 
--     ('TE101', 'Test User', 30, 35, 40, 45, 'No', 75, 'PASS'),
--     ('ST102', 'Sample Student', 20, 25, 30, 35, 'Yes', 55, 'FAIL');

-- Display table structure
\d participants;

-- Display sequence info
\d participant_seq;
