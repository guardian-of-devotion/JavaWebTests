package tests.mob;

import core.base.MobileBaseTest;
import core.pages.mob.AnonymRecoveryByPhonePage;
import core.pages.mob.AnonymRecoveryPage;
import core.pages.mob.MobileLoginPage;
import core.pages.mob.PreviewPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnonymRecoveryWrongPhoneMessageTest extends MobileBaseTest {
    private static PreviewPage previewPage;
    private static MobileLoginPage mobileLoginPage;
    private static AnonymRecoveryPage anonymRecoveryPage;
    private static AnonymRecoveryByPhonePage anonymRecoveryByPhonePage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        previewPage = new PreviewPage();
        previewPage.goToLogin();
        mobileLoginPage = new MobileLoginPage();
    }

    @Test
    public void anonymRecoveryWrongPhoneMessageTest() {
        mobileLoginPage.openForgotPasswordPage();

        anonymRecoveryPage = new AnonymRecoveryPage();
        anonymRecoveryPage.goToRecoveryByPhone();

        anonymRecoveryByPhonePage = new AnonymRecoveryByPhonePage();
        String expectedMainTitleText = "Восстановление";
        String actualMainTitleText = anonymRecoveryByPhonePage.getMainTitleText();
        assertEquals(expectedMainTitleText, actualMainTitleText, "Заголовок не совпадает");

        String expectedPhoneFieldTitleText = "Введите телефон, указанный в профиле";
        String actualPhoneFieldTitleText = anonymRecoveryByPhonePage.getPhoneFieldTitleText();
        assertEquals(expectedPhoneFieldTitleText, actualPhoneFieldTitleText, "Подзаголовок не совпадает");

        anonymRecoveryByPhonePage.selectCountryByName("Россия");
        anonymRecoveryByPhonePage.getCode();

        String expectedWrongPhoneMessageText = "Введен неверный номер телефона";
        String actualWrongMessageText = anonymRecoveryByPhonePage.wrongPhoneMessageText();
        assertEquals(expectedWrongPhoneMessageText, actualWrongMessageText, "Текст ошибки некорректный");
    }

}
