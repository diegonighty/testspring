package io.github.diegonoches.testspring.infrastructure.outbound.player;

import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<@NonNull PlayerEntity, @NonNull String> {}
