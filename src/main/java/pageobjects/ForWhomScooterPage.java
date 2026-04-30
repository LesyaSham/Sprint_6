package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ForWhomScooterPage {
    private WebDriver driver;

    //Заголовок "Для кого самокат" -
    private By pageHeaderScooterForm =
            By.xpath(".//div[contains(.,'Для кого самокат')]");

    //Поле Имя
    private By firstNameInput =
            By.xpath(".//input[@placeholder = '* Имя']");

    //Поле Фамилия
    private By lastNameInput =
            By.xpath(".//input[@placeholder = '* Фамилия']");

    //Поле Адрес
    private By addressInput =
            By.xpath(".//input[@placeholder = '* Адрес: куда привезти заказ']");

    //Выпадающий список Станция метро
    private By metroStation =
            By.xpath(".//input[@placeholder = '* Станция метро'] ");

    //Поле Телефон
    private By phoneNumberInput =
            By.xpath(".//input[@placeholder = '* Телефон: на него позвонит курьер']");

    //Кнопка Далее
    private By nextButton =
            By.xpath(".//button[text() = 'Далее']");


    public ForWhomScooterPage (WebDriver driver) {
        this.driver = driver;
    }

    public void isPageOpenedScooterForm() {
        driver.findElement(pageHeaderScooterForm).isDisplayed();
    }


    public void  enterFirstName (String name) {
        driver.findElement(firstNameInput).sendKeys(name);
    }


    public void enterLastName (String lastName){
        driver.findElement(lastNameInput).sendKeys(lastName);
    }


    public void enterAddress (String address) {
        driver.findElement(addressInput).sendKeys(address);
    }


    public void selectMetroStation(String stationName) {
        driver.findElement(metroStation).click();
            By stationLocator = By.xpath(".//div[text()='" + stationName + "']");
                WebElement stationElement = driver.findElement(stationLocator);
                ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", stationElement);

        stationElement.click();
    }


    public void enterPhoneNumber (String phone) {
        driver.findElement(phoneNumberInput).sendKeys(phone);
    }


    public void clickNextButton () {
        driver.findElement(nextButton).click();
    }

}

