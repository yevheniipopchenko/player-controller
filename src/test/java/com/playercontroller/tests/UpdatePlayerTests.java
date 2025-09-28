package com.playercontroller.tests;

import com.playercontroller.client.PlayerControllerClient;
import com.playercontroller.models.PlayerUpdateRequest;
import com.playercontroller.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdatePlayerTests extends BaseTest {

    @Test(description = "Update player by supervisor")
    public void updatePlayerBySupervisorTest() {
        logStep("First create a player to update");

        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Updating player with ID: " + createdPlayer.getId());

        var updateRequest = TestDataFactory.createValidPlayerUpdateRequest();
        var response = PlayerControllerClient.updatePlayer(TestDataFactory.getSupervisorLogin(),
                                                           createdPlayer.getId(),
                                                           updateRequest);

        logVerification("Response status should be 200 and contain updated data");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var updateResponse = PlayerControllerClient.parseUpdateResponse(response);
        Assert.assertEquals(updateResponse.getId(), createdPlayer.getId(), "Player ID should remain the same");
        Assert.assertEquals(updateResponse.getAge(), updateRequest.getAge(), "Age should be updated");
        Assert.assertEquals(updateResponse.getGender(), updateRequest.getGender(), "Gender should be updated");
        Assert.assertEquals(updateResponse.getLogin(), createdPlayer.getLogin(), "Login should remain the same");
    }

    @Test(description = "Update admin player by supervisor")
    public void updateAdminPlayerBySupervisorTest() {
        logStep("Creating an admin player to be updated by supervisor");

        var createRequest = TestDataFactory.createValidAdminPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Updating admin player by supervisor: " + createdPlayer.getId());

        var updateRequest = new PlayerUpdateRequest(40, "male", null, "newpass123", null, null);
        var response = PlayerControllerClient.updatePlayer(TestDataFactory.getSupervisorLogin(),
                                                           createdPlayer.getId(),
                                                           updateRequest);

        logVerification("Supervisor should be able to update admin user");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var updateResponse = PlayerControllerClient.parseUpdateResponse(response);
        Assert.assertEquals(updateResponse.getAge(), updateRequest.getAge(), "Age should be updated");
    }

    @Test(description = "Update player age only")
    public void updatePlayerAgeOnlyTest() {
        logStep("Creating a player to update only age");

        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Updating only player age: " + createdPlayer.getId());

        var newAge = 45;
        var updateRequest = new PlayerUpdateRequest(newAge, null, null, null, null, null);
        var response = PlayerControllerClient.updatePlayer(TestDataFactory.getSupervisorLogin(),
                                                           createdPlayer.getId(),
                                                           updateRequest);

        logVerification("Only age should be updated, other fields remain the same");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var updateResponse = PlayerControllerClient.parseUpdateResponse(response);
        Assert.assertEquals(updateResponse.getAge(), newAge, "Age should be updated");
        Assert.assertEquals(updateResponse.getLogin(), createdPlayer.getLogin(), "Login should remain unchanged");
    }

    @Test(description = "Update player password only")
    public void updatePlayerPasswordOnlyTest() {
        logStep("Creating a player to update only password");

        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Updating only player password: " + createdPlayer.getId());

        var newPassword = "newpass456";
        var updateRequest = new PlayerUpdateRequest(null, null, null, newPassword, null, null);
        var response = PlayerControllerClient.updatePlayer(TestDataFactory.getSupervisorLogin(),
                                                           createdPlayer.getId(),
                                                           updateRequest);

        logVerification("Password update should be successful");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var updateResponse = PlayerControllerClient.parseUpdateResponse(response);
        Assert.assertEquals(updateResponse.getLogin(), createdPlayer.getLogin(), "Login should remain unchanged");
    }

    @Test(description = "Update player with invalid age over 60")
    public void updatePlayerWithInvalidAgeOverTest() {
        logStep("Creating a player to update with invalid age");

        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Updating player with age over 60");

        var invalidAge = 61;
        var updateRequest = new PlayerUpdateRequest(invalidAge, null, null, null, null, null);
        var response = PlayerControllerClient.updatePlayer(TestDataFactory.getSupervisorLogin(),
                                                           createdPlayer.getId(),
                                                           updateRequest);

        logVerification("Should reject update with invalid age");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Update non-existent player")
    public void updateNonExistentPlayerTest() {
        logStep("Attempting to update non-existent player");

        var nonExistentId = 99999L;
        var updateRequest = TestDataFactory.createValidPlayerUpdateRequest();
        var response =
                PlayerControllerClient.updatePlayer(TestDataFactory.getSupervisorLogin(), nonExistentId, updateRequest);

        logVerification("Should return error for non-existent player");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "User can update their own profile")
    public void userCanUpdateOwnProfileTest() {
        logStep("Creating user player to test self-update permissions");

        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdUser = PlayerControllerClient.parseCreateResponse(createResponse);

        var updateRequest = TestDataFactory.createValidPlayerUpdateRequest();
        var response = PlayerControllerClient.updatePlayer(createdUser.getLogin(), createdUser.getId(), updateRequest);

        logVerification("User should be able to update their own profile");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var updateResponse = PlayerControllerClient.parseUpdateResponse(response);
        Assert.assertEquals(updateResponse.getId(), createdUser.getId(), "Player ID should match");
    }

}