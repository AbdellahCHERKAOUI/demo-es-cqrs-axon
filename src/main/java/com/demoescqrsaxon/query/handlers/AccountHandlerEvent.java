package com.demoescqrsaxon.query.handlers;

import com.demoescqrsaxon.enums.OperationType;
import com.demoescqrsaxon.events.*;
import com.demoescqrsaxon.query.entities.Account;
import com.demoescqrsaxon.query.entities.AccountOperation;
import com.demoescqrsaxon.query.repos.AccountOperationRepository;
import com.demoescqrsaxon.query.repos.AccountRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Component;

@Component
public class AccountHandlerEvent {
    private final AccountRepository accountRepository;
    private final AccountOperationRepository accountOperationRepository;

    public AccountHandlerEvent(AccountRepository accountRepository, AccountOperationRepository accountOperationRepository) {
        this.accountRepository = accountRepository;
        this.accountOperationRepository = accountOperationRepository;
    }
    @EventHandler
    public void on(AccountCreatedEvent accountCreatedEvent, EventMessage message){
        Account account=Account.builder()
                .id(accountCreatedEvent.getId())
                .createdAt(message.getTimestamp())
                .balance(accountCreatedEvent.getInitialBalance())
                .currency(accountCreatedEvent.getCurrency())
                .status(accountCreatedEvent.getStatus())
                .build();
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountActivatedEvent accountActivatedEvent){
        Account account=accountRepository.findById(accountActivatedEvent.getId()).get();
        account.setStatus(accountActivatedEvent.getStatus());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(StatusAccountUpdatedEvent statusAccountUpdatedEvent){
        Account account=accountRepository.findById(statusAccountUpdatedEvent.getId()).get();
        account.setStatus(statusAccountUpdatedEvent.getStatus());
        accountRepository.save(account);
    }


    @EventHandler
    public void on(AccountCreditedEvent accountCreditedEvent,EventMessage message){
        Account account=accountRepository.findById(accountCreditedEvent.getId()).get();
        AccountOperation accountOperation=AccountOperation.builder()
                .date(message.getTimestamp())
                .type(OperationType.CREDIT)
                .amount(accountCreditedEvent.getAmount())
                .currency(accountCreditedEvent.getCurrency())
                .account(account)
                .build();
        accountOperationRepository.save(accountOperation);
        account.setBalance(account.getBalance() + accountOperation.getAmount());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountDebitedEvent accountDebitedEvent, EventMessage message){
        Account account=accountRepository.findById(accountDebitedEvent.getId()).get();
        AccountOperation accountOperation=AccountOperation.builder()
                .date(message.getTimestamp())
                .type(OperationType.DEBIT)
                .amount(accountDebitedEvent.getAmount())
                .currency(accountDebitedEvent.getCurrency())
                .account(account)
                .build();
        accountOperationRepository.save(accountOperation);
        account.setBalance(account.getBalance() - accountOperation.getAmount());
        accountRepository.save(account);
    }
}
