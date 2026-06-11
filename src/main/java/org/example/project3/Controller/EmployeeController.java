package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.EmployeeDTOin;
import org.example.project3.Model.User;
import org.example.project3.Service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid EmployeeDTOin employeeDTOin){
        employeeService.employeeRegister(employeeDTOin);
        return ResponseEntity.status(200).body(new ApiResponse("added"));
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(employeeService.getAll());
    }

    @GetMapping("/get")
    public ResponseEntity<?> get(@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(employeeService.get(user.getId()));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateEmployee(@AuthenticationPrincipal User user, @RequestBody @Valid EmployeeDTOin employeeDTOin) {
        employeeService.updateEmployee(user.getId(), employeeDTOin);
        return ResponseEntity.status(200).body(new ApiResponse("employee updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteEmployee(@AuthenticationPrincipal User user) {
        employeeService.deleteEmployee(user.getId());
        return ResponseEntity.status(200).body(new ApiResponse("employee deleted successfully"));
    }
}
