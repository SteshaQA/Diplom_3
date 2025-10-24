import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {
    private WebDriver driver;

    private By bunButton = By.xpath("//*[@style= 'display: flex;']/div[1]");
    private By sauceButton = By.xpath("//*[@style= 'display: flex;']/div[2]");
    private By fillingButton = By.xpath("//*[@style= 'display: flex;']/div[3]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickBunButton() {
        driver.findElement(bunButton).click();
    }
    public void clickSauceButton() {
        driver.findElement(sauceButton).click();
    }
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
}
