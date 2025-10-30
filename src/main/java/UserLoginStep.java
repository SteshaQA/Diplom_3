import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserLoginStep {

    public static final String PATH_LOGIN = "/api/auth/login";

    @Step("Send POST request to api/auth/login - login courier")
    public static Response loginUser(UserLoginModel loginModel){
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(loginModel)
                .when()
                .post(PATH_LOGIN)
                .then()
                .log().all()
                .extract().response();
    }
}
