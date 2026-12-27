package qa.pages.web;

import org.openqa.selenium.*;

public class HomePage extends SitePage {
    private static final By CHECKBOXES = By.linkText("Checkboxes");

    public HomePage(WebDriver driver) {
        super(driver, "/");
    }

    public CheckboxesPage openCheckboxes() {
        click(CHECKBOXES);
        return new CheckboxesPage(driver);
    }
}
