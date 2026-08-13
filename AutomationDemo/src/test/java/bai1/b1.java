package bai1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class b1 {
    static WebDriver driver = null;
    public static void main(String[] args) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://saucelabs.com/");
//        System.out.println(driver.getWindowHandles().size());
        //luu lai tab gốc
        ArrayList<String> tabs= new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://translate.google.com.vn/?sl=en&tl=vi&op=translate");
        driver.switchTo().window(tabs.get(0));
//        System.out.println(driver.getWindowHandles().size());
    }
}
