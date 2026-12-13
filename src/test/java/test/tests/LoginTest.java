package test.tests;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import pages.LoginPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest {

    private static Playwright playwright;
    private static Browser browser;
    private BrowserContext context;
    private Page page;

    @BeforeAll
    static void lauchBrowser() {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(headless)
        );
    }

    @BeforeEach
    void createContextPage() {
        context = browser.newContext();
        page = context.newPage();
    }

    @Test
    void deveRealizarLoginComSucesso() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigate("https://the-internet.herokuapp.com/login");
        loginPage.login("tomsmith", "SuperSecretPassword!");

        assertThat(page.locator(".flash.success"))
                .containsText("You logged into a secure area!");
    }

    @Test
    void deveExibirErroAoInformarUsuarioInvalido() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigate("https://the-internet.herokuapp.com/login");
        loginPage.login("usuarioInvalido", "SuperSecretPassword!");

        assertThat(page.locator(".flash.error"))
                .containsText("Your username is invalid!");
    }

    @Test
    void deveExibirErroAoInformarSenhaInvalida() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigate("https://the-internet.herokuapp.com/login");
        loginPage.login("tomsmith", "SenhaInvalida!");

        assertThat(page.locator(".flash.error"))
                .containsText("Your password is invalid!");
    }

    @AfterEach
    void closeContext() {
        context.close();
    }

    @AfterAll
    static void closeBrowser() {
        browser.close();
        playwright.close();
    }


}
