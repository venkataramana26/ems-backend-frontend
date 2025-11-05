package net.goturi.ems_backend_frontend.service.impl;

import net.goturi.ems_backend_frontend.dto.EmployeeDto;
import net.goturi.ems_backend_frontend.entity.Employee;
import net.goturi.ems_backend_frontend.exception.ResourceNotFoundException;
import net.goturi.ems_backend_frontend.mapper.EmployeeMapper;
import net.goturi.ems_backend_frontend.repository.EmployeeRepository;
import net.goturi.ems_backend_frontend.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = repository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = repository.findById(employeeId).orElseThrow(
                                ()-> new ResourceNotFoundException("Employee id not found"));
        return EmployeeMapper.mapToEmployeeDto(employee);


    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
       List<Employee> list =  repository.findAll();
        return list.stream().map((employee)->EmployeeMapper.mapToEmployeeDto(employee))
                .collect(Collectors.toList());
    }

}
