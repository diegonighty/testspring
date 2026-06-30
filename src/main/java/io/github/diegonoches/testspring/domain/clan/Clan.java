package io.github.diegonoches.testspring.domain.clan;

import io.github.diegonoches.testspring.domain.player.Player;

import java.util.ArrayList;
import java.util.List;

public class Clan {

    private final String id;
    private final List<Player> members;

    private String name;

    public Clan(final String id, final String name, final List<Player> members) {
        this.id = id;
        this.members = members;
        this.name = name;
    }

    public Clan(final String id, final String name) {
        this(id, name, new ArrayList<>());
    }

    public String getId() {
        return id;
    }

    public List<Player> getMembers() {
        return members;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }
}
