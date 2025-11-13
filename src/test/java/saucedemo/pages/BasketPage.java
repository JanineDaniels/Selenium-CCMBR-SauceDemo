package saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class BasketPage extends BasePage {

    @FindBy(css = ".inventory_item_name")
    public List<WebElement> basketItems;

    @FindBy(id = "checkout")
    public WebElement checkout;

    @FindBy(id = "continue")
    public WebElement continueBtn;

    @FindBy(id = "first-name")
    public WebElement firstNameInput;

    @FindBy(id = "last-name")
    public WebElement lastNameInput;

    @FindBy(id = "postal-code")
    public WebElement postCodeInput;

    @FindBy(css = ".summary_total_label")
    public WebElement basketTotal;

    @FindBy(css = ".complete-header")
    public WebElement confirmationMsg;

    public void enterAddressDetails(String firstName, String lastName, String postCode){
        firstNameInput.sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        postCodeInput.sendKeys(postCode);
        continueBtn.click();
    }

}
