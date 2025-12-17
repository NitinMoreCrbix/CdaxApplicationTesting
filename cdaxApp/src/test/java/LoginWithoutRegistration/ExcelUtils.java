package LoginWithoutRegistration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelUtils {

    public static Object[][] readExcelData(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            int rowCount = sheet.getLastRowNum(); // safer than getPhysicalNumberOfRows()
            int colCount = sheet.getRow(0).getLastCellNum(); // gets actual number of cells

            Object[][] data = new Object[rowCount][colCount];

            for (int i = 1; i <= rowCount; i++) { // start at 1 to skip header
                for (int j = 0; j < colCount; j++) {
                    Cell cell = sheet.getRow(i).getCell(j);
                    if (cell != null) {
                        data[i - 1][j] = cell.toString();
                    } else {
                        data[i - 1][j] = ""; // handle blank cells
                    }
                }
            }
            return data;

        } catch (IOException e) {
            e.printStackTrace();
            return new Object[0][0];
        }
    }
    public static int getRowCount(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            return sheet.getLastRowNum(); // excludes header row
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
}