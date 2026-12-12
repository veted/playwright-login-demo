package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator submitButton;

    public LoginPage(Page page) {
        this.page = page;
        this.usernameInput = page.locator("#username");
        this.passwordInput = page.locator("#password");
        this.submitButton = page.locator("button[type='submit']");
    }

    public void navigate(String url) {
        page.navigate(url);
    }

    public void login(String user, String pass) {
        usernameInput.fill(user);
        passwordInput.fill(pass);
        submitButton.click();
    }
}