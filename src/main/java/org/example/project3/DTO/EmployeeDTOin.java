package org.example.project3.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeDTOin {

    @NotEmpty(message = "username cannot be null")
    @Size(min = 4, max = 10, message = "username must be between 4 and 10 characters")
    private String username;

    @NotEmpty(message = "password cannot be null")
    @Size(min = 6, message = "password must be aty least 6 characters")
    private String password;

    @NotEmpty(message = "name cannot be null")
    @Size(min = 2, max = 20, message = "name must be between 2 and 20 characters")
    private String name;

    @Email(message = "must be valid email")
    private String email;

    @NotEmpty(message = "position cannot be null")
    private String position;

    @NotNull(message = "salary cannot be null")
    @PositiveOrZero(message = "salary cannot be negative")
    private Double salary;


}
