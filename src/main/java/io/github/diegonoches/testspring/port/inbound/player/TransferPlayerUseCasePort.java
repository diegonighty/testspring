package io.github.diegonoches.testspring.port.inbound.player;

public interface TransferPlayerUseCasePort {
    void transferPlayer(final String playerId, final String clanId);
}
