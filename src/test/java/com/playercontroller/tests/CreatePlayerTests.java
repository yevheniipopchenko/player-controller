package com.playercontroller.tests;

import com.playercontroller.client.PlayerControllerClient;
import com.playercontroller.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CreatePlayerTests extends BaseTest {

    @Test(description = "Create player with valid data by supervisor")
    public void createPlayerWithValidDataBySupervisorTest() {
        logStep("Creating player with valid data using supervisor role");

        var request = TestDataFactory.createValidPlayerRequest();
        var response = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), request);

        logVerification("Response status should be 200 and contain player data");
        var softAssert = new SoftAssert();
        softAssert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var playerResponse = PlayerControllerClient.parseCreateResponse(response);
        softAssert.assertNotNull(playerResponse.getId(), "Player ID should not be null");
        softAssert.assertEquals(playerResponse.getLogin(), request.getLogin(), "Login should match");

        softAssert.assertAll();
    }

    @Test(description = "Create player with invalid age under 16")
    public void createPlayerWithInvalidAgeUnderTest() {
        logStep("Creating player with age under 16");

        var request = TestDataFactory.createPlayerWithInvalidAgeUnder();
        var response = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), request);

        logVerification("Response status should indicate validation error");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Create player with invalid age over 60")
    public void createPlayerWithInvalidAgeOverTest() {
        logStep("Creating player with age over 60");

        var request = TestDataFactory.createPlayerWithInvalidAgeOver();
        var response = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), request);

        logVerification("Response status should indicate validation error");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Create player with invalid gender")
    public void createPlayerWithInvalidGenderTest() {
        logStep("Creating player with invalid gender");

        var request = TestDataFactory.createPlayerWithInvalidGender();
        var response = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), request);

        logVerification("Response status should indicate validation error");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Create player with invalid password too short")
    public void createPlayerWithInvalidPasswordShortTest() {
        logStep("Creating player with password too short");

        var request = TestDataFactory.createPlayerWithInvalidPasswordShort();
        var response = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), request);

        logVerification("Response status should indicate validation error");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Create player with invalid password too long")
    public void createPlayerWithInvalidPasswordLongTest() {
        logStep("Creating player with password too long");

        var request = TestDataFactory.createPlayerWithInvalidPasswordLong();
        var response = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), request);

        logVerification("Response status should indicate validation error");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Create player with invalid role")
    public void createPlayerWithInvalidRoleTest() {
        logStep("Creating player with invalid role");

        var request = TestDataFactory.createPlayerWithInvalidRole();

        var response = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), request);

        logVerification("Response status should indicate validation error");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Create player by regular user (should fail)")
    public void createPlayerByUserTest() {
        logStep("Creating player using regular user role (should fail)");

        var userRequest = TestDataFactory.createValidPlayerRequest();
        var userResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), userRequest);
        var createdUser = PlayerControllerClient.parseCreateResponse(userResponse);

        logStep("Now try to create player using the regular user as editor");

        var request = TestDataFactory.createValidPlayerRequest();
        var response = PlayerControllerClient.createPlayer(createdUser.getLogin(), request);

        logVerification("Response status should indicate insufficient permissions");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

}