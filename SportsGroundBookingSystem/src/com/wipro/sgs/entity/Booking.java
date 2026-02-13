package com.wipro.sgs.entity;

public class Booking {

    private String bookingId;
    private String userId;
    private String groundId;
    private String date;
    private String timeSlot;
    private double totalFare;

    public Booking(String bookingId, String userId, String groundId,
                   String date, String timeSlot, double totalFare) {

        this.bookingId = bookingId;
        this.userId = userId;
        this.groundId = groundId;
        this.date = date;
        this.timeSlot = timeSlot;
        this.totalFare = totalFare;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getUserId() {
        return userId;
    }

    public String getGroundId() {
        return groundId;
    }

    public String getDate() {
        return date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public double getTotalFare() {
        return totalFare;
    }
}
