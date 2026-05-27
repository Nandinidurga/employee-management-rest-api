package com.nandini.employeemanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nandini.employeemanagement.entity.Employee;
import com.nandini.employeemanagement.service.EmployeeService;

import jakarta.validation.Valid;

/**
 * REST controller exposing employee CRUD endpoints under {@code /employees}.
 */
@RestController
@RequestMapping("/employees")
@Validated
public class EmployeeController {

	private final EmployeeService employeeService;

	/**
	 * Creates the controller with required dependencies (constructor injection).
	 *
	 * @param employeeService business logic for employees
	 */
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	/**
	 * Creates a new employee.
	 *
	 * @param employee validated request body
	 * @return 201 Created with the persisted employee
	 */
	@PostMapping
	public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
		Employee created = employeeService.createEmployee(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	/**
	 * Returns all employees.
	 *
	 * @return 200 OK with employee list
	 */
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployees() {
		return ResponseEntity.ok(employeeService.getAllEmployees());
	}

	/**
	 * Returns one employee by id.
	 *
	 * @param id employee primary key
	 * @return 200 OK with the employee
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
		return ResponseEntity.ok(employeeService.getEmployeeById(id));
	}

	/**
	 * Updates an existing employee.
	 *
	 * @param id       employee primary key
	 * @param employee validated request body
	 * @return 200 OK with the updated employee
	 */
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(
			@PathVariable Long id,
			@Valid @RequestBody Employee employee) {
		return ResponseEntity.ok(employeeService.updateEmployee(id, employee));
	}

	/**
	 * Deletes an employee by id.
	 *
	 * @param id employee primary key
	 * @return 204 No Content
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
		employeeService.deleteEmployee(id);
		return ResponseEntity.noContent().build();
	}
}
