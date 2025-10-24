import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_ACCEPTED;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    public static final String BASE_URI = "https://stellarburgers.education-services.ru/";

    private static UserModel newUser;
    private static String accessToken;
    private static Response response;

    @BeforeClass
    public static void setUp(){

        RestAssured.baseURI = BASE_URI;

        newUser = new UserModel(TestData.EMAIL, TestData.PASSWORD, TestData.NAME);
        response = UserCreateStep.createUser(newUser);
        accessToken = response.jsonPath().getString("accessToken").replace("Bearer ", "");
    }

    @Test
    //можно успешно авторизоваться по кнопке «Войти в аккаунт» на главной странице
    public void loginMainPageInputButtonSuccess() {
        registerPage.openPage();
        registerPage.clickInputButtonOnMainPage();
        registerPage.fillLoginEmail(TestData.EMAIL);
        registerPage.fillLoginPassword(TestData.PASSWORD);
        registerPage.clickInputButtonAfterLogin();
        assertTrue("Авторизация не удалась - заголовок главной страницы не отобразился",
                registerPage.waitOfBurgerHeader() && registerPage.getBurgerHeader().isDisplayed());
    }

    @Test
    //можно успешно авторизоваться через кнопку «Личный кабинет»
    public void loginMainPageProfileSuccess() {
        registerPage.openPage();
        registerPage.clickProfileButton();
        registerPage.fillLoginEmail(TestData.EMAIL);
        registerPage.fillLoginPassword(TestData.PASSWORD);
        registerPage.clickInputButtonAfterLogin();
        assertTrue("Авторизация не удалась - заголовок главной страницы не отобразился",
                registerPage.waitOfBurgerHeader() && registerPage.getBurgerHeader().isDisplayed());
    }
    @Test
    //можно успешно авторизоваться через кнопку в форме регистрации;
    public void loginRegisterPageSuccess() {
        registerPage.openPage();
        registerPage.clickInputButtonOnMainPage();
        registerPage.clickRegisterButton();
        registerPage.clickRegisterInputButton();
        registerPage.fillLoginEmail(TestData.EMAIL);
        registerPage.fillLoginPassword(TestData.PASSWORD);
        registerPage.clickInputButtonAfterLogin();
        assertTrue("Авторизация не удалась - заголовок главной страницы не отобразился",
                registerPage.waitOfBurgerHeader() && registerPage.getBurgerHeader().isDisplayed());
    }

    @Test
    //можно успешно авторизоваться через кнопку восстановления пароля;
    public void loginRecoveryPasswordSuccess() {
        registerPage.openPage();
        registerPage.clickInputButtonOnMainPage();
        registerPage.clickRecoveryPassword();
        registerPage.clickRegisterInputButton();
        registerPage.fillLoginEmail(TestData.EMAIL);
        registerPage.fillLoginPassword(TestData.PASSWORD);
        registerPage.clickInputButtonAfterLogin();
        assertTrue("Авторизация не удалась - заголовок главной страницы не отобразился",
                registerPage.waitOfBurgerHeader() && registerPage.getBurgerHeader().isDisplayed());
    }

    @AfterClass
    public static void deleteUser(){
        try {
            if (response != null) {
                UserDeleteStep.deleteUser(accessToken)
                        .then()
                        .statusCode(HTTP_ACCEPTED)
                        .body("success", equalTo(true));
            }
        } catch (Exception e) {
            System.out.println("Пользователь не был создан");
        }
    }
}