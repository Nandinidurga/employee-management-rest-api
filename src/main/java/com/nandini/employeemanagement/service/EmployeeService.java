package com.nandini.employeemanagement.service;

import java.util.List;

import com.nandini.employeemanagement.entity.Employee;

/**
 * Service contract for employee business operations.
 */
public interface EmployeeService {

	/**
	 * Persists a new employee.
	 *
	 * @param employee validated employee data (id must be null)
	 * @return the saved employee with generated id
	 */
	Employee createEmployee(Employee employee);

	/**
	 * Returns all employees.
	 *
	 * @return list of employees (may be empty)
	 */
	List<Employee> getAllEmployees();

	/**
	 * Returns a single employee by id.
	 *
	 * @param id employee primary key
	 * @return the employee
	 * @throws com.nandini.employeemanagement.exception.EmployeeNotFoundException if not found
	 */
	Employee getEmployeeById(Long id);

	/**
	 * Updates an existing employee.
	 *
	 * @param id      employee primary key
	 * @param employee validated updated fields (id in body is ignored)
	 * @return the updated employee
	 * @throws com.nandini.employeemanagement.exception.EmployeeNotFoundException if not found
	 */
	Employee updateEmployee(Long id, Employee employee);

	/**
	 * Deletes an employee by id.
	 *
	 * @param id employee primary key
	 * @throws com.nandini.employeemanagement.exception.EmployeeNotFoundException if not found
	 */
	void deleteEmployee(Long id);
}
