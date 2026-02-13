package com.wipro.sgs.entity;

public class Ground {

    private String groundId;
    private String groundName;
    private String sportType;
    private double hourlyRate;

    public Ground(String groundId, String groundName, String sportType, double hourlyRate) {
        this.groundId = groundId;
        this.groundName = groundName;
        this.sportType = sportType;
        this.hourlyRate = hourlyRate;
    }

    public String getGroundId() {
        return groundId;
    }

    public String getGroundName() {
        return groundName;
    }

    public String getSportType() {
        return sportType;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}
