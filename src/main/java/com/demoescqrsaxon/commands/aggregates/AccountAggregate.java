package com.demoescqrsaxon.commands.aggregates;

import com.demoescqrsaxon.commands.commands.AddAccountCommand;
import com.demoescqrsaxon.commands.commands.CreditAccountCommand;
import com.demoescqrsaxon.commands.commands.DebitAccountCommand;
import com.demoescqrsaxon.commands.commands.UpdateStatusAccountCommand;
import com.demoescqrsaxon.enums.AccountStatus;
import com.demoescqrsaxon.events.*;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String id;
    private double initialBalance;
    private AccountStatus status;

    public AccountAggregate(){};

    @CommandHandler
    public void handle(CreditAccountCommand creditAccountCommand){
        log.info("#######creditAccountCommande received########");
        if (!status.equals(AccountStatus.ACTIVATED))throw new RuntimeException("account must be activated");
        System.out.println("00000000000000000"+this.initialBalance);

        if (creditAccountCommand.getAmount()<=0)throw new IllegalArgumentException("amount must be positiv");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                creditAccountCommand.getId(),
                creditAccountCommand.getAmount(),
                creditAccountCommand.getCurrency()
        ));
    };
    @EventSourcingHandler
    public void on(AccountCreditedEvent accountCreditedEvent){
        log.info("#######Account credited event ########");
        this.id= accountCreditedEvent.getId();
        this.initialBalance=this.initialBalance + accountCreditedEvent.getAmount();
    }

    @CommandHandler
    public AccountAggregate(AddAccountCommand addAccountCommand){
        log.info("#######Account Aggregate received########");
        if (addAccountCommand.getInitialBalance()<=0)throw new IllegalArgumentException("balance must be positiv");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                addAccountCommand.getId(),
                addAccountCommand.getInitialBalance(),
                addAccountCommand.getCurrency(),
                AccountStatus.CREATED
        ));
        AggregateLifecycle.apply(new AccountActivatedEvent(
                addAccountCommand.getId(),
                AccountStatus.ACTIVATED
        ));
    };
    @EventSourcingHandler
    public void on(AccountCreatedEvent accountCreatedEvent){
        log.info("#######Account Created event########");
        this.id= accountCreatedEvent.getId();
        this.initialBalance=accountCreatedEvent.getInitialBalance();
        this.status=accountCreatedEvent.getStatus();
    }
    @EventSourcingHandler
    public void on(AccountActivatedEvent accountActivatedEvent){
        log.info("#######Account Activated event########");
        this.id= accountActivatedEvent.getId();
        this.status=accountActivatedEvent.getStatus();
    }






    @CommandHandler
    public void handle(DebitAccountCommand debitAccountCommand){
        log.info("#######debitAccountCommand received########");
        if (!status.equals(AccountStatus.ACTIVATED))throw new RuntimeException("account must be activated");
        System.out.println(this.initialBalance);
        if (debitAccountCommand.getAmount()>this.initialBalance)throw new IllegalArgumentException("amount must be inferieur a initialBalance");
        AggregateLifecycle.apply(new AccountDebitedEvent(
                debitAccountCommand.getId(),
                debitAccountCommand.getAmount(),
                debitAccountCommand.getCurrency()
        ));
        System.out.println("________"+this.initialBalance);
    };
    @EventSourcingHandler
    public void on(AccountDebitedEvent accountDebitedEvent){
        log.info("#######Account credited event ########");
        this.id= accountDebitedEvent.getId();
        this.initialBalance=this.initialBalance - accountDebitedEvent.getAmount();
    }



    @CommandHandler
    public void handle(UpdateStatusAccountCommand updateStatusAccountCommand){
        log.info("#######UpdateStatusAccountCommand received########");
        if (status==updateStatusAccountCommand.getStatus())throw new RuntimeException("this account alredy "+ updateStatusAccountCommand.getStatus() );
        AggregateLifecycle.apply(new StatusAccountUpdatedEvent(
                updateStatusAccountCommand.getId(),
                updateStatusAccountCommand.getStatus()
        ));
        System.out.println("________"+this.initialBalance);
    };
    @EventSourcingHandler
    public void on(StatusAccountUpdatedEvent statusAccountUpdatedEvent){
        log.info("#######Account credited event ########");
        this.id= statusAccountUpdatedEvent.getId();
        this.status=statusAccountUpdatedEvent.getStatus();
    }

}
