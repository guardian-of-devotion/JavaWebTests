package tests.web;

import core.base.BaseTest;
import core.pages.web.LoginByQRCodePage;
import core.pages.web.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class QRCodeAuthorizationTest extends BaseTest {
    private static LoginPage loginPage;
    private static LoginByQRCodePage loginByQRCodePage;

    @BeforeEach
    public void prepare() {
        open(baseUrl);
        // Принятие cookies
        loginPage = new LoginPage();
        // loginPage.acceptCookie();
    }

    @Test
    public void goToLoginByQRCodeTest() {
        loginPage.goToLoginByQRCode();
        loginByQRCodePage = new LoginByQRCodePage();

        String expectedQRCodeWindowTitle = "QR-код";
        String actualQRCodeWindowTitle = loginByQRCodePage.getQRCodeWindowTitle();

        assertEquals(expectedQRCodeWindowTitle, actualQRCodeWindowTitle, "Название вкладки не совпадает с ожидаемым");

        assertThat(loginByQRCodePage.isQRCodeExists()).isEqualTo(true);
    }
}
