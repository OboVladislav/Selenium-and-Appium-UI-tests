package qa.pages.web;

import org.openqa.selenium.*;

public class LoadingPage extends SitePage {
    private static final By START = By.cssSelector("#start button");
    private static final By RESULT = By.cssSelector("#finish h4");

    public LoadingPage(WebDriver driver) {
        super(driver, "/dynamic_loading/2");
    }

    public String loadMessage() {
        click(START);
        return visible(RESULT).getText();
    }
}
