package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderSuccessPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Заголовок модального окна «Заказ оформлен»
    private final By successHeader =
            By.xpath("//div[contains(text(), 'оформлен')]");

    // Текст с номером заказа
    private final By orderNumberText =
            By.xpath("//div[contains(text(), 'Номер заказа')]");

    // Кнопка «Посмотреть статус»
    private final By viewStatusButton =
            By.xpath("//button[contains(text(), 'Посмотреть статус')]");

    public OrderSuccessPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Проверка отображения окна успешного заказа
    public boolean isSuccessModalDisplayed() {
        try {
            return wait.until(ExpectedConditions
                            .visibilityOfElementLocated(successHeader))
                    .isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    // Получение номера заказа
    public String getOrderNumber() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(orderNumberText))
                .getText();
    }

    // Нажатие на кнопку «Посмотреть статус»
    public void clickViewStatus() {
        wait.until(ExpectedConditions
                .elementToBeClickable(viewStatusButton)).click();
    }
}