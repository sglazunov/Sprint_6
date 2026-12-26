package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.MainPage;
import pages.OrderPage;
import pages.OrderSuccessPage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {

    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;
    private OrderSuccessPage successPage;

    @BeforeEach
    void setUp() {
        driver = "firefox".equalsIgnoreCase(System.getProperty("browser"))
                ? new FirefoxDriver() : new ChromeDriver();

        driver.manage().window().maximize();

        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        successPage = new OrderSuccessPage(driver);

        mainPage.open("https://qa-scooter.praktikum-services.ru/");
    }

    @ParameterizedTest
    @CsvSource({
            "top, 'Иван', 'Иванов', 'Москва, ул. Ленина, 1', 'Лубянка', '+79991234567', 2, 0, 'black', 'Позвонить заранее'",

            "bottom, 'Пётр', 'Петров', 'Москва, пр. Мира, 10', 'Курская', '+79997654321', 3, 1, 'grey', 'Оставить у подъезда'"
    })
    void testPositiveOrderScenario(
            String entryPoint,
            String name,
            String surname,
            String address,
            String metro,
            String phone,
            int days,
            int rentalIndex,
            String color,
            String comment) {

        // Выбор точки входа в оформление заказа
        if ("top".equals(entryPoint)) {
            mainPage.clickOrderButtonTop();
        } else {
            mainPage.clickOrderButtonBottom();
        }

        // Заполнение формы «Для кого самокат»
        orderPage.fillFirstName(name);
        orderPage.fillSurname(surname);
        orderPage.fillAddress(address);
        orderPage.selectMetro(metro);
        orderPage.fillPhone(phone);

        // Переход к следующему шагу
        orderPage.clickNext();

        // Формирование даты доставки
        orderPage.fillDeliveryDate(
                LocalDate.now()
                        .plusDays(days)
                        .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
        );

        // Выбор срока аренды
        orderPage.selectRentalPeriod(rentalIndex);

        // Выбор цвета самоката
        if ("black".equals(color)) {
            orderPage.selectBlackPearl();
        } else {
            orderPage.selectGreyDespair();
        }

        // Ввод комментария для курьера
        orderPage.fillComment(comment);

        // Оформление заказа
        orderPage.clickOrder();

        // Подтверждение заказа
        orderPage.confirmOrder();

        // Проверка успешного оформления заказа
        assertTrue(
                successPage.isSuccessModalDisplayed(),
                "Модальное окно успешного заказа не отображается"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}