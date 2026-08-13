package bai1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class uploadfile {
    static WebDriver driver = null;
    public static void main(String[] args) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/upload/");
        String file = "C:\\Users\\Admin\\Documents\\AutomationDemo\\AutomationDemo\\abc-xyzz.webp";
        WebElement upload =driver.findElement(By.id("uploadfile_0"));
        upload.sendKeys(file);
        WebElement check = driver.findElement(By.id("terms"));
        check.click();
        WebElement submit = driver.findElement(By.id("submitbutton"));
        submit.click();
//        try {
//            Thread.sleep(5000); // Chờ 5 giây
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        WebElement text = driver.findElement(By.id("res"));
//        String s = text.getText();
//        System.out.println(s);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement text = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("res"))
        );

        System.out.println(text.getText());

    }
}
