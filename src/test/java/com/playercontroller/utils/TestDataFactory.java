package com.playercontroller.utils;

import com.playercontroller.config.ConfigurationManager;
import com.playercontroller.models.PlayerCreateRequest;
import com.playercontroller.models.PlayerDeleteRequest;
import com.playercontroller.models.PlayerGetRequest;
import com.playercontroller.models.PlayerUpdateRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.util.Random;

public final class TestDataFactory {

    private static final Logger logger = LoggerFactory.getLogger(TestDataFactory.class);
    private static final Random random = new Random();

    private TestDataFactory() {
        UtilityClass.getException();
    }

    public static PlayerCreateRequest createValidPlayerRequest() {
        var timestamp = Instant.now().getEpochSecond();
        return new PlayerCreateRequest(
                String.valueOf(25), // Valid age
                "male", // Valid gender
                "testuser" + timestamp, // Unique login
                "password123", // Valid password
                "user", // Valid role
                "TestUser" + timestamp // Unique screen name
        );
    }

    public static PlayerCreateRequest createValidAdminPlayerRequest() {
        var timestamp = Instant.now().getEpochSecond();
        return new PlayerCreateRequest(
                String.valueOf(30),
                "female",
                "admin" + timestamp,
                "adminpass123",
                "admin",
                "AdminUser" + timestamp
        );
    }

    public static PlayerCreateRequest createPlayerWithInvalidAgeUnder() {
        var timestamp = Instant.now().getEpochSecond();
        return new PlayerCreateRequest(
                "15", // Invalid age - under 16
                "male",
                "young" + timestamp,
                "password123",
                "user",
                "YoungUser" + timestamp
        );
    }

    public static PlayerCreateRequest createPlayerWithInvalidAgeOver() {
        var timestamp = Instant.now().getEpochSecond();
        return new PlayerCreateRequest(
                "61", // Invalid age - over 60
                "female",
                "old" + timestamp,
                "password123",
                "user",
                "OldUser" + timestamp
        );
    }

    public static PlayerCreateRequest createPlayerWithInvalidGender() {
        var timestamp = Instant.now().getEpochSecond();
        return new PlayerCreateRequest(
                "25",
                "other", // Invalid gender - not male or female
                "invalidgender" + timestamp,
                "password123",
                "user",
                "InvalidGender" + timestamp
        );
    }

    public static PlayerCreateRequest createPlayerWithInvalidPasswordShort() {
        var timestamp = Instant.now().getEpochSecond();
        return new PlayerCreateRequest(
                "25",
                "male",
                "shortpass" + timestamp,
                "pass1", // Invalid password - too short
                "user",
                "ShortPass" + timestamp
        );
    }

    public static PlayerCreateRequest createPlayerWithInvalidPasswordLong() {
        var timestamp = Instant.now().getEpochSecond();
        return new PlayerCreateRequest(
                "25",
                "male",
                "longpass" + timestamp,
                "verylongpassword123456", // Invalid password - too long
                "user",
                "LongPass" + timestamp
        );
    }

    public static PlayerCreateRequest createPlayerWithInvalidRole() {
        var timestamp = Instant.now().getEpochSecond();
        return new PlayerCreateRequest(
                "25",
                "male",
                "invalidrole" + timestamp,
                "password123",
                "supervisor", // Invalid role for creation - only admin or user allowed
                "InvalidRole" + timestamp
        );
    }

    public static PlayerGetRequest createPlayerGetRequest(Long playerId) {
        return new PlayerGetRequest(playerId);
    }

    public static PlayerDeleteRequest createPlayerDeleteRequest(Long playerId) {
        return new PlayerDeleteRequest(playerId);
    }

    public static PlayerUpdateRequest createValidPlayerUpdateRequest() {
        return new PlayerUpdateRequest(
                35, // New age
                "female", // New gender
                null, // Don't update login
                "newpassword123", // New password
                null, // Don't update role
                null // Don't update screen name
        );
    }

    public static String getSupervisorLogin() {
        return ConfigurationManager.getSupervisorLogin();
    }

    public static String getAdminLogin() {
        return ConfigurationManager.getAdminLogin();
    }

}