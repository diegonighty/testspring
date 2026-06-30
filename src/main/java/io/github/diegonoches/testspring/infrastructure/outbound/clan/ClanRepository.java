package io.github.diegonoches.testspring.infrastructure.outbound.clan;

import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClanRepository extends JpaRepository<@NonNull ClanEntity, @NonNull String> {}
