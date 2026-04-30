package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private final String URL = "https://qa-scooter.education-services.ru/";
    private WebDriver driver;

    // Локатор кнопки "Да все привыкли" (куки)
    private By cookieButton =
            By.id("rcc-confirm-button");

    //Кнопка Заказать первая
    private By orderTopButton =
            By.xpath("(.//button[text()='Заказать'])[1]");

    //Кнопка Заказать вторая
    private By orderBottomButton =
            By.xpath("(.//button[text()='Заказать'])[2]");

    //Список вопросов
   private By faqQuestions =
            By.xpath(".//div[starts-with(@id,'accordion__heading-')]");

    //Список ответов
    private By faqAnswers =
            By.xpath(".//div[starts-with(@id,'accordion__panel-')]");


    public MainPage (WebDriver driver) {
        this.driver = driver;

    }
    public void open (){
        driver.get(URL);
    }

    public void clickCookieButton() {
        driver.findElement(cookieButton).click();
    }

    public void clickOrderTopButton() {
        driver.findElement(orderTopButton).click();
    }

    public void clickOrderBottomButton () {
        driver.findElement(orderBottomButton).click();
    }

    public void scrollToListOfQuestions(){
        WebElement element = driver.findElement(faqQuestions);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public void clickQuestion(int index) {
        WebElement question = driver.findElements(faqQuestions).get(index);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(question));

        question.click();
    }

    public String getAnswer(int index) {
        WebElement answerElement = driver.findElements(faqAnswers).get(index);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(answerElement));

        return answerElement.getText();
    }
}
