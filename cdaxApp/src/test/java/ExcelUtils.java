import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

    public static List<String[]> getUserData(String filePath, String sheetName) throws IOException {
        List<String[]> data = new ArrayList<>();
        FileInputStream fis = new FileInputStream("D:\\Downloads\\MobileAppTesting\\cdaxApp\\src\\test\\resources\\UserData.xlsx");
        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheet("userInfo");

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row != null) {
                Cell emailCell = row.getCell(0);
                Cell passwordCell = row.getCell(1);

                if (emailCell != null && passwordCell != null) {
                    String email = emailCell.getStringCellValue();
                    String password = passwordCell.getStringCellValue();
                    data.add(new String[]{email, password});
                    System.out.println("Loaded from Excel: " + email + " | " + password); // Debug print
                }
            }
        }

        workbook.close();
        fis.close();
        return data;
    }
}
