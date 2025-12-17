package crud.employee_tracker.services;

import crud.employee_tracker.dtos.EmployeeRequest;
import crud.employee_tracker.dtos.EmployeeResponse;
import crud.employee_tracker.models.Employee;
import crud.employee_tracker.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeResponse addEmployee(EmployeeRequest request) {

        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Employee with email already exists");
        }


        Employee employee = new Employee();
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPosition(request.getPosition());
        employee.setDateJoined(request.getDateJoined());

        Employee savedEmployee = employeeRepository.save(employee);

        return mapToResponse(savedEmployee);

        //  employeeRepository.save(employee);
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        EmployeeResponse response = new EmployeeResponse();
        response.setId(employee.getId());
        response.setFirstName(employee.getFirstName());
        response.setLastName(employee.getLastName());
        response.setEmail(employee.getEmail());
        response.setPosition(employee.getPosition());
        response.setDateJoined(employee.getDateJoined());
        response.setActive(employee.isActive());
        return response;
    }

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public EmployeeResponse updateEmployee(Long id , EmployeeRequest request) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setPosition(request.getPosition());
        employee.setDateJoined(request.getDateJoined());
        Employee updatedEmployee = employeeRepository.save(employee);
        return mapToResponse(updatedEmployee);
    }

    public void softDeleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        if(!employee.isActive()) {
            throw new IllegalStateException("Employee is not active");
        }
        employee.setActive(false);
        employeeRepository.save(employee);
    }
}
