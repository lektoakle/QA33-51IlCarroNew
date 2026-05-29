package manager;

import models.Car;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HelperCar extends HelperBase {
    public HelperCar(WebDriver wd) {
        super(wd);
    }

    public void openCarForm() {
        click(By.xpath("//a[text()=' Let the car work ']"));
    }

    public void fillCarForm(Car car) {
        type(By.id("pickUpPlace"), car.getLocation());
        click(By.xpath("//*[text()='OK']"));
        type(By.id("make"), car.getManufacture());
        type(By.id("model"), car.getModel());
        type(By.id("year"), car.getYear());
        select(By.id("fuel"), car.getFuel());
        type(By.id("seats"), String.valueOf(car.getSeats()));
        type(By.id("class"), car.getCarClass());
        type(By.id("serialNumber"), car.getCarRegNumber());
        //type(By.id("price"),String.valueOf(car.getPrice()));
        type(By.id("price"), car.getPrice() + "");
        type(By.id("about"), car.getAbout());

    }

    private void select(By locator, String option) {
        Select select = new Select(wd.findElement(locator));
        select.selectByValue(option);

        //Gas
//        select.selectByIndex(5);
//        select.selectByValue("Gas");
//        select.selectByVisibleText(" Gas ");
    }

    public void submitCarForm() {
        JavascriptExecutor js = (JavascriptExecutor) wd;
        js.executeScript("document.querySelector(\"button[type='submit']\").removeAttribute(\"disabled\")");

        click(By.xpath("//button[@type='submit']"));


    }

    public void attachPhoto(String link) {
        wd.findElement(By.cssSelector("#photos")).sendKeys(link);
    }

    public void scrollDown(By locator) {
        WebElement element = wd.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) wd;
// Scrolls until the element is visible
        js.executeScript("arguments[0].scrollIntoView(true);", element);

    }

    public void searchCurrentMonth(String city, String dateStart, String dateEnd) {
        typeCity(city);
        click(By.id("dates"));
        String from = dateStart.split("/")[1];
        By fromLocator = By.xpath(
                "//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + from + "']");

        click(fromLocator);
        String to = dateEnd.split("/")[1];
        By toLocator = By.xpath(
                "//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + to + "']");

        click(toLocator);

    }


    private void typeCity(String city) {
        type(By.id("city"), city);
        click(By.id("city-suggestions"));


    }

    public void searchCurrentYear(String city, String dateStart, String dateEnd) {
        typeCity(city);
        click(By.id("dates"));

        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        int day = now.getDayOfMonth();

        LocalDate from = LocalDate.parse(dateStart, DateTimeFormatter.ofPattern("M/d/yyyy"));
        LocalDate to = LocalDate.parse(dateEnd, DateTimeFormatter.ofPattern("M/d/yyyy"));

        int diffMonth = from.getMonthValue() - month;

        clickNextMonthBtn(diffMonth);

        By fromDayLocator = By.xpath(
                "//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + from.getDayOfMonth() + "']");

        click(fromDayLocator);
        diffMonth = to.getMonthValue() - from.getMonthValue();

        clickNextMonthBtn(diffMonth);

        By toDayLocator = By.xpath(
                "//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + to.getDayOfMonth() + "']");

        click(toDayLocator);


    }

    private void clickNextMonthBtn(int diffMonth) {
        for (int i = 0; i < diffMonth; i++) {
            click(By.cssSelector(".rdrNextPrevButton.rdrNextButton"));

        }
    }

    public boolean isListOfCarDisplayed() {
        return isElementPresent(By.cssSelector("a.car-container"));
    }

    public void searchAnyPeriod(String city, String dateStart, String dateEnd) {
        typeCity(city);
        click(By.id("dates"));

        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        int day = now.getDayOfMonth();

        LocalDate from = LocalDate.parse(dateStart, DateTimeFormatter.ofPattern("M/d/yyyy"));
        LocalDate to = LocalDate.parse(dateEnd, DateTimeFormatter.ofPattern("M/d/yyyy"));


        pickYear(from.getYear());
//        int diffMonth = from.getMonthValue() - month;
//        clickNextMonthBtn(diffMonth);
        pickMonth(from.getMonthValue());
        By fromDayLocator = By.xpath(
                "//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + from.getDayOfMonth() + "']");
        click(fromDayLocator);

        pickYear(to.getYear());
        pickMonth(to.getMonthValue());
//        diffMonth = to.getMonthValue() - from.getMonthValue();
//
//        clickNextMonthBtn(diffMonth);
        By toDayLocator = By.xpath(
                "//button[not(contains(@class, 'rdrDayPassive'))][not(contains(@class, 'rdrDayDisabled'))]//span[text()='" + to.getDayOfMonth() + "']");

        click(toDayLocator);

    }


    private void pickMonth(int month) {

        click(By.cssSelector("span.rdrMonthPicker"));
        click(By.xpath("//span[@class='rdrMonthPicker']//option[@value='" + (month-1) + "']"));


    }

    private void pickYear(int year) {

        click(By.cssSelector("span.rdrYearPicker"));

        click(By.xpath("//span[@class='rdrYearPicker']//option[@value='" + year + "']"));


    }
}
