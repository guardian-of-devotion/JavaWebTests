package tests;

import core.base.BaseTest;
import core.pages.AnonymRecoveryPage;
import core.pages.LoginPage;
import core.pages.SupportChatPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.*;

public class GoToSupportTest extends BaseTest {
    private static LoginPage loginPage;
    private static AnonymRecoveryPage anonymRecoveryPage;
    private static SupportChatPage supportChatPage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        loginPage = new LoginPage();
    }

    @Test
    public void goToSupportTest() {
        loginPage.openForgotPasswordPage();
        anonymRecoveryPage = new AnonymRecoveryPage();
        anonymRecoveryPage.goToSupport();
        supportChatPage = new SupportChatPage();

        // Проверяем, что окно открыто
        supportChatPage.waitUntilSupportChatOpened();
        String expectedSupportChatMainTitle = "Служба поддержки";
        String actualSupportChatMainTitle = supportChatPage.getSupportChatMainTitle();
        assertEquals(expectedSupportChatMainTitle, actualSupportChatMainTitle, "Окно поддержки не открыто");

        // Проверяем, что появилось подтверждение закрытия окна
        supportChatPage.closeSupportChat();
        String expectedClosingConfirmationText = "Закрыть диалог сейчас?";
        String actualClosingConfirmationText = supportChatPage.getClosingConfirmationText();
        assertEquals(expectedClosingConfirmationText, actualClosingConfirmationText, "Окно подтверждения закрытия не появилось");

        // Проверяем, что окно закрыто
        supportChatPage.confirmClosing();
        supportChatPage.waitUntilSupportChatClosed();
    }
}
