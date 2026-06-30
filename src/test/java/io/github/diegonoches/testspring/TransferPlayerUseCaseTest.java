package io.github.diegonoches.testspring;

import io.github.diegonoches.testspring.domain.clan.Clan;
import io.github.diegonoches.testspring.domain.player.Player;
import io.github.diegonoches.testspring.domain.player.TransferPlayerUseCase;
import io.github.diegonoches.testspring.domain.player.exception.PlayerNotFoundException;
import io.github.diegonoches.testspring.port.inbound.player.TransferPlayerUseCasePort;
import io.github.diegonoches.testspring.port.outbound.clan.ClanRepositoryPort;
import io.github.diegonoches.testspring.port.outbound.player.PlayerRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@SpringBootTest
class TransferPlayerUseCaseTest {

    private PlayerRepositoryPort playerRepository;
    private ClanRepositoryPort clanRepository;
    private TransferPlayerUseCasePort transferPlayerUseCase;

    @BeforeEach
    void setUp() {
        this.playerRepository = mock(PlayerRepositoryPort.class);
        this.clanRepository = mock(ClanRepositoryPort.class);
        this.transferPlayerUseCase = new TransferPlayerUseCase(clanRepository, playerRepository);
    }

    @Test
    void transferPlayer_ShouldUpdateClanIdAndSave_WhenPlayerAndClanExist() {
        final String playerId = UUID.randomUUID().toString();
        final String targetClanId = UUID.randomUUID().toString();
        final Player mockPlayer = new Player(playerId, "Diego");
        final Clan mockClan = new Clan(targetClanId, "Obsilion");

        when(playerRepository.findPlayerById(playerId)).thenReturn(Optional.of(mockPlayer));
        when(clanRepository.findClanById(targetClanId)).thenReturn(Optional.of(mockClan));

        transferPlayerUseCase.transferPlayer(playerId, targetClanId);

        assertEquals(targetClanId, mockPlayer.getClanId(), "El clan del jugador debió cambiar al nuevo ID");
        verify(playerRepository, times(1)).savePlayer(mockPlayer);
    }

    @Test
    void transferPlayer_ShouldThrowException_WhenPlayerDoesNotExist() {
        final String playerId = UUID.randomUUID().toString();
        final String clanId = UUID.randomUUID().toString();
        when(playerRepository.findPlayerById(playerId)).thenReturn(Optional.empty());

        assertThrows(PlayerNotFoundException.class, () -> transferPlayerUseCase.transferPlayer(playerId, clanId));
        verify(playerRepository, never()).savePlayer(any());
    }
}