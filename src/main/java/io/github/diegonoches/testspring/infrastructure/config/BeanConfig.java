package io.github.diegonoches.testspring.infrastructure.config;

import io.github.diegonoches.testspring.infrastructure.outbound.clan.ClanRepository;
import io.github.diegonoches.testspring.infrastructure.outbound.clan.ClanRepositoryPortAdapter;
import io.github.diegonoches.testspring.infrastructure.outbound.player.PlayerRepository;
import io.github.diegonoches.testspring.infrastructure.outbound.player.PlayerRepositoryPortAdapter;
import io.github.diegonoches.testspring.domain.clan.CreateClanUseCaseCase;
import io.github.diegonoches.testspring.domain.player.CreatePlayerUseCase;
import io.github.diegonoches.testspring.domain.player.TransferPlayerUseCase;
import io.github.diegonoches.testspring.port.inbound.clan.CreateClanUseCasePort;
import io.github.diegonoches.testspring.port.inbound.player.CreatePlayerUseCasePort;
import io.github.diegonoches.testspring.port.inbound.player.TransferPlayerUseCasePort;
import io.github.diegonoches.testspring.port.outbound.clan.ClanRepositoryPort;
import io.github.diegonoches.testspring.port.outbound.player.PlayerRepositoryPort;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class BeanConfig {

    @Bean
    @Transactional
    public TransferPlayerUseCasePort transferPlayerUseCase(final PlayerRepositoryPort playerRepo, final ClanRepositoryPort clanRepo) {
        return new TransferPlayerUseCase(clanRepo, playerRepo);
    }

    @Bean
    public CreateClanUseCasePort createClanUseCase(final ClanRepositoryPort clanRepositoryPort) {
        return new CreateClanUseCaseCase(clanRepositoryPort);
    }

    @Bean
    public CreatePlayerUseCasePort createPlayerUseCase(final PlayerRepositoryPort playerRepositoryPort) {
        return new CreatePlayerUseCase(playerRepositoryPort);
    }

    @Bean
    public ClanRepositoryPort clanRepositoryPort(final ClanRepository repository) {
        return new ClanRepositoryPortAdapter(repository);
    }

    @Bean
    public PlayerRepositoryPort playerRepositoryPort(final PlayerRepository repository, final EntityManager entityManager) {
        return new PlayerRepositoryPortAdapter(repository, entityManager);
    }
}
