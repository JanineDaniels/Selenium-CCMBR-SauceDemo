package saucedemo.stepDefs;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import saucedemo.pages.BasketPage;
import saucedemo.pages.ProductPage;
import saucedemo.utilities.BrowserUtils;

import java.util.ArrayList;
import java.util.List;

public class ProductPageStepDefs {

    ProductPage productPage = new ProductPage();
    BasketPage basketPage = new BasketPage();

    @Then("The user sorts the products by {string}")
    public void the_user_sorts_the_products_by(String filterBy) {
        productPage.filterProduct(filterBy);
        BrowserUtils.waitFor(4);
    }

    @Then("The user adds {string} to the basket")
    public void the_user_adds_to_the_basket(String productName) {
        productPage.addProduct(productName);
    }

    @Then("The user clicks on the basket")
    public void the_user_clicks_on_the_basket() {
        productPage.basket.click();
        BrowserUtils.waitForVisibility(basketPage.checkout,10);
    }

    @Then("Verify that the user added the following products successfully:")
    public void verify_that_the_user_added_the_following_products_successfully(List<String> expectedProducts) {

/*      !! WE HAVE A METHOD IN BROWSER UTILS FOR THIS!!
        ArrayList<String> actualProducts = new ArrayList<>();
        List<WebElement> products = basketPage.basketItems;

        for (WebElement product : products) {
            actualProducts.add(product.getText());
        }
        System.out.println("actualProducts = " + actualProducts);*/

        Assert.assertEquals(expectedProducts,BrowserUtils.getElementsText(basketPage.basketItems));
    }

    @Then("The user clicks on {string}")
    public void the_user_clicks_on(String elementText) {
        BrowserUtils.clickElementWithText(elementText);
    }

    @Then("The user enters {string} {string} {string} and clicks Continue")
    public void the_user_enters_details_and_clicks_continue(String firstName, String lastName, String postcode) {
        basketPage.enterAddressDetails(firstName, lastName, postcode);
    }

    @Then("Verify that total price is {string}")
    public void verify_that_total_price_is(String expectedTotalPrice) {
        String actualPrice = basketPage.basketTotal.getText();
        Assert.assertEquals("WARNING: total price is incorrect",expectedTotalPrice,actualPrice);
    }

    @Then("The user is able to see confirmation message {string}")
    public void the_user_is_able_to_see_confirmation_message(String expectedMessage) {
        Assert.assertEquals(expectedMessage,basketPage.confirmationMsg.getText());
    }

    @Then("The user adds cheapest item")
    public void the_user_adds_cheapest_item() {
        productPage.addCheapest();
    }

    @Then("The user adds second costliest item")
    public void the_user_adds_second_costliest_item() {
        productPage.addSecondCostliest();
    }
}


