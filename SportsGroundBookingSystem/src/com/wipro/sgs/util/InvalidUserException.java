package com.wipro.sgs.util;

public class InvalidUserException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public String toString() {
        return "InvalidUserException: User not found.";
    }
}
