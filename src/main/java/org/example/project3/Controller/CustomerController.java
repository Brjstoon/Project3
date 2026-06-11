package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.CustomerDTOin;
import org.example.project3.Model.User;
import org.example.project3.Service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customer")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid CustomerDTOin customerDTOin){
        customerService.customerRegister(customerDTOin);
        return ResponseEntity.status(200).body(new ApiResponse("customer added successfully"));
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.status(200).body(customerService.getAll());
    }

    @GetMapping("/get")
    public ResponseEntity<?> get(@AuthenticationPrincipal User user){
        return ResponseEntity.status(200).body(customerService.get(user.getId()));
    }

    @PutMapping("/update/{customer_id}")
    public ResponseEntity<?> updateCustomer(@AuthenticationPrincipal User user, @RequestBody @Valid CustomerDTOin customerDTOin){
        customerService.updateCustomer(user.getId(), customerDTOin);
        return ResponseEntity.status(200).body(new ApiResponse("customer updated successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteCustomer(@AuthenticationPrincipal User user){
        customerService.deleteCustomer(user.getId());
        return ResponseEntity.status(200).body(new ApiResponse("customer deleted successfully"));
    }

}
