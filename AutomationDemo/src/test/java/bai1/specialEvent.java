package bai1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class specialEvent {
    static WebDriver driver = null;

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");

//        WebElement button = driver.findElement(By.xpath("//button[text()= \"Double-Click Me To See Alert\"]"));
//        Actions actions = new Actions(driver);
//        actions.doubleClick(button).perform();
//
//        System.out.println(driver.switchTo().alert().getText());
//
//        driver.switchTo().alert().accept();

        WebElement rightClick = driver.findElement(By.xpath("//span[text()= \"right click me\"]"));
        Actions actions1 = new Actions(driver);
        actions1.contextClick(rightClick).perform();

        WebElement copy = driver.findElement(By.xpath("//span[text()= \"Copy\"]"));
        copy.click();
        System.out.println(driver.switchTo().alert().getText()); // text của alert
        driver.switchTo().alert().accept(); // click châp nhaapj alert

        actions1.contextClick(rightClick).perform();
        WebElement delete = driver.findElement(By.xpath("//span[text()= \"Delete\"]"));
        delete.click();
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();

    }
}
