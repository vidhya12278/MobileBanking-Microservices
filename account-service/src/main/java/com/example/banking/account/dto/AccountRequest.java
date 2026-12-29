
package com.example.banking.account.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record AccountRequest(

        @NotBlank
        String accountNumber,

        @NotBlank
        String customerName,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal openingBalance

) {
}
