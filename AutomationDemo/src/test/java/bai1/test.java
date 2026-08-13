package bai1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class test {
    static WebDriver driver = null;

    public static void main(String[] args) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://saucelabs.com/");
//        driver.navigate().to("https://saucelabs.com/request-demo");
//        driver.navigate().back();//
//        driver.navigate().forward();//quay trở lại
//        driver.navigate().refresh();

        //dóng trình duyet
//        driver.quit();//dóng tất tab
//        driver.close();// đóng tab
        //driver.getCurrentUrl(); lấy ra đường dẫn gán vào biến
//        String url = driver.getCurrentUrl();
//        System.out.println("url: " + url);
        driver.get("https://saucelabs.com/request-demo");
//        WebElement element = driver.findElement(By.id("Company"));
//        WebElement element = driver.findElement(By.partialLinkText("Try it free"));
        WebElement element = driver.findElement(By.xpath("//h3[@class= 'form-card__heading']"));
//        element.sendKeys("234");
        String a = element.getText();
        System.out.println(a);


//        WebElement inputUsername = driver.findElement(By.id("user-name"));
//        inputUsername.sendKeys("standard_user");
//
//        WebElement inputPassword = driver.findElement(By.id("password"));
//        inputPassword.sendKeys("secret_sauce");
//
//        WebElement buttonLogin = driver.findElement(By.id("login-button"));
//        buttonLogin.click();
//        driver.quit();
    }

}
