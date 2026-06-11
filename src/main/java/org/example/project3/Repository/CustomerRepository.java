package org.example.project3.Repository;

import org.example.project3.Model.Customer;
import org.example.project3.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {


    Customer findCustomerByUser(User user);
}
