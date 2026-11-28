package com.demoescqrsaxon.events;

import com.demoescqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class AccountCreditedEvent {
    private String id;
    private double amount;
    private String currency;
}
