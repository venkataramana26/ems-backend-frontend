package net.goturi.ems_backend_frontend.repository;

import net.goturi.ems_backend_frontend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

}

