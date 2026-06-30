package io.github.diegonoches.testspring.infrastructure.inbound.clan;

import io.github.diegonoches.testspring.domain.clan.exception.ClanNotFoundException;
import io.github.diegonoches.testspring.domain.player.exception.PlayerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ClanExceptionHandler {

    @ExceptionHandler(ClanNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleClanNotFoundException(final ClanNotFoundException e) {
        return ErrorResponse.create(e, HttpStatus.NOT_FOUND, "Clan not found");
    }

    @ExceptionHandler(PlayerNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handlePlayerNotFoundException(final PlayerNotFoundException e) {
        return ErrorResponse.create(e, HttpStatus.NOT_FOUND, "Player not found");
    }

}
