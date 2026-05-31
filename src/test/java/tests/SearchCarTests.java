package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchCarTests extends TestBase {

    @Test
    public void searchCurrentMonthSuccess() {
        app.getHelperCar().searchCurrentMonth("Haifa", "5/29/2026", "5/31/2026");
        app.getHelperUser().submit();
        Assert.assertTrue(app.getHelperCar().isListOfCarDisplayed());

    }

    @Test
    public void searchCurrentYearSuccess() {
        app.getHelperCar().searchCurrentYear("Haifa", "10/29/2026", "12/16/2026");
        app.getHelperCar().submit();
        Assert.assertTrue(app.getHelperCar().isListOfCarDisplayed());
    }

    @Test
    public void searchAnyPeriodSuccess() {
        app.getHelperCar().searchAnyPeriod("Haifa", "12/29/2026", "1/16/2027");
        app.getHelperCar().submit();
        app.getHelperCar().pause(10000);
        Assert.assertTrue(app.getHelperCar().isListOfCarDisplayed());
    }

}
