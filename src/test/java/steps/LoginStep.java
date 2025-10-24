package steps;

import net.serenitybdd.annotations.Step;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;
import org.fluentlenium.core.annotation.Page;
import pages.LoginPage;

import static net.serenitybdd.core.Serenity.getDriver;

public class LoginStep {

    @Page
    LoginPage loginPage;

    private EnvironmentVariables environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();

    @Step("Open login page")
    public void openLoginPage() {
        String baseUrl = environmentVariables.getProperty("webdriver.base.url");
        System.out.println("Base URL: " + baseUrl);

        if (baseUrl == null || baseUrl.isEmpty()) {
            throw new AssertionError("Base URL is not defined in serenity.conf");
        }

        getDriver().get(baseUrl);
    }

    @Step("Điền username: {0} và password: {1}")
    public void fillLoginData(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @Step("Click Login")
    public void clickLogin() {
        loginPage.clickLogin();
    }

    @Step("Kiểm tra UI Login hiển thị đầy đủ")
    public void verifyLoginUI() {
        assert loginPage.isLogoDisplayed();
        assert loginPage.isUsernameDisplayed();
        assert loginPage.isPasswordDisplayed();
        assert loginPage.isLoginButtonDisplayed();
    }

    @Step("Kiểm tra login thành công")
    public void verifyLoginSuccess() {
        assert loginPage.getInventoryItemCount() > 0;
    }

    @Step("Kiểm tra login thất bại với thông báo: {0}")
    public void verifyLoginFailure(String expectedErrorMsg) {
        assert loginPage.getErrorMessage().isDisplayed();
        assert loginPage.getErrorMessage().getText().contains(expectedErrorMsg);
    }
}
