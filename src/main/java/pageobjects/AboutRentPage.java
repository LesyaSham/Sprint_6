package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AboutRentPage {
    private WebDriver driver;

    //Заголовок "Про аренду"
    private By pageHeader =
            By.xpath(".//div[text() = 'Про аренду']");

    //Поле Когда привезти
    private By deliveryDateInput =
            By.xpath(".//input[@placeholder = '* Когда привезти самокат']");

    //Выпадающий список Срок аренды
    private By rentalPeriodDropdown =
            By.xpath(".//div[text() = '* Срок аренды']");


    //Чек-боксы в поле Цвет
    private By blackColorCheckbox =
            By.xpath(".//input[@id = 'black']");
    private By greyColorCheckbox =
            By.xpath(".//input[@id = 'grey']");

    //Поле комментарий -
    private By commentInput =
            By.xpath(".//input[@placeholder = 'Комментарий для курьера']");

    //Кнопка Заказать
    private By orderButton =
            By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text() = 'Заказать']");


    public AboutRentPage (WebDriver driver) {
        this.driver = driver;

    }
    public boolean isPageOpened() {
        return driver.findElement(pageHeader).isDisplayed();

    }
    public void enterDeliveryDate (String date) {
        driver.findElement(deliveryDateInput).sendKeys(date);
        driver.findElement(deliveryDateInput).sendKeys(Keys.ENTER);


    }
    public void selectRentalPeriod (String period) {
        driver.findElement(rentalPeriodDropdown).click();
        driver.findElement(By.xpath(".//div[text()='" + period + "']")).click();
    }


    public void selectBlackColor () {
        driver.findElement(blackColorCheckbox).click();
    }


    public void selectGreyColor () {
        driver.findElement(greyColorCheckbox).click();
    }


    public void enterComment(String comment) {
        driver.findElement(commentInput).sendKeys(comment);
    }


    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

}
