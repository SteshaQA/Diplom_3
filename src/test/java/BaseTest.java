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
//        WebDriverManager.chromedriver().setup();
//    //    driver = new ChromeDriver(); раскоментить
//
//
//        System.setProperty("webdriver.chrome.driver", "C:/Users/User/yandexdriver.exe");
//
//        ChromeOptions options = new ChromeOptions();
//        options.setBinary("C:/Users/User/AppData/Local/Yandex/YandexBrowser/Application/browser.exe");
//        options.addArguments("--remote-allow-origins=*");
//        options.addArguments("--no-sandbox");
//        options.addArguments("--disable-dev-shm-usage");
//        options.addArguments("--disable-blink-features=AutomationControlled");
//        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
//
//        driver = new ChromeDriver(options);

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
