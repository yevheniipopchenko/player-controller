package com.playercontroller.utils;

public final class Endpoints {

    private Endpoints() {
        UtilityClass.getException();
    }

    private static final String BASE_URL = "http://3.68.165.45";
    
    // Player endpoints
    public static final String PLAYER_CREATE = BASE_URL + "/player/create/%s";
    public static final String PLAYER_GET = BASE_URL + "/player/get";
    public static final String PLAYER_GET_ALL = BASE_URL + "/player/get/all";
    public static final String PLAYER_UPDATE = BASE_URL + "/player/update/%s/%d";
    public static final String PLAYER_DELETE = BASE_URL + "/player/delete/%s";
    

}