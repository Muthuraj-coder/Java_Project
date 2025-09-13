package com.oracle.participant.service;

import com.oracle.participant.bean.ParticipantBean;
import com.oracle.participant.dao.ParticipantDAO;
import com.oracle.participant.util.InvalidInputException;

/**
 * Validates input data (marks, name, sports quota).
 * Calculates average marks and determines result based on sports quota rule.
 * Sets total and result in bean, inserts data using DAO, and returns status.
 */
public class Administrator {
    private ParticipantDAO participantDAO;

    public Administrator() {
        this.participantDAO = new ParticipantDAO();
    }

    /**
     * Adds a participant after validation and calculation
     */
    public String addParticipant(ParticipantBean bean) {
        try {
            // Validate input data
            validateParticipant(bean);
            
            // Calculate total marks
            int theoryAvg = (bean.getTheoryMark1() + bean.getTheoryMark2()) / 2;
            int practicalAvg = (bean.getPracticalMark1() + bean.getPracticalMark2()) / 2;
            int total = theoryAvg + practicalAvg;
            bean.setTotal(total);
            
            // Determine result based on sports quota
            String result;
            if ("Yes".equalsIgnoreCase(bean.getSportsQuotaPresent())) {
                result = total >= 70 ? "PASS" : "FAIL";
            } else {
                result = total >= 75 ? "PASS" : "FAIL";
            }
            bean.setResult(result);
            
            // Generate ID
            String id = participantDAO.generateId(bean.getName());
            bean.setId(id);
            
            // Insert into database
            String dbResult = participantDAO.createParticipant(bean);
            
            if ("SUCCESS".equals(dbResult)) {
                return bean.getId() + ":" + bean.getResult();
            } else {
                return "FAIL";
            }
            
        } catch (InvalidInputException e) {
            return "Invalid Data in Input";
        } catch (Exception e) {
            System.err.println("Error adding participant: " + e.getMessage());
            return "FAIL";
        }
    }

    /**
     * Validates participant data
     */
    private void validateParticipant(ParticipantBean bean) throws InvalidInputException {
        // Validate name
        if (bean.getName() == null || bean.getName().trim().length() < 2) {
            throw new InvalidInputException("Name must be at least 2 characters long");
        }
        
        // Validate theory marks (0-50 each)
        if (bean.getTheoryMark1() < 0 || bean.getTheoryMark1() > 50) {
            throw new InvalidInputException("Theory Mark 1 must be between 0 and 50");
        }
        if (bean.getTheoryMark2() < 0 || bean.getTheoryMark2() > 50) {
            throw new InvalidInputException("Theory Mark 2 must be between 0 and 50");
        }
        
        // Validate practical marks (0-100 each)
        if (bean.getPracticalMark1() < 0 || bean.getPracticalMark1() > 100) {
            throw new InvalidInputException("Practical Mark 1 must be between 0 and 100");
        }
        if (bean.getPracticalMark2() < 0 || bean.getPracticalMark2() > 100) {
            throw new InvalidInputException("Practical Mark 2 must be between 0 and 100");
        }
        
        // Validate sports quota
        if (bean.getSportsQuotaPresent() == null || 
            (!bean.getSportsQuotaPresent().equalsIgnoreCase("Yes") && 
             !bean.getSportsQuotaPresent().equalsIgnoreCase("No"))) {
            throw new InvalidInputException("Sports quota must be 'Yes' or 'No'");
        }
    }

    /**
     * Main method for testing
     */
    public static void main(String[] args) {
        Administrator admin = new Administrator();
        
        // Initialize database
        admin.participantDAO.initializeDatabase();
        
        // Test database connection
        if (!admin.participantDAO.testConnection()) {
            System.err.println("Failed to connect to database. Please ensure PostgreSQL is running.");
            return;
        }
        
        System.out.println("=== Participant Management System ===");
        System.out.println("Database connection successful!");
        
        // Test Case 1: Veena (should FAIL)
        System.out.println("\n--- Test Case 1: Veena ---");
        ParticipantBean veena = new ParticipantBean("Veena", 30, 20, 40, 60, "No");
        String result1 = admin.addParticipant(veena);
        System.out.println("Result: " + result1);
        System.out.println("Expected: NA101:FAIL (or similar ID with FAIL)");
        
        // Test Case 2: Invalid input (empty name)
        System.out.println("\n--- Test Case 2: Invalid Input ---");
        ParticipantBean invalid = new ParticipantBean("", 30, 20, 40, 60, "Yes");
        String result2 = admin.addParticipant(invalid);
        System.out.println("Result: " + result2);
        System.out.println("Expected: Invalid Data in Input");
        
        // Test Case 3: Arjun (should PASS)
        System.out.println("\n--- Test Case 3: Arjun ---");
        ParticipantBean arjun = new ParticipantBean("Arjun", 35, 40, 55, 60, "Yes");
        String result3 = admin.addParticipant(arjun);
        System.out.println("Result: " + result3);
        System.out.println("Expected: UN104:PASS (or similar ID with PASS)");
        
        // Additional test cases
        System.out.println("\n--- Additional Test Cases ---");
        
        // Test Case 4: Sports quota with exactly 70 marks
        ParticipantBean test4 = new ParticipantBean("John", 25, 25, 10, 10, "Yes");
        String result4 = admin.addParticipant(test4);
        System.out.println("John (Sports quota, total=70): " + result4);
        
        // Test Case 5: No sports quota with exactly 75 marks
        ParticipantBean test5 = new ParticipantBean("Alice", 25, 25, 12, 13, "No");
        String result5 = admin.addParticipant(test5);
        System.out.println("Alice (No sports quota, total=75): " + result5);
        
        System.out.println("\n=== Testing Complete ===");
    }
}
