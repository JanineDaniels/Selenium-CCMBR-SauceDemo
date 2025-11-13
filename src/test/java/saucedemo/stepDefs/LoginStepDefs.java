package saucedemo.stepDefs;

import io.cucumber.java.en.*;
import org.junit.Assert;
import saucedemo.pages.LoginPage;
import saucedemo.pages.ProductPage;
import saucedemo.utilities.ConfigurationReader;
import saucedemo.utilities.Driver;

public class LoginStepDefs {

    LoginPage loginpage = new LoginPage();
    ProductPage productPage = new ProductPage();

    @Given("The user is on the login page")
    public void the_user_is_on_the_login_page() {
        Driver.get().get(ConfigurationReader.get("url"));
    }

    @When("The user enters {string} and {string}")
    public void the_user_enters_and(String username, String password) {
        loginpage.loginMethod(username, password);
    }

    @Then("The user should be able to login")
    public void the_user_should_be_able_to_login() {
        Assert.assertTrue(productPage.titleText.isDisplayed());
    }

}
