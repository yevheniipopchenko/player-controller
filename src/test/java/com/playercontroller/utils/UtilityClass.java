package com.playercontroller.utils;


public final class UtilityClass {
    
    private UtilityClass() {
        throw new IllegalStateException("Utility class");
    }
    
    public static void getException() {
        throw new IllegalStateException("Utility class");
    }
}