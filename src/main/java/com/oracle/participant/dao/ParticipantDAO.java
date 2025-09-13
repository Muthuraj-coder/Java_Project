package com.oracle.participant.dao;

import com.oracle.participant.bean.ParticipantBean;
import java.sql.*;

/**
 * Generates participant ID based on the last two letters of the name and a sequence.
 * Inserts participant data into the database. Returns "SUCCESS" or "FAIL".
 */
public class ParticipantDAO {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/java_project";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "root";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found: " + e.getMessage());
        }
    }

    /**
     * Generates participant ID based on the last two letters of the name and a sequence number
     */
    public String generateId(String studentName) {
        if (studentName == null || studentName.length() < 2) {
            return null;
        }
        
        String lastTwoLetters = studentName.substring(studentName.length() - 2).toUpperCase();
        int seqNumber = generateSeqNumber();
        return lastTwoLetters + String.format("%03d", seqNumber);
    }

    /**
     * Generates sequence number from database
     */
    public int generateSeqNumber() {
        String sql = "SELECT NEXTVAL('participant_seq')";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error generating sequence number: " + e.getMessage());
        }
        
        return 1; // Default fallback
    }

    /**
     * Creates participant record in database
     */
    public String createParticipant(ParticipantBean bean) {
        String sql = "INSERT INTO participants (id, name, theory_mark1, theory_mark2, " +
                    "practical_mark1, practical_mark2, sports_quota_present, total, result) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, bean.getId());
            pstmt.setString(2, bean.getName());
            pstmt.setInt(3, bean.getTheoryMark1());
            pstmt.setInt(4, bean.getTheoryMark2());
            pstmt.setInt(5, bean.getPracticalMark1());
            pstmt.setInt(6, bean.getPracticalMark2());
            pstmt.setString(7, bean.getSportsQuotaPresent());
            pstmt.setInt(8, bean.getTotal());
            pstmt.setString(9, bean.getResult());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0 ? "SUCCESS" : "FAIL";
            
        } catch (SQLException e) {
            System.err.println("Error creating participant: " + e.getMessage());
            return "FAIL";
        }
    }

    /**
     * Initialize database tables if they don't exist
     */
    public void initializeDatabase() {
        String createSequenceSQL = "CREATE SEQUENCE IF NOT EXISTS participant_seq START 101";
        String createTableSQL = "CREATE TABLE IF NOT EXISTS participants (" +
                "id VARCHAR(10) PRIMARY KEY, " +
                "name VARCHAR(100) NOT NULL, " +
                "theory_mark1 INTEGER NOT NULL, " +
                "theory_mark2 INTEGER NOT NULL, " +
                "practical_mark1 INTEGER NOT NULL, " +
                "practical_mark2 INTEGER NOT NULL, " +
                "sports_quota_present VARCHAR(3) NOT NULL, " +
                "total INTEGER NOT NULL, " +
                "result VARCHAR(10) NOT NULL, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate(createSequenceSQL);
            stmt.executeUpdate(createTableSQL);
            System.out.println("Database initialized successfully");
            
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }

    /**
     * Test database connection
     */
    public boolean testConnection() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return false;
        }
    }
}
