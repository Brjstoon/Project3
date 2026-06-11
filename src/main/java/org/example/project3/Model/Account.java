package org.example.project3.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(20)", unique = true)
    private String accountNumber;

    @Column(columnDefinition = "int")
    private Double balance;

    @Column(columnDefinition = "boolean")
    private Boolean isActive;


    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

}
