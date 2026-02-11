package tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.qameta.allure.Allure;

public class ApiTests {

    String baseUrl = "https://automationexercise.com/api";

    @Test
    public void getProducts1(){
        Response response = RestAssured.get(baseUrl + "/productsList");
        Allure.addAttachment("Response", response.asPrettyString());
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getProducts2(){
        Response response = RestAssured.get(baseUrl + "/productsList");
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getBrands1(){
        Response response = RestAssured.get(baseUrl + "/brandsList");
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getBrands2(){
        Response response = RestAssured.get(baseUrl + "/brandsList");
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getBrands3(){
        Response response = RestAssured.get(baseUrl + "/brandsList");
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getProducts3(){
        Response response = RestAssured.get(baseUrl + "/productsList");
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getProducts4(){
        Response response = RestAssured.get(baseUrl + "/productsList");
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getProducts5(){
        Response response = RestAssured.get(baseUrl + "/productsList");
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getBrands4(){
        Response response = RestAssured.get(baseUrl + "/brandsList");
        Assert.assertEquals(response.statusCode(),200);
    }

    @Test
    public void getBrands5(){
        Response response = RestAssured.get(baseUrl + "/brandsList");
        Assert.assertEquals(response.statusCode(),200);
    }
}
