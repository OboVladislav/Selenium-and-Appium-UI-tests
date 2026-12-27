package qa.pages.web;

import org.openqa.selenium.*;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class AlertsPage extends SitePage {
    private static final By PROMPT = By.cssSelector("button[onclick='jsPrompt()']");
    private static final By CONFIRM = By.cssSelector("button[onclick='jsConfirm()']");
    private static final By RESULT = By.id("result");

    public AlertsPage(WebDriver driver) {
        super(driver, "/javascript_alerts");
    }

    public String enter(String value) {
        click(PROMPT);
        Alert alert = wait.until(alertIsPresent());
        alert.sendKeys(value);
        alert.accept();
        return visible(RESULT).getText();
    }

    public String cancel() {
        click(CONFIRM);
        wait.until(alertIsPresent()).dismiss();
        return visible(RESULT).getText();
    }
}
