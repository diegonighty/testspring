package io.github.diegonoches.testspring.domain.player;

public class Player {

    private final String id;
    private String name;

    private String clanId;

    public Player(final String id, final String name) {
        this.id = id;
        this.name = name;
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

    public String getClanId() {
        return clanId;
    }

    public void setClanId(final String clanId) {
        this.clanId = clanId;
    }
}
