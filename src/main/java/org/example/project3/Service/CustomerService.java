package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.CustomerDTOin;
import org.example.project3.Model.Customer;
import org.example.project3.Model.User;
import org.example.project3.Repository.AuthRepository;
import org.example.project3.Repository.CustomerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AuthRepository authRepository;

    public void customerRegister(CustomerDTOin customerDTOin){
        User user = new User();
        Customer customer = new Customer();
        user.setRole("CUSTOMER");

        user.setUsername(customerDTOin.getUsername());
        String hashedPassword = new BCryptPasswordEncoder().encode(customerDTOin.getPassword());
        user.setPassword(hashedPassword);
        user.setName(customerDTOin.getName());
        user.setEmail(customerDTOin.getEmail());
        authRepository.save(user);

        customer.setPhoneNumber(customerDTOin.getPhoneNumber());
        customer.setUser(user);

        customerRepository.save(customer);
    }

    public List<Customer> getAll(){
        return customerRepository.findAll();
    }

    public Customer get(Integer user_id){
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer==null){
            throw new ApiException("customer not found");
        }
        return customer;
    }

    public void updateCustomer(Integer user_id, CustomerDTOin customerDTOin){
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer==null){
            throw new ApiException("customer not found");
        }
        user.setUsername(customerDTOin.getUsername());
        user.setPassword(new BCryptPasswordEncoder().encode(customerDTOin.getPassword()));
        user.setName(customerDTOin.getName());
        user.setEmail(customerDTOin.getEmail());

        customer.setPhoneNumber(customerDTOin.getPhoneNumber());

        authRepository.save(user);
        customerRepository.save(customer);
    }


    public void deleteCustomer(Integer user_id){
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer==null){
            throw new ApiException("customer not found");
        }
        customerRepository.delete(customer);
        authRepository.delete(user);
    }

}
