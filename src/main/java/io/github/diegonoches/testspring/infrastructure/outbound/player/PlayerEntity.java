package io.github.diegonoches.testspring.infrastructure.outbound.player;

import io.github.diegonoches.testspring.infrastructure.outbound.clan.ClanEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class PlayerEntity {
    @Id
    private String id;

    private String name;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "clan_id")
    private ClanEntity clan;

    public ClanEntity getClan() {
        return clan;
    }

    public void setClan(final ClanEntity clan) {
        this.clan = clan;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }
}
