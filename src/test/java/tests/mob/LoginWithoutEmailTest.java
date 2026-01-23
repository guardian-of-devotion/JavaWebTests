package tests.mob;

import core.base.MobileBaseTest;
import core.pages.mob.MobileLoginPage;
import core.pages.mob.PreviewPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginWithoutEmailTest extends MobileBaseTest {
    private static MobileLoginPage mobileLoginPage;
    private static PreviewPage previewPage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        // Принятие cookies
        previewPage = new PreviewPage();
        previewPage.goToLogin();
        // loginPage.acceptCookie();
    }

    @Test
    public void noEmailTest() {
        mobileLoginPage = new MobileLoginPage();
        // Попытка входа только с паролем
        mobileLoginPage.loginWithPasswordOnly("password");

        // Проверка наличия сообщения об ошибке
        assertTrue(mobileLoginPage.isLoginErrorMessageVisible(), "Сообщение об ошибке входа не отображается");

        // Проверка текста сообщения об ошибке
        String expectedErrorMessage = "Введите логин";
        String actualErrorMessage = mobileLoginPage.getLoginErrorMessageText();
        assertEquals(expectedErrorMessage, actualErrorMessage, "Текст сообщения об ошибке не совпадает");
    }
}
