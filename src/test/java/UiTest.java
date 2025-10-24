import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class UiTest extends BaseTest {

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
}