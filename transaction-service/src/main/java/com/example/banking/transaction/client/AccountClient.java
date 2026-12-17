package com.example.banking.transaction.client;
import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Component; import org.springframework.web.client.RestClient; import java.math.BigDecimal;
@Component public class AccountClient {private final RestClient client; public AccountClient(@Value("${account.service.url}") String url){client=RestClient.builder().baseUrl(url).build();}
 public void debit(String account,BigDecimal amount){client.post().uri("/api/accounts/{account}/debit?amount={amount}",account,amount).retrieve().toBodilessEntity();}
 public void credit(String account,BigDecimal amount){client.post().uri("/api/accounts/{account}/credit?amount={amount}",account,amount).retrieve().toBodilessEntity();}}
