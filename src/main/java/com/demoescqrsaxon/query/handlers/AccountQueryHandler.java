package com.demoescqrsaxon.query.handlers;

import com.demoescqrsaxon.query.dtos.AccountStatementDtoResponse;
import com.demoescqrsaxon.query.entities.Account;
import com.demoescqrsaxon.query.entities.AccountOperation;
import com.demoescqrsaxon.query.queries.GetAccountStatementQuery;
import com.demoescqrsaxon.query.queries.GetAllAccountsQuery;
import com.demoescqrsaxon.query.repos.AccountOperationRepository;
import com.demoescqrsaxon.query.repos.AccountRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AccountQueryHandler {
    private final AccountRepository accountRepository;
    private final AccountOperationRepository accountOperationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, AccountOperationRepository accountOperationRepository) {
        this.accountRepository = accountRepository;
        this.accountOperationRepository = accountOperationRepository;
    }
    @QueryHandler
    public List<Account> on(GetAllAccountsQuery getAllAccountsQuery){
     return accountRepository.findAll();
    }

    @QueryHandler
    public AccountStatementDtoResponse on(GetAccountStatementQuery getAccountStatementQuery){
        Account account=accountRepository.findById(getAccountStatementQuery.getId()).get();
        List<AccountOperation> operations=accountOperationRepository.findAllByAccount_Id(account.getId());
        return new AccountStatementDtoResponse(account,operations);
    }
}
