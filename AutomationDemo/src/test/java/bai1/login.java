package bai1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Map;


import static utils.ExcelUtils.readExcelData;

public class login {
//    public static List<Map<String, String>> readExcelData(String filePath, String sheetName) {
//        List<Map<String, String>> data = new ArrayList<>();
//        DataFormatter formatter = new DataFormatter();
//
//        try (FileInputStream fis = new FileInputStream(filePath);
//             Workbook workbook = new XSSFWorkbook(fis)) {
//
//            Sheet sheet = workbook.getSheet(sheetName);
//            if (sheet == null) throw new RuntimeException("Không tìm thấy sheet: " + sheetName);
//
//            Row headerRow = sheet.getRow(0);
//            if (headerRow == null) return data;
//
//            int colCount = headerRow.getLastCellNum();
//
//            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
//                Row row = sheet.getRow(i);
//                if (row == null) continue;
//
//                Map<String, String> rowMap = new HashMap<>();
//                boolean isEmptyRow = true;
//
//                for (int j = 0; j < colCount; j++) {
//                    String header = formatter.formatCellValue(headerRow.getCell(j));
//                    String value = formatter.formatCellValue(row.getCell(j)).trim();
//
//                    if (!value.isEmpty()) isEmptyRow = false;
//                    rowMap.put(header, value);
//                }
//
//                if (!isEmptyRow) data.add(rowMap);
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        return data;
//    }

    private static final String EXCEl_PATH = "login.xlsx";
    private static final String SHEET_NAME = "Sheet1";
    private static final String LOGIN_URL = "https://www.saucedemo.com/";

    static WebDriver driver = null;
    public static void main(String[] args) {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/");
        List<Map<String,String>> testData = readExcelData(EXCEl_PATH,SHEET_NAME);
        WebDriver driver;
        for (Map<String,String> row:testData){
            driver = new ChromeDriver();
            String user = row.get("Username");
            String pass = row.get("Passwword");
            System.out.println("đăng nhập: " + user);
            driver.get(LOGIN_URL);
            WebElement userField = driver.findElement(By.id("user-name"));
            WebElement passField = driver.findElement(By.id("password"));
            WebElement loginBtn = driver.findElement(By.id("login-button"));
            userField.sendKeys(user);
            passField.sendKeys(pass);
            loginBtn.click();
            driver.quit();

        }




    }
}
