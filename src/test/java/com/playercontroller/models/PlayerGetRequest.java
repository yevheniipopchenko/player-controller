package com.playercontroller.models;

public class PlayerGetRequest {

    private Long playerId;

    public PlayerGetRequest() {
    }

    public PlayerGetRequest(Long playerId) {
        this.playerId = playerId;
    }

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

}