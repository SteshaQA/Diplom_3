import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    public static final String URL = "https://stellarburgers.education-services.ru/";
    private WebDriver driver;

    private By profileButton = By.xpath("//*[text() = 'Личный Кабинет']");
    private By registerInputButton = By.xpath("//*[@class = 'Auth_link__1fOlj' and text() = 'Войти']");
    private By inputButtonOnMainPage = By.xpath("//*[@class = 'button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_large__G21Vg']");
    private By registerButton = By.xpath("//*[@class = 'Auth_link__1fOlj' and text() = 'Зарегистрироваться']");
    private By registerName = By.xpath("//*[@class ='Auth_fieldset__1QzWN mb-6'][1]//input");
    private By registerEmail = By.xpath("//*[@class ='Auth_fieldset__1QzWN mb-6'][2]//input");
    private By loginEmail = By.xpath("//*[@class ='Auth_fieldset__1QzWN mb-6'][1]//input");
    private By registerPassword = By.xpath("//*[@class = 'input pr-6 pl-6 input_type_password input_size_default']/input");
    private By loginPassword = By.xpath("//input[@type='password']");
    private By registerButtonAfterFields = By.xpath("//*[@class = 'button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_medium__3zxIa' and text() = 'Зарегистрироваться']");
    private By inputButtonAfterLogin = By.xpath("//*[@class = 'button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_medium__3zxIa' and text() = 'Войти']");
    public By inputHeader  = By.xpath("//*[@class = 'Auth_login__3hAey']//*[text() = 'Вход']");
    public By incorrectPassword  = By.xpath("//*[@class = 'input__error text_type_main-default' and text() = 'Некорректный пароль']");
    public By burgerHeader  = By.xpath("//*[@class = 'text text_type_main-large mb-5 mt-10' and text() = 'Соберите бургер']");
    public By recoveryPassword  = By.xpath("//*[@href = '/forgot-password']");


    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("открываем главную страницу")
    public void openPage() {
        driver.get(URL);
    }

    public WebElement getInputHeader() {
        return driver.findElement(inputHeader);
    }
    public WebElement getIncorrectPassword() {
        return driver.findElement(incorrectPassword);
    }
    public WebElement getBurgerHeader() {
        return driver.findElement(burgerHeader);
    }
    @Step("вводим логин для авторизации")
    public void fillLoginEmail(String name) {
        driver.findElement(loginEmail).sendKeys(name);
    }
    @Step("клик на кнопку личный кабинет")
    public void clickProfileButton() {
        driver.findElement(profileButton).click();
    }
    @Step("клик на кнопку регистрации")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }
    @Step("клик на кнопку Войти на странице регистрации")
    public void clickRegisterInputButton() {
        driver.findElement(registerInputButton).click();
    }
    @Step("вводим имя пользователя для регистрации")
    public void fillNameField(String name) {
        driver.findElement(registerName).sendKeys(name);
    }
    @Step("вводим email пользователядля регистрации")
    public void fillEmailField(String email) {
        driver.findElement(registerEmail).sendKeys(email);
    }
    @Step("вводим пароль пользователя для регистрации")
    public void fillPasswordField(String password) {
        driver.findElement(registerPassword).sendKeys(password);
    }
    @Step("вводим пароль для авторизации")
    public void fillLoginPassword(String password) {
        driver.findElement(loginPassword).sendKeys(password);
    }
    @Step("клик на кнопку Зарегистрироваться после полей")
    public void clickRegisterButtonAfterFields() {
        driver.findElement(registerButtonAfterFields).click();
    }
    @Step("клик на кнопку Войти на главной странице")
    public void clickInputButtonOnMainPage() {
        driver.findElement(inputButtonOnMainPage).click();
    }
    @Step("клик на кнопку Войти после авторизации")
    public void clickInputButtonAfterLogin() {
        driver.findElement(inputButtonAfterLogin).click();
    }
    @Step("клик на кнопку Восстановить пароль")
    public void clickRecoveryPassword() {
        driver.findElement(recoveryPassword).click();
    }
    @Step("дождаться текста Вход")
    public boolean waitOfInputTime() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(ExpectedConditions.visibilityOfElementLocated(inputHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    @Step("дождаться текста Некорректный пароль")
    public boolean waitOfincorrectPassword(){
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(incorrectPassword));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    @Step("дождаться текста Соберите бургер")
    public boolean waitOfBurgerHeader(){
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(burgerHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}

