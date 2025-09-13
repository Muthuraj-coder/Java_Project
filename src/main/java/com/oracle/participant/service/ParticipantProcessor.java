package com.oracle.participant.service;

import com.oracle.participant.bean.ParticipantBean;
import com.oracle.participant.dao.ParticipantDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Processor class for handling Java bridge communication
 */
public class ParticipantProcessor {
    private static Administrator admin = new Administrator();
    private static ParticipantDAO dao = new ParticipantDAO();

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No operation specified");
            return;
        }

        String operation = args[0];

        try {
            switch (operation) {
                case "add":
                    if (args.length >= 7) {
                        addParticipant(args[1], args[2], args[3], args[4], args[5], args[6]);
                    } else {
                        System.out.println("Invalid Data in Input");
                    }
                    break;
                case "getAll":
                    getAllParticipants();
                    break;
                case "getById":
                    if (args.length >= 2) {
                        getParticipantById(args[1]);
                    } else {
                        System.out.println("{}");
                    }
                    break;
                case "testConnection":
                    testConnection();
                    break;
                default:
                    System.out.println("Unknown operation");
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.out.println("FAIL");
        }
    }

    private static void addParticipant(String name, String theory1, String theory2, 
                                     String practical1, String practical2, String sportsQuota) {
        try {
            ParticipantBean bean = new ParticipantBean();
            bean.setName(name);
            bean.setTheoryMark1(Integer.parseInt(theory1));
            bean.setTheoryMark2(Integer.parseInt(theory2));
            bean.setPracticalMark1(Integer.parseInt(practical1));
            bean.setPracticalMark2(Integer.parseInt(practical2));
            bean.setSportsQuotaPresent(sportsQuota);

            String result = admin.addParticipant(bean);
            System.out.println(result);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Data in Input");
        } catch (Exception e) {
            System.out.println("FAIL");
        }
    }

    private static void getAllParticipants() {
        try {
            List<ParticipantBean> participants = fetchAllParticipants();
            String json = convertParticipantsToJson(participants);
            System.out.println(json);
        } catch (Exception e) {
            System.out.println("[]");
        }
    }

    private static void getParticipantById(String id) {
        try {
            ParticipantBean participant = fetchParticipantById(id);
            if (participant != null) {
                String json = convertParticipantToJson(participant);
                System.out.println(json);
            } else {
                System.out.println("{}");
            }
        } catch (Exception e) {
            System.out.println("{}");
        }
    }

    private static void testConnection() {
        boolean connected = dao.testConnection();
        System.out.println(connected);
    }

    private static List<ParticipantBean> fetchAllParticipants() {
        List<ParticipantBean> participants = new ArrayList<>();
        String sql = "SELECT * FROM participants ORDER BY created_at DESC";
        
        try (Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/java_project", "postgres", "root");
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                ParticipantBean bean = new ParticipantBean();
                bean.setId(rs.getString("id"));
                bean.setName(rs.getString("name"));
                bean.setTheoryMark1(rs.getInt("theory_mark1"));
                bean.setTheoryMark2(rs.getInt("theory_mark2"));
                bean.setPracticalMark1(rs.getInt("practical_mark1"));
                bean.setPracticalMark2(rs.getInt("practical_mark2"));
                bean.setSportsQuotaPresent(rs.getString("sports_quota_present"));
                bean.setTotal(rs.getInt("total"));
                bean.setResult(rs.getString("result"));
                participants.add(bean);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching participants: " + e.getMessage());
        }
        
        return participants;
    }

    private static ParticipantBean fetchParticipantById(String id) {
        String sql = "SELECT * FROM participants WHERE id = ?";
        
        try (Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/java_project", "postgres", "root");
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    ParticipantBean bean = new ParticipantBean();
                    bean.setId(rs.getString("id"));
                    bean.setName(rs.getString("name"));
                    bean.setTheoryMark1(rs.getInt("theory_mark1"));
                    bean.setTheoryMark2(rs.getInt("theory_mark2"));
                    bean.setPracticalMark1(rs.getInt("practical_mark1"));
                    bean.setPracticalMark2(rs.getInt("practical_mark2"));
                    bean.setSportsQuotaPresent(rs.getString("sports_quota_present"));
                    bean.setTotal(rs.getInt("total"));
                    bean.setResult(rs.getString("result"));
                    return bean;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching participant: " + e.getMessage());
        }
        
        return null;
    }

    // Simple JSON conversion methods (without external libraries)
    private static String convertParticipantsToJson(List<ParticipantBean> participants) {
        if (participants == null || participants.isEmpty()) {
            return "[]";
        }
        
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < participants.size(); i++) {
            if (i > 0) json.append(",");
            json.append(convertParticipantToJson(participants.get(i)));
        }
        json.append("]");
        return json.toString();
    }
    
    private static String convertParticipantToJson(ParticipantBean participant) {
        if (participant == null) {
            return "{}";
        }
        
        return String.format(
            "{\"id\":\"%s\",\"name\":\"%s\",\"theoryMark1\":%d,\"theoryMark2\":%d," +
            "\"practicalMark1\":%d,\"practicalMark2\":%d,\"sportsQuotaPresent\":\"%s\"," +
            "\"total\":%d,\"result\":\"%s\"}",
            escapeJson(participant.getId()),
            escapeJson(participant.getName()),
            participant.getTheoryMark1(),
            participant.getTheoryMark2(),
            participant.getPracticalMark1(),
            participant.getPracticalMark2(),
            escapeJson(participant.getSportsQuotaPresent()),
            participant.getTotal(),
            escapeJson(participant.getResult())
        );
    }
    
    private static String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}
