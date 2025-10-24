import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.Test;
import static org.junit.Assert.assertEquals;


//Ошибки для поля "Пароль"
@RunWith(Parameterized.class)
public class ParametrizedTestIncorrectPassword extends BaseTest {
    private final String passwordInput;
    private final boolean expected;

    public ParametrizedTestIncorrectPassword(String passwordInput, boolean expected) {
        this.passwordInput = passwordInput;
        this.expected = expected;
    }

    @Parameterized.Parameters
    public static Object[] getInputPassword() {
        return new Object[][]{
                {"", true},  //0 символов (невалидно)
                {TestData.getPassword().substring(0, 1), true},       //1 символ (невалидно)
                {TestData.getPassword().substring(0, 2), true},       //2 символа (невалидно)
                {TestData.getPassword().substring(0, 3), true},      //3 символа (невалидно)
                {TestData.getPassword().substring(0, 4), true},    //4 символа (невалидно)
                {TestData.getPassword().substring(0, 5), true},    //5 символов (невалидно)
                {TestData.getPassword().substring(0, 6), false},    //6 символов (валидно)
                {TestData.getPassword().substring(0, 7), false},    //7 символов (валидно)
                {TestData.getPassword(), false},    //8 символов (валидно)
        };
    }

    @Test
    public void registerSuccess() {
        registerPage.openPage();
        registerPage.clickProfileButton();
        registerPage.clickRegisterButton();
        registerPage.fillNameField(TestData.getName());
        registerPage.fillEmailField(TestData.getEmail());
        registerPage.fillPasswordField(passwordInput);
        registerPage.clickRegisterButtonAfterFields();
        assertEquals("Текст ошибки - \"Некорректный пароль\" не отобразился", expected,
                registerPage.waitOfincorrectPassword() && registerPage.getIncorrectPassword().isDisplayed());
    }
}



