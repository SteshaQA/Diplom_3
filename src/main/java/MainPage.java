import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class MainPage {
    private WebDriver driver;

    private By bunButton = By.xpath("//span[text()='Булки']/..");
    private By sauceButton = By.xpath("//span[text()='Соусы']/..");
    private By fillingButton = By.xpath("//span[text()='Начинки']/..");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("клик на вкладку Булки")
    public void clickBunButton() {
        driver.findElement(bunButton).click();
    }
    @Step("клик на вкладку Соусы")
    public void clickSauceButton() {
        driver.findElement(sauceButton).click();
    }
    @Step("клик на вкладку Начинки")
    public void clickFillingButton() {
        driver.findElement(fillingButton).click();
    }

    public WebElement getBunButton() {
        return driver.findElement(bunButton);
    }
    public WebElement getSauceButton() {
        return driver.findElement(sauceButton);
    }
    public WebElement getFillingButton() {
        return driver.findElement(fillingButton);
    }


    @Step("Явная задержка {seconds} секунд")
    public void explicitDelay(Integer waitSeconds) {
        try {
            Thread.sleep(waitSeconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        }
    }
}
