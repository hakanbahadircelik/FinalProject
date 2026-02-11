package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class ProductTests extends BaseTest {

    @Test
    public void verifyProducts1(){
        ProductsPage page = new ProductsPage(driver);
        page.clickProducts();
        Assert.assertTrue(page.isProductsPageVisible());
    }

    @Test
    public void verifyProducts2(){
        ProductsPage page = new ProductsPage(driver);
        page.clickProducts();
        Assert.assertTrue(page.isProductsPageVisible());
    }

    @Test
    public void verifyProducts3(){
        ProductsPage page = new ProductsPage(driver);
        page.clickProducts();
        Assert.assertTrue(page.isProductsPageVisible());
    }

    @Test
    public void verifyProducts4(){
        ProductsPage page = new ProductsPage(driver);
        page.clickProducts();
        Assert.assertTrue(page.isProductsPageVisible());
    }

    @Test
    public void verifyProducts5(){
        ProductsPage page = new ProductsPage(driver);
        page.clickProducts();
        Assert.assertTrue(page.isProductsPageVisible());
    }
}
