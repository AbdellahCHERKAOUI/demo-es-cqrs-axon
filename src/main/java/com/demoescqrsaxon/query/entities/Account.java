package com.demoescqrsaxon.query.entities;

import com.demoescqrsaxon.enums.AccountStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.*;

import java.time.Instant;
import java.util.Date;
@Entity @Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Account {
    @Id
    private String id;
    private Instant createdAt;
    @Enumerated(EnumType.STRING)
    private AccountStatus status;
    private double balance;
    private String currency;

}
