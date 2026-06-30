package io.github.diegonoches.testspring.infrastructure.outbound.player;

import io.github.diegonoches.testspring.domain.player.Player;
import io.github.diegonoches.testspring.infrastructure.outbound.clan.ClanEntity;
import io.github.diegonoches.testspring.port.outbound.player.PlayerRepositoryPort;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class PlayerRepositoryPortAdapter implements PlayerRepositoryPort {

    private final PlayerRepository repository;
    private final EntityManager entityManager;

    public PlayerRepositoryPortAdapter(final PlayerRepository repository, final EntityManager entityManager) {
        this.repository = repository;
        this.entityManager = entityManager;
    }

    @Override
    public Optional<Player> findPlayerById(final String id) {
        return repository.findById(id)
                .map((playerEntity -> new Player(playerEntity.getId(), playerEntity.getName())));
    }

    @Override
    public void savePlayer(final Player player) {
        final var playerEntity = new PlayerEntity();
        playerEntity.setId(player.getId());
        playerEntity.setName(player.getName());

        if (player.getClanId() != null) {
            final var clanRef = entityManager.getReference(ClanEntity.class, player.getClanId());
            playerEntity.setClan(clanRef);
        }

        repository.save(playerEntity);
    }
}
