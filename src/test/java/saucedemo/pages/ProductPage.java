package saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import saucedemo.utilities.Driver;

import java.util.List;

public class ProductPage extends BasePage {

    @FindBy(xpath = "//span[text()='Products']")
    public WebElement titleText;

    @FindBy(css = ".product_sort_container")
    public WebElement dropdownSortProduct;

    @FindBy(id = "shopping_cart_container")
    public WebElement basket;

    @FindBy(css = ".inventory_item")
    public List<WebElement> itemCards;

    public By addToCart = By.cssSelector("button.btn.btn_primary");

    public void filterProduct(String filterBy){
        Select select = new Select(dropdownSortProduct);
        select.selectByVisibleText(filterBy);
    }

    public void addProduct(String productName){
        Driver.get().findElement(By.xpath("(//*[text()='"+productName+"'])/../../..//button")).click();
    }

    public void addCheapestItem(String filterBy){
        filterProduct(filterBy);
        List<WebElement> products = Driver.get().findElements(By.cssSelector(".inventory_item"));
        System.out.println("products.size() = " + products.size());
    }

    public void addCheapest(){
        filterProduct("Price (high to low)");
        List<WebElement> items = itemCards;
        WebElement cheapest = items.get(items.size()-1);
        cheapest.findElement(addToCart).click();
    }

    public void addSecondCostliest(){
        filterProduct("Price (high to low)");
        List<WebElement> items = itemCards;
        WebElement secondCostliest = items.get(1);
        secondCostliest.findElement(addToCart).click();
    }

}
