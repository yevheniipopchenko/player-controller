package com.playercontroller.client;

import com.playercontroller.models.*;
import com.playercontroller.utils.Endpoints;
import com.playercontroller.utils.enums.Params;
import com.playercontroller.utils.UtilityClass;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public final class PlayerControllerClient {

    private PlayerControllerClient() {
        UtilityClass.getException();
    }

    private static RequestSpecification getBaseRequestSpec() {
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .build();
    }

    @Step
    public static Response createPlayer(String editor, PlayerCreateRequest request) {
        var specBuilder = new RequestSpecBuilder();

        specBuilder.addParam(Params.age.name(), request.getAge());
        specBuilder.addParam(Params.gender.name(), request.getGender());
        specBuilder.addParam(Params.login.name(), request.getLogin());
        specBuilder.addParam(Params.role.name(), request.getRole());
        specBuilder.addParam(Params.screenName.name(), request.getScreenName());
        
        if (request.getPassword() != null) {
            specBuilder.addParam(Params.password.name(), request.getPassword());
        }

        return given()
                .spec(getBaseRequestSpec())
                .spec(specBuilder.build())
                .when()
                .get(String.format(Endpoints.PLAYER_CREATE, editor))
                .then()
                .extract()
                .response();

    }

    @Step
    public static Response getPlayer(PlayerGetRequest request) {
        return given()
                .spec(getBaseRequestSpec())
                .body(request)
                .when()
                .post(Endpoints.PLAYER_GET)
                .then()
                .extract()
                .response();

    }

    @Step
    public static Response getAllPlayers() {
        return  given()
                .spec(getBaseRequestSpec())
                .when()
                .get(Endpoints.PLAYER_GET_ALL)
                .then()
                .extract()
                .response();

    }

    @Step
    public static Response updatePlayer(String editor, Long playerId, PlayerUpdateRequest request) {
        return given()
                .spec(getBaseRequestSpec())
                .body(request)
                .when()
                .patch(String.format(Endpoints.PLAYER_UPDATE, editor, playerId))
                .then()
                .extract()
                .response();
    }

    @Step
    public static Response deletePlayer(String editor, PlayerDeleteRequest request) {
        return given()
                .spec(getBaseRequestSpec())
                .body(request)
                .when()
                .delete(String.format(Endpoints.PLAYER_DELETE, editor))
                .then()
                .extract()
                .response();

    }

    public static <T> T parseResponse(Response response, Class<T> responseClass) {
        return response.as(responseClass);
    }

    public static PlayerCreateResponse parseCreateResponse(Response response) {
        return parseResponse(response, PlayerCreateResponse.class);
    }

    public static PlayerGetResponse parseGetResponse(Response response) {
        return parseResponse(response, PlayerGetResponse.class);
    }

    public static PlayerUpdateResponse parseUpdateResponse(Response response) {
        return parseResponse(response, PlayerUpdateResponse.class);
    }

    public static PlayerGetAllResponse parseGetAllResponse(Response response) {
        return parseResponse(response, PlayerGetAllResponse.class);
    }
}