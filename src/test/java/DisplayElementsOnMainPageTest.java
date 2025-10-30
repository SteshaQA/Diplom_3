import org.junit.Test;


import static org.junit.Assert.assertEquals;

public class DisplayElementsOnMainPageTest extends BaseTest {
    private final Integer WAIT_TIME_SECONDS = 2;

    @Test
    public void DisplayBunSuccess(){
        registerPage.openPage();
        mainPage.clickFillingButton();
        mainPage.clickBunButton();
        mainPage.explicitDelay(WAIT_TIME_SECONDS);
        assertEquals("tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect", mainPage.getBunButton().getAttribute("class"));
    }

    @Test
    public void DisplaySauceSuccess(){
        registerPage.openPage();
        mainPage.clickSauceButton();
        mainPage.explicitDelay(WAIT_TIME_SECONDS);
        assertEquals("tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect", mainPage.getSauceButton().getAttribute("class"));
    }

    @Test
    public void DisplayFillingSuccess(){
        registerPage.openPage();
        mainPage.clickFillingButton();
        mainPage.explicitDelay(WAIT_TIME_SECONDS);
        assertEquals("tab_tab__1SPyG tab_tab_type_current__2BEPc pt-4 pr-10 pb-4 pl-10 noselect", mainPage.getFillingButton().getAttribute("class"));
    }
}
