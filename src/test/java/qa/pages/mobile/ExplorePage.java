package qa.pages.mobile;

import org.openqa.selenium.*;
import qa.Page;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class ExplorePage extends Page {
    private static final By SKIP = id("fragment_onboarding_skip_button");
    private static final By EXPLORE = id("nav_tab_explore");
    private static final By SEARCH = id("nav_tab_search");
    private static final By CARD = id("search_card");
    private static final By EMPTY_HISTORY = id("history_empty_title");

    static By id(String name) {
        return By.id("org.wikipedia:id/" + name);
    }

    public ExplorePage(WebDriver driver) {
        super(driver);
        wait.until(or(visibilityOfElementLocated(SKIP), visibilityOfElementLocated(EXPLORE)));
        if (driver.findElements(SKIP).stream().anyMatch(WebElement::isDisplayed)) {
            click(SKIP);
        }
        visible(EXPLORE);
    }

    public boolean openEmptyHistory() {
        click(SEARCH);
        return visible(EMPTY_HISTORY).isDisplayed();
    }

    public SearchPage openSearch() {
        click(SEARCH);
        click(CARD);
        return new SearchPage(driver);
    }
}
