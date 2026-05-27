package com.nandini.employeemanagement.exception;

/**
 * Thrown when an employee with the given identifier does not exist.
 */
public class EmployeeNotFoundException extends RuntimeException {

	public EmployeeNotFoundException(Long id) {
		super("Employee not found with id: " + id);
	}

	public EmployeeNotFoundException(String message) {
		super(message);
	}
}
