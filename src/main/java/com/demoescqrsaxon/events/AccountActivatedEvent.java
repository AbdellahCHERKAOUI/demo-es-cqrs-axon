package com.demoescqrsaxon.events;

import com.demoescqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class AccountActivatedEvent {
    private String id;
    private AccountStatus status;
}
