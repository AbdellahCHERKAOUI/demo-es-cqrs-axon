package com.demoescqrsaxon.events;

import com.demoescqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class StatusAccountUpdatedEvent {
    private String id;
    private AccountStatus status;
}
