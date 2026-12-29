
package com.example.banking.notification.event;

import java.math.BigDecimal;

public record TransferEvent(

        Long transactionId,

        String fromAccount,

        String toAccount,

        BigDecimal amount,

        String status

) {
}
