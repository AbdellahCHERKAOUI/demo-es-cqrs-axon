package com.demoescqrsaxon.commands.controllers;

import com.demoescqrsaxon.commands.commands.AddAccountCommand;
import com.demoescqrsaxon.commands.commands.CreditAccountCommand;
import com.demoescqrsaxon.commands.commands.DebitAccountCommand;
import com.demoescqrsaxon.commands.commands.UpdateStatusAccountCommand;
import com.demoescqrsaxon.commands.dtos.AddNewAccountDto;

import com.demoescqrsaxon.commands.dtos.CreditAccountDto;
import com.demoescqrsaxon.commands.dtos.DebitAccountDto;
import com.demoescqrsaxon.commands.dtos.UpdateStatusAccountDto;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    private CommandGateway commandGateway;

    private EventStore eventStore;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountDto accountDto){
        CompletableFuture<String> response= commandGateway.send(new AddAccountCommand(
                 UUID.randomUUID().toString(),
                 accountDto.initialBalance(),
                 accountDto.currency()
         ));
        return response;
    }
    @PostMapping("/credit")
    public CompletableFuture<String> credit(@RequestBody CreditAccountDto accountDto){
        CompletableFuture<String> response= commandGateway.send(new CreditAccountCommand(
                accountDto.id(),
                accountDto.amount(),
                accountDto.currency()
        ));
        return response;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debit(@RequestBody DebitAccountDto debitAccountDto){
        CompletableFuture<String> response= commandGateway.send(new DebitAccountCommand(
                debitAccountDto.id(),
                debitAccountDto.amount(),
                debitAccountDto.currency()
        ));
        return response;
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateStatusAccountDto updateStatusAccountDto){
        CompletableFuture<String> response= commandGateway.send(new UpdateStatusAccountCommand(
                updateStatusAccountDto.id(),
                updateStatusAccountDto.status()
        ));
        return response;
    }


    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception e){
        return e.getMessage();
    }
    @GetMapping("/event/{id}")
    private Stream eventStore(@PathVariable String id){
        return eventStore.readEvents(id).asStream();
    }
}
