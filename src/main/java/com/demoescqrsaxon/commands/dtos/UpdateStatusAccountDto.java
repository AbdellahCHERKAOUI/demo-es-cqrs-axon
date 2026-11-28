package com.demoescqrsaxon.commands.dtos;

import com.demoescqrsaxon.enums.AccountStatus;

public record UpdateStatusAccountDto(String id, AccountStatus status) {
}
