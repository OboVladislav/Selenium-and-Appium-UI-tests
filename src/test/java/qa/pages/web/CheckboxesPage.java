package qa.pages.web;

import org.openqa.selenium.*;
import qa.Page;

public class CheckboxesPage extends Page {
    private static final By FIRST = By.cssSelector("#checkboxes input:first-of-type");
    private static final By SECOND = By.cssSelector("#checkboxes input:nth-of-type(2)");
    private static final By TITLE = By.cssSelector("h3");

    CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public String title() { return visible(TITLE).getText(); }
    public void toggleFirst() { click(FIRST); }
    public boolean firstChecked() { return visible(FIRST).isSelected(); }
    public boolean secondChecked() { return visible(SECOND).isSelected(); }
}
