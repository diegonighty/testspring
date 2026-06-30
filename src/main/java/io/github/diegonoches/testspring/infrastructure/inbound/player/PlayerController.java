package io.github.diegonoches.testspring.infrastructure.inbound.player;

import io.github.diegonoches.testspring.port.inbound.player.CreatePlayerUseCasePort;
import io.github.diegonoches.testspring.port.inbound.player.TransferPlayerUseCasePort;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/player")
public class PlayerController {

    private final CreatePlayerUseCasePort createPlayerUseCase;
    private final TransferPlayerUseCasePort transferPlayerUseCase;

    public PlayerController(final CreatePlayerUseCasePort createPlayerUseCase, final TransferPlayerUseCasePort transferPlayerUseCase) {
        this.createPlayerUseCase = createPlayerUseCase;
        this.transferPlayerUseCase = transferPlayerUseCase;
    }

    @RequestMapping("/create")
    public void createPlayer(@RequestParam final String name) {
        createPlayerUseCase.createPlayer(name);
    }

    @RequestMapping("/transfer")
    public void transferPlayer(@RequestParam final String playerId, final String clanId) {
        transferPlayerUseCase.transferPlayer(playerId, clanId);
    }
}
