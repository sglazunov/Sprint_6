package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ===== Форма «Для кого самокат» =====

    // Поле «Имя»
    private final By nameInput =
            By.cssSelector("input.Input_Responsible__1jDKN[placeholder*='Имя']");

    // Поле «Фамилия»
    private final By surnameInput =
            By.cssSelector("input.Input_Responsible__1jDKN[placeholder*='Фамилия']");

    // Поле «Адрес»
    private final By addressInput =
            By.cssSelector("input.Input_Responsible__1jDKN[placeholder*='Адрес']");

    // Поле «Станция метро»
    private final By metroInput =
            By.cssSelector("input.select-search__input");

    // Выпадающий список станций метро
    private final By metroDropdown =
            By.cssSelector("div.select-search__select");

    // Варианты станций метро
    private final By metroOptions =
            By.cssSelector("button.select-search__option");

    // Поле «Телефон»
    private final By phoneInput =
            By.cssSelector("input.Input_Responsible__1jDKN[placeholder*='Телефон']");

    // Кнопка «Далее»
    private final By nextButton =
            By.xpath("//button[contains(text(), 'Далее')]");

    // ===== Форма «Про аренду» =====

    // Поле «Когда привезти самокат»
    private final By deliveryDateInput =
            By.cssSelector("input[placeholder*='привезти']");

    // Выпадающий список срока аренды
    private final By rentalPeriodDropdown =
            By.cssSelector(".Dropdown-control");

    // Варианты срока аренды
    private final By rentalPeriodOptions =
            By.cssSelector("div.Dropdown-option");

    // Чекбокс «Чёрный жемчуг»
    private final By blackPearlCheckbox =
            By.id("black");

    // Чекбокс «Серая безысходность»
    private final By greyDespairCheckbox =
            By.id("grey");

    // Поле «Комментарий для курьера»
    private final By commentInput =
            By.cssSelector("input[placeholder*='Комментарий']");

    // Кнопка «Заказать» внутри формы
    private final By orderButton =
            By.xpath("//button[normalize-space()='Назад']/../button[normalize-space()='Заказать']");

    // Кнопка «Да» в окне подтверждения заказа
    private final By confirmButton =
            By.xpath("//button[normalize-space()='Да']");

    // Кнопка «Назад»
    private final By backButton =
            By.xpath("//button[contains(text(), 'Назад')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Ввод имени
    public void fillFirstName(String name) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(nameInput))
                .sendKeys(name);
    }

    // Ввод фамилии
    public void fillSurname(String surname) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(surnameInput))
                .sendKeys(surname);
    }

    // Ввод адреса
    public void fillAddress(String address) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(addressInput))
                .sendKeys(address);
    }

    // Выбор станции метро по названию
    public void selectMetro(String metroName) {

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(metroInput));

        input.click();
        input.sendKeys(metroName);

        By option = By.xpath(
                "//button[contains(@class, 'select-search__option') "
                        + "and normalize-space(.)='" + metroName + "']");

        wait.until(ExpectedConditions.refreshed(
                ExpectedConditions.elementToBeClickable(option))).click();
    }

    // Выбор станции метро по индексу
    public void selectMetroByIndex(int index) {
        wait.until(ExpectedConditions
                .elementToBeClickable(metroInput)).click();

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(metroDropdown));

        List<WebElement> options = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(metroOptions));

        options.get(index).click();
    }

    // Ввод номера телефона
    public void fillPhone(String phone) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(phoneInput))
                .sendKeys(phone);
    }

    // Нажатие на кнопку «Далее»
    public void clickNext() {
        wait.until(ExpectedConditions
                .elementToBeClickable(nextButton)).click();
    }

    // Ввод даты доставки
    public void fillDeliveryDate(String date) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(deliveryDateInput));

        input.sendKeys(date, org.openqa.selenium.Keys.ENTER);
    }

    // Выбор срока аренды
    public void selectRentalPeriod(int index) {
        wait.until(ExpectedConditions
                .elementToBeClickable(rentalPeriodDropdown)).click();

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(rentalPeriodOptions));

        List<WebElement> options =
                driver.findElements(rentalPeriodOptions);

        options.get(index).click();
    }

    // Выбор чёрного самоката
    public void selectBlackPearl() {
        wait.until(ExpectedConditions
                .elementToBeClickable(blackPearlCheckbox)).click();
    }

    // Выбор серого самоката
    public void selectGreyDespair() {
        wait.until(ExpectedConditions
                .elementToBeClickable(greyDespairCheckbox)).click();
    }

    // Ввод комментария для курьера
    public void fillComment(String comment) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(commentInput))
                .sendKeys(comment);
    }

    // Нажатие на кнопку «Заказать»
    public void clickOrder() {
        wait.until(ExpectedConditions
                .elementToBeClickable(orderButton)).click();
    }

    // Подтверждение заказа
    public void confirmOrder() {
        wait.until(ExpectedConditions
                .elementToBeClickable(confirmButton)).click();
    }

    // Нажатие на кнопку «Назад»
    public void clickBack() {
        wait.until(ExpectedConditions
                .elementToBeClickable(backButton)).click();
    }
}