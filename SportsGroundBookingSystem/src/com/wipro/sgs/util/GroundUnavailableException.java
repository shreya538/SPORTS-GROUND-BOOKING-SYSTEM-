package com.wipro.sgs.util;

public class GroundUnavailableException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public String toString() {
        return "GroundUnavailableException: Slot already booked.";
    }
}
