package tests.mob;

import core.base.MobileBaseTest;
import core.pages.mob.MobileLoginPage;
import core.pages.mob.PreviewPage;
import core.pages.web.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginWithoutPasswordTest extends MobileBaseTest {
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
    public void noPasswordTest() {
        mobileLoginPage = new MobileLoginPage();
        // Попытка входа только с логином
        mobileLoginPage.loginWithEmailOnly("username");

        // Проверка наличия сообщения об ошибке
        assertTrue(mobileLoginPage.isPasswordErrorMessageVisible(), "Сообщение об ошибке входа не отображается");

        // Проверка текста сообщения об ошибке
        String expectedErrorMessage = "Введите пароль";
        String actualErrorMessage = mobileLoginPage.getPasswordErrorMessageText();
        assertEquals(expectedErrorMessage, actualErrorMessage, "Текст сообщения об ошибке не совпадает");
    }

}
