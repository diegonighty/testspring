package io.github.diegonoches.testspring.port.outbound.clan;

import io.github.diegonoches.testspring.domain.clan.Clan;

import java.util.Optional;

public interface ClanRepositoryPort {

    Optional<Clan> findClanById(final String id);

    void saveClan(final Clan clan);

}
