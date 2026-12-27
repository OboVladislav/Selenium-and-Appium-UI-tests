package qa.pages.web;

import org.openqa.selenium.*;
import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;

public class ElementsPage extends SitePage {
    private static final By ADD = By.cssSelector("button[onclick='addElement()']");
    private static final By DELETE = By.cssSelector("#elements button");

    public ElementsPage(WebDriver driver) {
        super(driver, "/add_remove_elements/");
    }

    public void add() { click(ADD); }
    public void remove() { click(DELETE); }

    public int countAfterChange(int expected) {
        return wait.until(numberOfElementsToBe(DELETE, expected)).size();
    }
}
