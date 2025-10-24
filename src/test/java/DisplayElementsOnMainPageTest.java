import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DisplayElementsOnMainPageTest extends BaseTest {
    public static final String BASE_URI = "https://stellarburgers.education-services.ru/";

    @Test
    public void DisplayBunSuccess(){
        registerPage.openPage();
        mainPage.clickFillingButton();
        mainPage.clickBunButton();
        assertEquals("tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect", mainPage.getBunButton().getAttribute("class"));
    }

    @Test
    public void DisplaySauceSuccess(){
        registerPage.openPage();
        mainPage.clickSauceButton();
        assertEquals("tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect", mainPage.getSauceButton().getAttribute("class"));
    }

    @Test
    public void DisplayFillingSuccess(){
        registerPage.openPage();
        mainPage.clickFillingButton();
        assertEquals("tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect", mainPage.getFillingButton().getAttribute("class"));
    }
}
