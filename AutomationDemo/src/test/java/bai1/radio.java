package bai1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class radio {
    static WebDriver driver = null;

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/test/radio.html");
//        List<WebElement> radio = new ArrayList<>();
        WebElement radio = driver.findElement(By.id("vfb-7-2"));
        radio.click();
        System.out.println("radio: " + radio.getAttribute("value"));
        System.out.println(radio.isSelected());

    }
}
