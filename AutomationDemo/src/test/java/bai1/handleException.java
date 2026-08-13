package bai1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class handleException {
    static WebDriver driver = null;
//    Implicitwait: khoảng tgian mạc định, đc confic 1 lần, áp dụng cho tất cả webbrower
//    Explicitwait: có điều kiện(thỏa mãn đk mới đi tiếp), mậc định 500ms và có thể tùy chỉnh lại nó
//    Fluent Wait: dang nâng cao của Explicitwait: đc custom theo thời gian
//    wait của java: chờ 5s kể cả có tìm ra đc locator ko
    // Tìm được locator nhưng không thể tương tác với element:
// có thể dùng Handle Exception hoặc JavascriptExecutor.
// Tuy nhiên, nên ưu tiên xử lý bằng Selenium trước,
// không nên lạm dụng JavascriptExecutor vì đây là thao tác trực tiếp bằng JavaScript.


    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
//        Implicitwait
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//    Explicitwait: cos điều kiện, mậc định 500ms và c thể tùy chỉnh lại nó
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://saucelabs.com/request-demo");
        WebElement email1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email")));
        //elementTobeClickable


    }
}
