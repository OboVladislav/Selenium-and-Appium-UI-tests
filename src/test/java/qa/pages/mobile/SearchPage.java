package qa.pages.mobile;

import org.openqa.selenium.*;
import qa.Page;
import static qa.pages.mobile.ExplorePage.id;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class SearchPage extends Page {
    private static final By INPUT = id("search_src_text");
    private static final By CLEAR = id("search_close_btn");
    private static final By TITLES = id("page_list_item_title");

    SearchPage(WebDriver driver) {
        super(driver);
    }

    public SearchPage type(String query) {
        visible(INPUT).sendKeys(query);
        return this;
    }

    private WebElement result(String title) {
        return wait.withMessage("В выдаче нет статьи " + title).until(d ->
                d.findElements(TITLES).stream()
                        .filter(WebElement::isDisplayed)
                        .filter(item -> title.equals(item.getText()))
                        .findFirst().orElse(null));
    }

    public String resultTitle(String title) {
        return result(title).getText();
    }

    public void clear() {
        click(CLEAR);
        wait.until(invisibilityOfElementLocated(TITLES));
    }

    public boolean isCleared(String query) {
        return !visible(INPUT).getText().contains(query)
                && driver.findElements(TITLES).stream().noneMatch(WebElement::isDisplayed);
    }

    public ArticlePage open(String title) {
        result(title).click();
        return new ArticlePage(driver);
    }
}
