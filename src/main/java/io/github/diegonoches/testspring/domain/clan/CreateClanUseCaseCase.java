package io.github.diegonoches.testspring.domain.clan;

import io.github.diegonoches.testspring.port.inbound.clan.CreateClanUseCasePort;
import io.github.diegonoches.testspring.port.outbound.clan.ClanRepositoryPort;

import java.util.UUID;

public class CreateClanUseCaseCase implements CreateClanUseCasePort {

    private final ClanRepositoryPort clanRepository;

    public CreateClanUseCaseCase(final ClanRepositoryPort clanRepository) {
        this.clanRepository = clanRepository;
    }

    @Override
    public void createClan(final String name) {
        clanRepository.saveClan(new Clan(UUID.randomUUID().toString(), name));
    }
}
