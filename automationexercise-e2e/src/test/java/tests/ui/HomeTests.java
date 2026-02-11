package tests.ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomeTests extends BaseTest {

    @Test
    public void verifyHomePage1(){
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomeVisible());
    }

    @Test
    public void verifyHomePage2(){
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomeVisible());
    }

    @Test
    public void verifyHomePage3(){
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomeVisible());
    }

    @Test
    public void verifyHomePage4(){
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomeVisible());
    }

    @Test
    public void verifyHomePage5(){
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomeVisible());
    }
}
