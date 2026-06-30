package io.github.diegonoches.testspring.domain.player.exception;

public class PlayerNotFoundException extends RuntimeException {
    public PlayerNotFoundException(final String message) {
        super(message);
    }
}
