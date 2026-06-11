package org.example.project3.DTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class AccountDTOin {

    @NotEmpty(message = "accountNumber cannot be null")
    @Pattern(regexp = "^\\d{4}-\\d{4}-\\d{4}-\\d{4}$")
    private String accountNumber;

    @NotNull(message = "balance cannot be null")
    @PositiveOrZero(message = "balance cannot be negative")
    private Double balance;


}
