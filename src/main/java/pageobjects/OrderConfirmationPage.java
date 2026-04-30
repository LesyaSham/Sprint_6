package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderConfirmationPage {
    private WebDriver driver;

    //Заголовок "Хотите оформить заказ?"
    private By confirmationHeader =
            By.xpath(".//div[text() = 'Хотите оформить заказ?']");

    //Кнопка Да
    private By confirmButton =
            By.xpath(".//button[text() = 'Да']");

    // Окно Заказ оформлен (проверка результата)
    private By orderSuccessMessage = By.xpath(".//div[contains(text(), 'Заказ оформлен')]");


    public OrderConfirmationPage (WebDriver driver) {
        this.driver = driver;
    }


    public void isConfirmPageOpened() {
        driver.findElement(confirmationHeader).isDisplayed();
    }


    public void clickConfirmButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(confirmButton));
        driver.findElement(confirmButton).click();
    }


    public boolean  isOrderSuccessDisplayed() {
        return driver.findElement(orderSuccessMessage).isDisplayed();
    }
}
