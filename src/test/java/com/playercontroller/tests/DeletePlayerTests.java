package com.playercontroller.tests;

import com.playercontroller.client.PlayerControllerClient;
import com.playercontroller.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DeletePlayerTests extends BaseTest {

    @Test(description = "Delete regular user by admin")
    public void deletePlayerByAdminTest() {
        logStep("Creating a regular user to be deleted by admin");

        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Deleting regular user by admin: " + createdPlayer.getId());

        var deleteRequest = TestDataFactory.createPlayerDeleteRequest(createdPlayer.getId());
        var response = PlayerControllerClient.deletePlayer(TestDataFactory.getAdminLogin(), deleteRequest);

        logVerification("Admin should be able to delete regular user");
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 204,
                          "Status code should be 200 or 204, but was " + response.getStatusCode());
    }

    @Test(description = "Delete admin user by supervisor")
    public void deleteAdminUserBySupervisorTest() {
        logStep("Creating an admin user to be deleted by supervisor");

        var createRequest = TestDataFactory.createValidAdminPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Deleting admin user by supervisor: " + createdPlayer.getId());

        var deleteRequest = TestDataFactory.createPlayerDeleteRequest(createdPlayer.getId());
        var response = PlayerControllerClient.deletePlayer(TestDataFactory.getSupervisorLogin(), deleteRequest);

        logVerification("Supervisor should be able to delete admin user");
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 204,
                          "Status code should be 200 or 204, but was " + response.getStatusCode());
    }

    @Test(description = "Verify player count decreases after deletion")
    public void verifyPlayerCountAfterDeletionTest() {
        logStep("Getting initial player count");

        var initialResponse = PlayerControllerClient.getAllPlayers();
        var initialCount = PlayerControllerClient.parseGetAllResponse(initialResponse).getPlayers().size();

        logStep("Creating a player to delete");
        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Deleting the player");
        var deleteRequest = TestDataFactory.createPlayerDeleteRequest(createdPlayer.getId());
        var deleteResponse = PlayerControllerClient.deletePlayer(TestDataFactory.getSupervisorLogin(), deleteRequest);

        Assert.assertTrue(deleteResponse.getStatusCode() == 200 || deleteResponse.getStatusCode() == 204,
                          "Delete should be successful");

        logStep("Verifying player count after deletion");
        var finalResponse = PlayerControllerClient.getAllPlayers();
        var finalCount = PlayerControllerClient.parseGetAllResponse(finalResponse).getPlayers().size();

        logVerification("Player count should be the same as initial count");
        Assert.assertEquals(finalCount, initialCount, "Player count should return to initial count after deletion");
    }

    @Test(description = "Delete non-existent player")
    public void deleteNonExistentPlayerTest() {
        logStep("Attempting to delete non-existent player");

        var nonExistentId = 99999L;

        var deleteRequest = TestDataFactory.createPlayerDeleteRequest(nonExistentId);
        var response = PlayerControllerClient.deletePlayer(TestDataFactory.getSupervisorLogin(), deleteRequest);

        logVerification("Should return error for non-existent player");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Delete player with null ID")
    public void deletePlayerWithNullIdTest() {
        logStep("Attempting to delete player with null ID");

        var deleteRequest = TestDataFactory.createPlayerDeleteRequest(null);
        var response = PlayerControllerClient.deletePlayer(TestDataFactory.getSupervisorLogin(), deleteRequest);

        logVerification("Should return error for null player ID");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Delete player by regular user (should fail)")
    public void deletePlayerByUserTest() {
        logStep("Creating players for permission test");

        var userRequest = TestDataFactory.createValidPlayerRequest();
        var userResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), userRequest);
        var regularUser = PlayerControllerClient.parseCreateResponse(userResponse);

        var targetRequest = TestDataFactory.createValidPlayerRequest();
        var targetResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), targetRequest);
        var targetPlayer = PlayerControllerClient.parseCreateResponse(targetResponse);

        logStep("Attempting to delete player by regular user");

        var deleteRequest = TestDataFactory.createPlayerDeleteRequest(targetPlayer.getId());
        var response = PlayerControllerClient.deletePlayer(regularUser.getLogin(), deleteRequest);

        logVerification("Regular user should not be able to delete other players");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Delete same player twice")
    public void deleteSamePlayerTwiceTest() {
        logStep("Creating a player to delete twice");

        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("First deletion of player: " + createdPlayer.getId());

        var deleteRequest = TestDataFactory.createPlayerDeleteRequest(createdPlayer.getId());
        var firstDeleteResponse =
                PlayerControllerClient.deletePlayer(TestDataFactory.getSupervisorLogin(), deleteRequest);

        Assert.assertTrue(firstDeleteResponse.getStatusCode() == 200 || firstDeleteResponse.getStatusCode() == 204,
                          "First deletion should be successful");

        logStep("Second deletion of the same player");

        var secondDeleteResponse =
                PlayerControllerClient.deletePlayer(TestDataFactory.getSupervisorLogin(), deleteRequest);

        logVerification("Second deletion should return error");
        Assert.assertTrue(secondDeleteResponse.getStatusCode() >= 400,
                          "Second deletion should return error, but was " + secondDeleteResponse.getStatusCode());
    }

}