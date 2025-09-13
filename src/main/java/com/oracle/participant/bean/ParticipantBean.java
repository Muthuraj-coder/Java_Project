package com.oracle.participant.bean;

/**
 * Bean class to store participant details such as marks, sports quota eligibility, 
 * total score, and result status.
 */
public class ParticipantBean {
    private String id;
    private String name;
    private String sportsQuotaPresent;
    private String result;
    private int theoryMark1;
    private int theoryMark2;
    private int practicalMark1;
    private int practicalMark2;
    private int total;

    // Default constructor
    public ParticipantBean() {}

    // Parameterized constructor
    public ParticipantBean(String name, int theoryMark1, int theoryMark2, 
                          int practicalMark1, int practicalMark2, String sportsQuotaPresent) {
        this.name = name;
        this.theoryMark1 = theoryMark1;
        this.theoryMark2 = theoryMark2;
        this.practicalMark1 = practicalMark1;
        this.practicalMark2 = practicalMark2;
        this.sportsQuotaPresent = sportsQuotaPresent;
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSportsQuotaPresent() {
        return sportsQuotaPresent;
    }

    public void setSportsQuotaPresent(String sportsQuotaPresent) {
        this.sportsQuotaPresent = sportsQuotaPresent;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public int getTheoryMark1() {
        return theoryMark1;
    }

    public void setTheoryMark1(int theoryMark1) {
        this.theoryMark1 = theoryMark1;
    }

    public int getTheoryMark2() {
        return theoryMark2;
    }

    public void setTheoryMark2(int theoryMark2) {
        this.theoryMark2 = theoryMark2;
    }

    public int getPracticalMark1() {
        return practicalMark1;
    }

    public void setPracticalMark1(int practicalMark1) {
        this.practicalMark1 = practicalMark1;
    }

    public int getPracticalMark2() {
        return practicalMark2;
    }

    public void setPracticalMark2(int practicalMark2) {
        this.practicalMark2 = practicalMark2;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "ParticipantBean{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", sportsQuotaPresent='" + sportsQuotaPresent + '\'' +
                ", result='" + result + '\'' +
                ", theoryMark1=" + theoryMark1 +
                ", theoryMark2=" + theoryMark2 +
                ", practicalMark1=" + practicalMark1 +
                ", practicalMark2=" + practicalMark2 +
                ", total=" + total +
                '}';
    }
}
