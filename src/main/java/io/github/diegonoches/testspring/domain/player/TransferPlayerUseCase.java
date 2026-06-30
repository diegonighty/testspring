package io.github.diegonoches.testspring.domain.player;

import io.github.diegonoches.testspring.domain.clan.exception.ClanNotFoundException;
import io.github.diegonoches.testspring.domain.player.exception.PlayerNotFoundException;
import io.github.diegonoches.testspring.port.inbound.player.TransferPlayerUseCasePort;
import io.github.diegonoches.testspring.port.outbound.clan.ClanRepositoryPort;
import io.github.diegonoches.testspring.port.outbound.player.PlayerRepositoryPort;

public class TransferPlayerUseCase implements TransferPlayerUseCasePort {

    private final ClanRepositoryPort clanRepository;
    private final PlayerRepositoryPort playerRepository;

    public TransferPlayerUseCase(final ClanRepositoryPort clanRepository, final PlayerRepositoryPort playerRepository) {
        this.clanRepository = clanRepository;
        this.playerRepository = playerRepository;
    }

    @Override
    public void transferPlayer(final String playerId, final String clanId) {
        final var player = playerRepository.findPlayerById(playerId)
                .orElseThrow(() -> new PlayerNotFoundException(playerId));

        if (clanId == null || clanRepository.findClanById(clanId).isEmpty()) {
            throw new ClanNotFoundException(clanId);
        }

        player.setClanId(clanId);
        playerRepository.savePlayer(player);
    }
}
