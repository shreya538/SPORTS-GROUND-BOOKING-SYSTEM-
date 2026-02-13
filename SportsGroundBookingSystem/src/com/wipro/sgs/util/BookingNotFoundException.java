package com.wipro.sgs.util;

public class BookingNotFoundException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public String toString() {
        return "BookingNotFoundException: Booking ID not found.";
    }
}
