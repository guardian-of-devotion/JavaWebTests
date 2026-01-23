package tests.mob;

import core.base.MobileBaseTest;
import core.pages.mob.AnonymRecoveryByEmailPage;
import core.pages.mob.AnonymRecoveryPage;
import core.pages.mob.MobileLoginPage;
import core.pages.mob.PreviewPage;
import io.qameta.allure.*;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(AllureJunit5.class)
public class AnonymRecoveryByEmailTest extends MobileBaseTest {
    private static PreviewPage previewPage;
    private static MobileLoginPage mobileLoginPage;
    private static AnonymRecoveryPage anonymRecoveryPage;
    private static AnonymRecoveryByEmailPage anonymRecoveryByEmailPage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        previewPage = new PreviewPage();
        previewPage.goToLogin();
        mobileLoginPage = new MobileLoginPage();
    }

    @Epic("Восстановление аккаунта: мобильная версия")
    @Feature("Восстановление по почте")
    @Description("Данный тест проверяет процесс восстановления аккаунта по почте")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void anonymRecoveryByEmailTest() {
        mobileLoginPage.openForgotPasswordPage();
        anonymRecoveryPage = new AnonymRecoveryPage();

        anonymRecoveryPage.goToRecoveryByEmail();
        anonymRecoveryByEmailPage = new AnonymRecoveryByEmailPage();

        String expectedMainTitle = "Почта";
        String actualMainTitle = anonymRecoveryByEmailPage.getMainTitleText();
        assertEquals(expectedMainTitle, actualMainTitle, "Заголовок не совпадает");

        String expectedEmailTitle = "Адрес почты, указанный в вашем профиле";
        String actualEmailTitle = anonymRecoveryByEmailPage.getEmailFieldTitle();
        assertEquals(expectedEmailTitle, actualEmailTitle, "Подзаголовок не совпадает");
    }
}
