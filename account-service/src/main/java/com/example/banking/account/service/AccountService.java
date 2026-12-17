package com.example.banking.account.service;
import com.example.banking.account.dto.AccountRequest; import com.example.banking.account.entity.Account; import com.example.banking.account.repository.AccountRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.BigDecimal;
@Service public class AccountService {
 private final AccountRepository repository; public AccountService(AccountRepository repository){this.repository=repository;}
 public Account create(AccountRequest request){if(repository.findByAccountNumber(request.accountNumber()).isPresent()) throw new IllegalArgumentException("Account number already exists"); return repository.save(new Account(request.accountNumber(),request.customerName(),request.openingBalance()));}
 public Account get(String number){return repository.findByAccountNumber(number).orElseThrow(()->new IllegalArgumentException("Account not found: "+number));}
 @Transactional public Account debit(String number,BigDecimal amount){if(amount==null||amount.signum()<=0)throw new IllegalArgumentException("Amount must be positive"); Account a=get(number); if(a.getBalance().compareTo(amount)<0)throw new IllegalArgumentException("Insufficient funds"); a.setBalance(a.getBalance().subtract(amount)); return repository.save(a);}
 @Transactional public Account credit(String number,BigDecimal amount){if(amount==null||amount.signum()<=0)throw new IllegalArgumentException("Amount must be positive"); Account a=get(number); a.setBalance(a.getBalance().add(amount)); return repository.save(a);}
}
