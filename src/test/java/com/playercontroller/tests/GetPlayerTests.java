package com.playercontroller.tests;

import com.playercontroller.client.PlayerControllerClient;
import com.playercontroller.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetPlayerTests extends BaseTest {

    @Test(description = "Get player by ID")
    public void getPlayerByIdTest() {
        logStep("First create a player to get its ID");

        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        var getRequest = TestDataFactory.createPlayerGetRequest(createdPlayer.getId());
        var response = PlayerControllerClient.getPlayer(getRequest);

        logVerification("Response status should be 200 and contain correct player data");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var playerResponse = PlayerControllerClient.parseGetResponse(response);
        Assert.assertEquals(playerResponse.getId(), createdPlayer.getId(), "Player ID should match");
        Assert.assertEquals(playerResponse.getLogin(), createdPlayer.getLogin(), "Login should match");
    }

    @Test(description = "Get player with non-existent ID")
    public void getPlayerWithNonExistentIdTest() {
        logStep("Getting player with non-existent ID");

        var nonExistentId = 999999999L;

        var getRequest = TestDataFactory.createPlayerGetRequest(nonExistentId);
        var response = PlayerControllerClient.getPlayer(getRequest);

        logVerification("Response status should indicate player not found");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Get player with null ID")
    public void getPlayerWithNullIdTest() {
        logStep("Getting player with null ID");

        var getRequest = TestDataFactory.createPlayerGetRequest(null);
        var response = PlayerControllerClient.getPlayer(getRequest);

        logVerification("Response status should indicate bad request");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

    @Test(description = "Get player with negative ID")
    public void getPlayerWithNegativeIdTest() {
        logStep("Getting player with negative ID");

        var negativeId = -1L;

        var getRequest = TestDataFactory.createPlayerGetRequest(negativeId);
        var response = PlayerControllerClient.getPlayer(getRequest);

        logVerification("Response status should indicate bad request or not found");
        Assert.assertTrue(response.getStatusCode() >= 400,
                          "Status code should indicate error, but was " + response.getStatusCode());
    }

}