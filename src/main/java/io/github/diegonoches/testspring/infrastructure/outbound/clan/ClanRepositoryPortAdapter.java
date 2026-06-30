package io.github.diegonoches.testspring.infrastructure.outbound.clan;

import io.github.diegonoches.testspring.domain.clan.Clan;
import io.github.diegonoches.testspring.infrastructure.outbound.player.PlayerEntity;
import io.github.diegonoches.testspring.port.outbound.clan.ClanRepositoryPort;

import java.util.ArrayList;
import java.util.Optional;

public class ClanRepositoryPortAdapter implements ClanRepositoryPort {

    private final ClanRepository repository;

    public ClanRepositoryPortAdapter(final ClanRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Clan> findClanById(final String id) {
        return repository.findById(id)
                .map((clanEntity -> new Clan(clanEntity.getId(), clanEntity.getName())));
    }

    @Override
    public void saveClan(final Clan clan) {
        final var clanEntity = new ClanEntity();
        clanEntity.setId(clan.getId());
        clanEntity.setName(clan.getName());

        final var clanMembers = new ArrayList<PlayerEntity>();
        for (final var member : clan.getMembers()) {
            final var memberEntity = new PlayerEntity();
            memberEntity.setId(member.getId());
            memberEntity.setName(member.getName());
            clanMembers.add(memberEntity);
        }

        clanEntity.setMembers(clanMembers);

        repository.save(clanEntity);
    }
}
