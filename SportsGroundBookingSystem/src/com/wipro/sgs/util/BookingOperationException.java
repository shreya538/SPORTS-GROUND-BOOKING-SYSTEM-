package com.wipro.sgs.util;

public class BookingOperationException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public String toString() {
        return "BookingOperationException: Invalid booking operation.";
    }
}
