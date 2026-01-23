package tests.web;

import com.codeborne.selenide.WebDriverRunner;
import core.base.BaseTest;
import core.pages.web.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FindGroupTest extends BaseTest {
    private static LoginPage loginPage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        loginPage = new LoginPage();
        loginPage.acceptCookie();
    }

    @Test
    public void findGroupTest() {
        loginPage.selectSearchResult("тестировщик");
        String currentUrl = WebDriverRunner.url();
        assertTrue(currentUrl.contains("/group"), "Переход к группам не произошел, нынешняя ссылка: " + currentUrl);
    }
}
