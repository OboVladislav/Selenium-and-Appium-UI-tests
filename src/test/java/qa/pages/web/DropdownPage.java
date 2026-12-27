package qa.pages.web;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends SitePage {
    private static final By LIST = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver, "/dropdown");
    }

    public String choose(String value) {
        Select options = new Select(visible(LIST));
        options.selectByValue(value);
        return options.getFirstSelectedOption().getText();
    }
}
