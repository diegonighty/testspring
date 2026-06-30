package io.github.diegonoches.testspring.infrastructure.outbound.clan;

import io.github.diegonoches.testspring.infrastructure.outbound.player.PlayerEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.util.List;

@Entity
@Table(name = "clan")
public class ClanEntity {
    @Id
    private String id;

    private String name;

    @OneToMany(mappedBy = "clan", fetch = FetchType.LAZY)
    private List<PlayerEntity> members;

    @Version
    private Long version;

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

    public void setMembers(final List<PlayerEntity> members) {
        this.members = members;
    }

    public Long getVersion() {
        return version;
    }
}
