package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pageobjects.AboutRentPage;
import pageobjects.ForWhomScooterPage;
import pageobjects.MainPage;
import pageobjects.OrderConfirmationPage;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class OrderTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        // Для Chrome:
        //WebDriverManager.chromedriver().setup();
        // driver = new ChromeDriver();

        // Для Firefox:
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    }

    @ParameterizedTest
    @CsvSource({
            "top, Иван, Иванов, Москва, Черкизовская, 79991112233, 01.05.2026, сутки, black, Жду заказ",
            "bottom, Петр, Петров, Химки, Сокольники, 79995554433, 10.05.2026, двое суток, grey, Быстрее"
    })
        public void testOrderFlow(String buttonLocation, String name, String  lastName, String address,
                String stationName, String phone, String date, String period, String color, String comment) {

            MainPage mainPage = new MainPage(driver);
                mainPage.open();
                mainPage.clickCookieButton();

                if ("top".equals(buttonLocation)) {
                    mainPage.clickOrderTopButton();
                } else {
                    mainPage.scrollToListOfQuestions(); // Скроллим вниз к кнопке
                    mainPage.clickOrderBottomButton();
                }

            ForWhomScooterPage forWhomScooterPage = new ForWhomScooterPage(driver);
                forWhomScooterPage.isPageOpenedScooterForm();
                forWhomScooterPage.enterFirstName(name);
                forWhomScooterPage.enterLastName(lastName);
                forWhomScooterPage.enterAddress(address);
                forWhomScooterPage.selectMetroStation(stationName);
                forWhomScooterPage.enterPhoneNumber(phone);
                forWhomScooterPage.clickNextButton();

            AboutRentPage aboutRentPage = new AboutRentPage(driver);
                aboutRentPage.isPageOpened();
                aboutRentPage.enterDeliveryDate(date);
                aboutRentPage.selectRentalPeriod(period);
                    if ("black".equals(color)) {
                        aboutRentPage.selectBlackColor();
                    } else {
                        aboutRentPage.selectGreyColor();
                    }
                aboutRentPage.enterComment(comment);
                aboutRentPage.clickOrderButton();


            OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage(driver);
                orderConfirmationPage.isConfirmPageOpened();
                orderConfirmationPage.clickConfirmButton();

            assertTrue(orderConfirmationPage.isOrderSuccessDisplayed(), "Успешно");
        }

            @AfterEach
            public void teardown() {
                driver.quit();
            }


}