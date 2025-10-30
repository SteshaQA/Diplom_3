import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.yandex.practicum.helpers.DriverHelper;

import java.io.IOException;

public class BaseTest {
    WebDriver driver;
    RegisterPage registerPage;
    MainPage mainPage;

    @Before
    public void startUp() throws IOException {
        DriverHelper driverHelper = new DriverHelper();
        driver = driverHelper.initDriver();

        registerPage = new RegisterPage(driver);
        mainPage = new MainPage(driver);
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
