package com.nandini.employeemanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nandini.employeemanagement.entity.Employee;
import com.nandini.employeemanagement.exception.EmployeeNotFoundException;
import com.nandini.employeemanagement.repository.EmployeeRepository;

/**
 * Default implementation of {@link EmployeeService}.
 */
@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	/**
	 * Creates the service with required dependencies (constructor injection).
	 *
	 * @param employeeRepository JPA repository for employees
	 */
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee createEmployee(Employee employee) {
		employee.setId(null);
		return employeeRepository.save(employee);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Employee getEmployeeById(Long id) {
		return employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException(id));
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		Employee existing = getEmployeeById(id);
		existing.setName(employee.getName());
		existing.setEmail(employee.getEmail());
		existing.setDepartment(employee.getDepartment());
		existing.setSalary(employee.getSalary());
		return employeeRepository.save(existing);
	}

	@Override
	public void deleteEmployee(Long id) {
		Employee existing = getEmployeeById(id);
		employeeRepository.delete(existing);
	}
}
