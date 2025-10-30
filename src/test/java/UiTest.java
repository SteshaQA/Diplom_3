import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_ACCEPTED;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.Assert.assertTrue;

public class UiTest extends BaseTest {
    public static final String BASE_URI = "https://stellarburgers.education-services.ru/";

    private UserLoginModel loginModel;
    private Response responseLogin;
    private String accessTokenLogin;

    @Test
    //можно успешно зарегистрироваться
    public void registerSuccess() {
        registerPage.openPage();
        registerPage.clickProfileButton();
        registerPage.clickRegisterButton();
        registerPage.fillNameField(TestData.NAME);
        registerPage.fillEmailField(TestData.EMAIL);
        registerPage.fillPasswordField(TestData.PASSWORD);
        registerPage.clickRegisterButtonAfterFields();
        assertTrue("Регистрация не удалась - заголовок входа не отобразился",
                registerPage.waitOfInputTime() && registerPage.getInputHeader().isDisplayed());
    }


    @After
    public void deleteUser(){
        RestAssured.baseURI = BASE_URI;
        loginModel = new UserLoginModel(TestData.EMAIL, TestData.PASSWORD);
        responseLogin = UserLoginStep.loginUser(loginModel);
        accessTokenLogin = responseLogin.jsonPath().getString("accessToken").replace("Bearer ", "");
        try {
            if (responseLogin != null) {
                UserDeleteStep.deleteUser(accessTokenLogin)
                        .then()
                        .statusCode(HTTP_ACCEPTED)
                        .body("success", equalTo(true));
            }
        } catch (Exception e) {
            System.out.println("Пользователь не был создан");
        }
    }
}