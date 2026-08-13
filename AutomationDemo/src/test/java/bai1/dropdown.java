package bai1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {
    static WebDriver driver = null;

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://saucelabs.com/request-demo");

        WebElement dropDown = driver.findElement(By.id("Use-Case"));
        Select select = new Select(dropDown);
//        select.selectByIndex(3);
//        select.selectByValue("Scalable Test Automation");
        select.selectByVisibleText("Scalable Test Automation");

    }
}
