package io.github.diegonoches.testspring.domain.clan.exception;

public class ClanNotFoundException extends RuntimeException {
    public ClanNotFoundException(final String message) {
        super(message);
    }
}
