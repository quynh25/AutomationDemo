package bai1;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.WorkbookDocument;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadTofile {
    public static void main(String[] args) {
        try(FileInputStream file =new FileInputStream("login.xlsx");
            Workbook workbook = new XSSFWorkbook(file)){
            Sheet sheetDataLogin = workbook.getSheetAt(0);
            DataFormatter dataFormatter = new DataFormatter();
            //
            for (Row row : sheetDataLogin) {

                if (row.getRowNum() == 0)
                    continue; // Bỏ qua hàng tiêu đề

                // Lấy giá trị từ cột "user" (cột 0) và "pass" (cột 1)
                String user = dataFormatter.formatCellValue(row.getCell(0)).trim();
                String pass = dataFormatter.formatCellValue(row.getCell(1)).trim();

                // In ra chỉ khi cả "user" và "pass" không rỗng
                if (!user.isEmpty() || !pass.isEmpty()) {
                    System.out.println("User: " + user);
                    System.out.println("Pass: " + pass);
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
