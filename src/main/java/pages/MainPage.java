package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Логотип «Самокат»
    private final By scooterLogo =
            By.cssSelector("a.Header_LogoScooter__3lsAR");

    // Логотип «Яндекс»
    private final By yandexLogo =
            By.cssSelector("a.Header_LogoYandex__3TSOI");

    // Верхняя кнопка «Заказать»
    private final By orderButtonTop =
            By.xpath("(//button[contains(text(), 'Заказать')])[1]");

    // Нижняя кнопка «Заказать»
    private final By orderButtonBottom =
            By.cssSelector("button.Button_Middle__1CSJM");

    // Кнопка «Статус заказа»
    private final By orderStatusButton =
            By.cssSelector("button.Header_Link__1TAG7");

    // Поле ввода номера заказа
    private final By orderNumberInput =
            By.cssSelector("input.Header_Input__xIoUq");

    // Кнопка «Go!»
    private final By goButton =
            By.cssSelector("button.Header_Button__28dPO");

    // Список вопросов в разделе «Вопросы о важном»
    private final By faqQuestions =
            By.cssSelector("div.accordion__button");

    // Список ответов в разделе «Вопросы о важном»
    private final By faqAnswers =
            By.cssSelector("div.accordion__panel");

    // Кнопка принятия cookie
    private final By cookieAcceptButton =
            By.id("rcc-confirm-button");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Открытие главной страницы
    public void open(String url) {
        driver.get(url);
        closeCookieBannerIfPresent();
    }

    // Закрытие баннера cookie
    public void closeCookieBannerIfPresent() {
        try {
            WebElement btn = driver.findElement(cookieAcceptButton);

            if (btn.isDisplayed()) {
                btn.click();
            }
        } catch (Exception ignored) {
        }
    }

    // Нажатие на верхнюю кнопку «Заказать»
    public void clickOrderButtonTop() {
        wait.until(ExpectedConditions
                .elementToBeClickable(orderButtonTop)).click();
    }

    // Нажатие на нижнюю кнопку «Заказать»
    public void clickOrderButtonBottom() {
        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(orderButtonBottom));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", btn);

        btn.click();
    }

    // Нажатие на вопрос по индексу
    public void clickFaqQuestion(int index) {
        wait.until(ExpectedConditions
                .visibilityOfAllElementsLocatedBy(faqQuestions));

        List<WebElement> questions = driver.findElements(faqQuestions);

        WebElement q = questions.get(index);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", q);

        wait.until(ExpectedConditions.elementToBeClickable(q)).click();
    }

    // Получение текста ответа
    public String getFaqAnswerText(int index) {
        List<WebElement> answers = driver.findElements(faqAnswers);

        wait.until(ExpectedConditions.visibilityOf(answers.get(index)));

        return answers.get(index).getText();
    }

    // Проверка отображения ответа
    public boolean isFaqAnswerDisplayed(int index) {
        List<WebElement> answers = driver.findElements(faqAnswers);

        return answers.get(index).isDisplayed();
    }

    // Нажатие на логотип Самоката
    public void clickScooterLogo() {
        wait.until(ExpectedConditions
                .elementToBeClickable(scooterLogo)).click();
    }

    // Нажатие на логотип Яндекса
    public void clickYandexLogo() {
        wait.until(ExpectedConditions
                .elementToBeClickable(yandexLogo)).click();
    }

    // Ввод номера заказа
    public void enterOrderNumber(String number) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(orderNumberInput))
                .sendKeys(number);
    }

    // Нажатие на кнопку «Go!»
    public void clickGoButton() {
        wait.until(ExpectedConditions
                .elementToBeClickable(goButton)).click();
    }
}