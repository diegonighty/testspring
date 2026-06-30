package io.github.diegonoches.testspring.infrastructure.inbound.clan;

import io.github.diegonoches.testspring.port.inbound.clan.CreateClanUseCasePort;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clan")
public class ClanController {

    private final CreateClanUseCasePort createClanUseCase;

    public ClanController(final CreateClanUseCasePort createClanUseCase) {
        this.createClanUseCase = createClanUseCase;
    }

    @PostMapping("/create")
    public void createClan(@RequestParam final String name) {
        createClanUseCase.createClan(name);
    }
}
