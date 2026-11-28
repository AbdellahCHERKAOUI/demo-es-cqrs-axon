package com.demoescqrsaxon.query.controllers;

import com.demoescqrsaxon.query.dtos.AccountStatementDtoResponse;
import com.demoescqrsaxon.query.entities.Account;
import com.demoescqrsaxon.query.queries.GetAccountStatementQuery;
import com.demoescqrsaxon.query.queries.GetAllAccountsQuery;
import lombok.Getter;
import org.axonframework.messaging.responsetypes.ResponseType;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/accounts")
public class AccountQueryController {

    private final QueryGateway queryGateway;

    public AccountQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Account>> getAll(){
       CompletableFuture<List<Account>> response= queryGateway.query(new GetAllAccountsQuery(),
                ResponseTypes.multipleInstancesOf(Account.class));
        return response;
    }


    @GetMapping("/getAccountStatement/{id}")
    public CompletableFuture<AccountStatementDtoResponse> getAccountStatement(@PathVariable String id){
        CompletableFuture<AccountStatementDtoResponse> response= queryGateway.query(new GetAccountStatementQuery(id),
                ResponseTypes.instanceOf(AccountStatementDtoResponse.class));
        return response;
    }

}
