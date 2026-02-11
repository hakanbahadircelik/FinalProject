package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {

    WebDriver driver;

    public ProductsPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//a[@href='/products']")
    WebElement productsButton;

    @FindBy(xpath = "//h2[text()='All Products']")
    WebElement allProductsTitle;

    public void clickProducts(){
        productsButton.click();
    }

    public boolean isProductsPageVisible(){
        return allProductsTitle.isDisplayed();
    }
}
