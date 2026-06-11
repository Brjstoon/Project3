package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.CustomerDTOin;
import org.example.project3.DTO.EmployeeDTOin;
import org.example.project3.Model.Customer;
import org.example.project3.Model.Employee;
import org.example.project3.Model.User;
import org.example.project3.Repository.AuthRepository;
import org.example.project3.Repository.EmployeeRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AuthRepository authRepository;

    public void employeeRegister(EmployeeDTOin employeeDTOin) {
        User user = new User();
        Employee employee = new Employee();
        user.setRole("EMPLOYEE");

        user.setUsername(employeeDTOin.getUsername());
        String hashedPassword = new BCryptPasswordEncoder().encode(employeeDTOin.getPassword());
        user.setPassword(hashedPassword);
        user.setName(employeeDTOin.getName());
        user.setEmail(employeeDTOin.getEmail());
        authRepository.save(user);

        employee.setPosition(employeeDTOin.getPosition());
        employee.setSalary(employeeDTOin.getSalary());
        employee.setUser(user);

        employeeRepository.save(employee);
    }

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee get(Integer user_id) {
        User user = authRepository.findUserById(user_id);
        Employee employee = employeeRepository.findEmployeeByUser(user);
        if (employee == null) {
            throw new ApiException("employee not found");
        }
        return employee;
    }

    public void updateEmployee(Integer user_id, EmployeeDTOin employeeDTOin) {
        User user = authRepository.findUserById(user_id);
        Employee employee = employeeRepository.findEmployeeByUser(user);
        if (employee == null) {
            throw new ApiException("employee not found");
        }

        user.setUsername(employeeDTOin.getUsername());
        user.setPassword(new BCryptPasswordEncoder().encode(employeeDTOin.getPassword()));
        user.setName(employeeDTOin.getName());
        user.setEmail(employeeDTOin.getEmail());

        employee.setPosition(employeeDTOin.getPosition());
        employee.setSalary(employeeDTOin.getSalary());

        authRepository.save(user);
        employeeRepository.save(employee);
    }

    public void deleteEmployee(Integer user_id) {
        User user = authRepository.findUserById(user_id);
        Employee employee = employeeRepository.findEmployeeByUser(user);
        if (employee == null) {
            throw new ApiException("employee not found");
        }
        employeeRepository.delete(employee);
        authRepository.delete(user);
    }

}
