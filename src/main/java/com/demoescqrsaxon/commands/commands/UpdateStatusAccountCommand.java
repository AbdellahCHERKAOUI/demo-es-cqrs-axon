package com.demoescqrsaxon.commands.commands;

import com.demoescqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class UpdateStatusAccountCommand {
    @TargetAggregateIdentifier
    private String id;
    private AccountStatus status;
}
