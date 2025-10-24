package pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import org.openqa.selenium.WebElement;

@DefaultUrl("${webdriver.base.url}")
public class LoginPage extends PageObject {

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(className = "login_logo")
    private WebElement appLogo;

    @FindBy(className = "inventory_item")
    private java.util.List<WebElement> inventoryItems;

    // Actions
    public void enterUsername(String username) {
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public boolean isUsernameDisplayed() {
        return usernameField.isDisplayed();
    }

    public boolean isPasswordDisplayed() {
        return passwordField.isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        return loginButton.isDisplayed();
    }

    public boolean isLogoDisplayed() {
        return appLogo.isDisplayed();
    }

    public int getInventoryItemCount() {
        return inventoryItems.size();
    }

    public WebElement getErrorMessage() {
        return errorMessage;
    }
}