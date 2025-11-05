package net.goturi.ems_backend_frontend.mapper;

import net.goturi.ems_backend_frontend.dto.EmployeeDto;
import net.goturi.ems_backend_frontend.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto mapToEmployeeDto(Employee employee){
       return new EmployeeDto(employee.getId(),
                              employee.getFirstName(),
                              employee.getLastName(),
                              employee.getEmail()
       );
    }
    public static Employee mapToEmployee(EmployeeDto employeeDto){
        return new Employee(employeeDto.getId(),
                            employeeDto.getFirstName(),
                            employeeDto.getLastName(),
                            employeeDto.getEmail()
        );
    }
}
