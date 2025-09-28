package com.playercontroller.tests;

import com.playercontroller.client.PlayerControllerClient;
import com.playercontroller.utils.TestDataFactory;
import com.playercontroller.utils.enums.Params;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetAllPlayersTests extends BaseTest {

    @Test(description = "Get all players")
    public void getAllPlayersTest() {
        logStep("Getting all players from the system");

        var response = PlayerControllerClient.getAllPlayers();

        logVerification("Response status should be 200 and contain players list");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var allPlayersResponse = PlayerControllerClient.parseGetAllResponse(response);
        Assert.assertNotNull(allPlayersResponse.getPlayers(), "Players list should not be null");
        Assert.assertTrue(allPlayersResponse.getPlayers().size() >= 2,
                          "Should contain at least default supervisor and admin users");
    }

    @Test(description = "Get all players after creating new player", dependsOnMethods = {"getAllPlayersTest"})
    public void getAllPlayersAfterCreatingPlayerTest() {
        logStep("Getting initial player count");

        var initialResponse = PlayerControllerClient.getAllPlayers();
        var initialCount = PlayerControllerClient.parseGetAllResponse(initialResponse).getPlayers().size();

        logStep("Creating new player");
        var createRequest = TestDataFactory.createValidPlayerRequest();
        var createResponse = PlayerControllerClient.createPlayer(TestDataFactory.getSupervisorLogin(), createRequest);
        var createdPlayer = PlayerControllerClient.parseCreateResponse(createResponse);

        logStep("Getting all players after creation");
        var afterResponse = PlayerControllerClient.getAllPlayers();

        logVerification("Player count should increase by 1");
        Assert.assertEquals(afterResponse.getStatusCode(), 200, "Status code should be 200");

        var afterPlayersResponse = PlayerControllerClient.parseGetAllResponse(afterResponse);
        var afterCount = afterPlayersResponse.getPlayers().size();

        Assert.assertEquals(afterCount, initialCount + 1, "Player count should increase by 1");

        var containsNewPlayer = afterPlayersResponse.getPlayers().stream()
                                                    .anyMatch(p -> p.getId().equals(createdPlayer.getId()));

        Assert.assertTrue(containsNewPlayer, "New player should be in the list");
    }

    @Test(description = "Get all players returns proper player structure")
    public void getAllPlayersStructureTest() {
        logStep("Getting all players and verifying response structure");

        var response = PlayerControllerClient.getAllPlayers();

        logVerification("Response should have proper structure with required fields");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");

        var allPlayersResponse = PlayerControllerClient.parseGetAllResponse(response);
        Assert.assertNotNull(allPlayersResponse.getPlayers(), "Players list should not be null");
        Assert.assertFalse(allPlayersResponse.getPlayers().isEmpty(), "Players list should not be empty");

        for (var player : allPlayersResponse.getPlayers()) {
            Assert.assertNotNull(player.getId(), "Player ID should not be null");
            Assert.assertNotNull(player.getAge(), "Player age should not be null");
            Assert.assertNotNull(player.getGender(), "Player gender should not be null");
            Assert.assertNotNull(player.getScreenName(), "Player screen name should not be null");

            Assert.assertTrue(player.getAge() >= 16 && player.getAge() <= 60,
                              "Player age should be between 16 and 60, but was " + player.getAge());

            Assert.assertTrue(Params.male.name().equals(player.getGender())
                                      || Params.female.name().equals(player.getGender()),
                              "Player gender should be 'male' or 'female', but was " + player.getGender());
        }
    }

}