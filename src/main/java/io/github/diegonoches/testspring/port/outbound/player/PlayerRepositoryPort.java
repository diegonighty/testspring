package io.github.diegonoches.testspring.port.outbound.player;

import io.github.diegonoches.testspring.domain.player.Player;

import java.util.Optional;

public interface PlayerRepositoryPort {

    Optional<Player> findPlayerById(final String id);

    void savePlayer(final Player player);

}
