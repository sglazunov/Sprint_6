package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FaqTest {

    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        driver = "firefox".equalsIgnoreCase(System.getProperty("browser"))
                ? new FirefoxDriver() : new ChromeDriver();

        driver.manage().window().maximize();

        mainPage = new MainPage(driver);

        mainPage.open("https://qa-scooter.praktikum-services.ru/");
    }

    @ParameterizedTest
    @CsvSource({
            "0, 'Сутки — 400 рублей. Оплата курьеру — наличными или картой.'",

            "1, 'Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.'",

            "2, 'Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.'",

            "3, 'Только начиная с завтрашнего дня. Но скоро станем расторопнее.'",

            "4, 'Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.'",

            "5, 'Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.'",

            "6, 'Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.'",

            "7, 'Да, обязательно. Всем самокатов! И Москве, и Московской области.'"
    })
    void testFaqAccordion(int questionIndex, String expectedAnswer) {

        // Нажимаем на вопрос
        mainPage.clickFaqQuestion(questionIndex);

        // Получаем фактический ответ
        String actualAnswer = mainPage.getFaqAnswerText(questionIndex);

        // Сравниваем ожидаемый и фактический ответы
        assertEquals(
                expectedAnswer,
                actualAnswer,
                "Ответ на вопрос " + questionIndex
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}