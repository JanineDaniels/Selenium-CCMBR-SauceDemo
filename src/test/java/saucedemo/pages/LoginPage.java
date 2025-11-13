package saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import saucedemo.utilities.ConfigurationReader;

public class LoginPage extends BasePage {

    @FindBy(css = "#user-name")
    public WebElement usernameInput;

    @FindBy(css = "#password")
    public WebElement passwordInput;

    @FindBy(id = "login-button")
    public WebElement loginbtn;

    public void loginMethod(String username, String password){
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginbtn.click();
    }

    public void loginLockedOutUser(){
        usernameInput.sendKeys(ConfigurationReader.get("lockoutUser"));
        passwordInput.sendKeys(ConfigurationReader.get("lockoutPassword"));
        loginbtn.click();
    }
}
