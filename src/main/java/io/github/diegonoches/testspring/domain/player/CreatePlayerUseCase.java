package io.github.diegonoches.testspring.domain.player;

import io.github.diegonoches.testspring.port.inbound.player.CreatePlayerUseCasePort;
import io.github.diegonoches.testspring.port.outbound.player.PlayerRepositoryPort;

import java.util.UUID;

public class CreatePlayerUseCase implements CreatePlayerUseCasePort {

    private final PlayerRepositoryPort playerRepository;

    public CreatePlayerUseCase(final PlayerRepositoryPort playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public void createPlayer(final String name) {
        playerRepository.savePlayer(new Player(UUID.randomUUID().toString(), name));
    }
}
