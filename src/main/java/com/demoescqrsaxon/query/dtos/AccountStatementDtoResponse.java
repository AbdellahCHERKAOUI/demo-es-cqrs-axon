package com.demoescqrsaxon.query.dtos;


import com.demoescqrsaxon.query.entities.Account;
import com.demoescqrsaxon.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementDtoResponse(Account account, List<AccountOperation> operations) {
}
