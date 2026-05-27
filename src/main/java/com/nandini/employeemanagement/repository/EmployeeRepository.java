package com.nandini.employeemanagement.repository;

import com.nandini.employeemanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link Employee} persistence operations.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
