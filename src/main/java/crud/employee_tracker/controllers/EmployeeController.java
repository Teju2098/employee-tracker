package crud.employee_tracker.controllers;

import crud.employee_tracker.dtos.EmployeeRequest;
import crud.employee_tracker.dtos.EmployeeResponse;
import crud.employee_tracker.models.Employee;
import crud.employee_tracker.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/employee/addNew")
    public ResponseEntity<EmployeeResponse> addEmployee(@Valid @RequestBody EmployeeRequest employee) {
        EmployeeResponse responce = employeeService.addEmployee(employee);
        return new ResponseEntity<>(responce, HttpStatus.CREATED);
        //employeeService.addEmployee(employee);
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return employeeService.findAll();
    }

    @PutMapping("/employee/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id , @Valid @RequestBody EmployeeRequest employee) {
        EmployeeResponse response = employeeService.updateEmployee(id,employee);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.softDeleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
