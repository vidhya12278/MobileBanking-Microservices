
package com.example.banking.transaction.service;

import com.example.banking.transaction.client.AccountClient;
import com.example.banking.transaction.dto.TransferRequest;
import com.example.banking.transaction.entity.BankTransaction;
import com.example.banking.transaction.event.TransferEvent;
import com.example.banking.transaction.repository.TransactionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.SuppressWarnings;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.kafka.core.KafkaTemplate;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    AccountClient client;

    @Mock
    TransactionRepository repository;

    @Mock
    KafkaTemplate<String, ?> kafkaRaw;

    @SuppressWarnings("unchecked")
    KafkaTemplate<String, TransferEvent> kafka =
            (KafkaTemplate<String, TransferEvent>) kafkaRaw;

    @InjectMocks
    TransactionService service;

    @Test
    void rejectsSameSourceAndDestination() {

        var req = new TransferRequest(
                "1001",
                "1001",
                new BigDecimal("10")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.transfer(req)
        );

        verifyNoInteractions(client);
    }

    @Test
    void filtersLargeTransfersUsingStreamApi() {

        var small = new BankTransaction(
                "1001",
                "1002",
                new BigDecimal("100"),
                "SUCCESS"
        );

        var large = new BankTransaction(
                "1001",
                "1003",
                new BigDecimal("20000"),
                "SUCCESS"
        );

        when(repository.findByFromAccountOrToAccount("1001", "1001"))
                .thenReturn(List.of(small, large));

        assertEquals(
                1,
                service.largeTransfers("1001").size()
        );
    }
}
