package bai1;

import action.LoginActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
    WebDriver driver;

    @BeforeMethod
    public void login(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

    }
     @Test
     public void testLoginFunctionality() {
        String expectedURL = "https://www.saucedemo.com/";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL, "Page URL is incorrect!");

        // Thực hiện login bằng Action
        LoginActions.performLogin(driver, "standard_user", "secret_sauce");

        // Kiểm tra URL sau khi login thành công
        String expectedHomePageURL = "https://www.saucedemo.com/inventory.html";
        String actualHomePageURL = driver.getCurrentUrl();

        Assert.assertEquals(actualHomePageURL, expectedHomePageURL, "Login failed - Inventory page was not displayed!");

        // Kiểm tra logo trên trang Home
        WebElement appLogo = driver.findElement(By.className("app_logo"));

        Assert.assertTrue(appLogo.isDisplayed(), "App logo is not displayed on inventory page!");

        // Kiểm tra có ít nhất 1 sản phẩm hiển thị
        int itemCount = driver.findElements(By.className("inventory_item")).size();

        Assert.assertTrue(itemCount > 0, "No products displayed on inventory page!"
        );
    }
    @Test
    public void testLoginWithInvalidUsername() {
        // Điền thông tin sai bằng Action
        LoginActions.performLogin(driver, "invalid_user", "secret_sauce");

        // Kiểm tra thông báo lỗi
        WebElement errorMsg = driver.findElement(
                By.cssSelector("[data-test='error']")
        );

        Assert.assertTrue(
                errorMsg.isDisplayed(),
                "Error message not displayed"
        );

        Assert.assertTrue(
                errorMsg.getText().contains("Username and password do not match"),
                "Error message content is incorrect"
        );
    }
    @Test
    public void testLoginWithInvalidPassword() {
        // Điền thông tin sai bằng Action
        LoginActions.performLogin(driver, "standard_user", "123");

        // Kiểm tra thông báo lỗi
        WebElement errorMsg = driver.findElement(
                By.cssSelector("[data-test='error']")
        );

        Assert.assertTrue(
                errorMsg.isDisplayed(),
                "Error message not displayed"
        );

        Assert.assertTrue(
                errorMsg.getText().contains("Username and password do not match"),
                "Error message content is incorrect"
        );
    }
    @Test
    public void testLoginWithInvalidUsernameAndPassword() {
        // Điền thông tin sai bằng Action
        LoginActions.performLogin(driver, "123", "123");

        // Kiểm tra thông báo lỗi
        WebElement errorMsg = driver.findElement(
                By.cssSelector("[data-test='error']")
        );

        Assert.assertTrue(
                errorMsg.isDisplayed(),
                "Error message not displayed"
        );

        Assert.assertTrue(
                errorMsg.getText().contains("Username and password do not match"),
                "Error message content is incorrect"
        );
    }
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
