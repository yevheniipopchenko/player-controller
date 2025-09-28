package com.playercontroller.models;

public class PlayerDeleteRequest {
    private Long playerId;

    
    public PlayerDeleteRequest(Long playerId) {
        this.playerId = playerId;
    }
    
    public Long getPlayerId() {
        return playerId;
    }
    
    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }
}