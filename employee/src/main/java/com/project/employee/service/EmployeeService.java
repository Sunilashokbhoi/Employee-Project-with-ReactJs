package com.project.employee.service;

import com.project.employee.entity.Employee;
import com.project.employee.repo.EmployeeRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepo employeeRepo;

    //adding employee record
    public Employee postEmployee(Employee employee){
        return employeeRepo.save(employee);
    }

    //getall employee data
    public List<Employee> getAllEmployee() {
        return employeeRepo.findAll();
    }
    public void deleteEmployee(Long id){
        if(!employeeRepo.existsById(id)){
            throw new EntityNotFoundException("Employee Id is Not Found "+id);
        }
        employeeRepo.deleteById(id);
    }
    //get employee by id
    public Employee getEmployeeById(Long id){
        return employeeRepo.findById(id).orElse(null);
    }

    //update the employee data
    public Employee updateEmployeeById(Long id,Employee employee){
        Optional<Employee> newEmployee = employeeRepo.findById(id);
        if(newEmployee.isPresent()){
            Employee existingEmployee = newEmployee.get();

            existingEmployee.setEmail(employee.getEmail());
            existingEmployee.setName(employee.getName());
            existingEmployee.setPhone(employee.getPhone());
            existingEmployee.setDepartment(employee.getDepartment());

            return employeeRepo.save(existingEmployee);
        }
        return null;
    }


}
