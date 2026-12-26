
package utlisofexcel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excelutlis {

    public static Object[][] getTestData(
            String filePath, String sheetName) throws Exception {

        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        // Display available sheet names
        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            System.out.println("Sheet name: " +
                    workbook.getSheetName(i));
        }

        XSSFSheet sheet = workbook.getSheet(sheetName);

        if (sheet == null) {
            workbook.close();
            fis.close();
            throw new IOException("Sheet not found: " + sheetName);
        }

        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(0).getLastCellNum();

        System.out.println("Rows: " + rows);
        System.out.println("Columns: " + cols);

        Object[][] data = new Object[rows][cols];

        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < cols; j++) {

                data[i - 1][j] = formatter.formatCellValue(
                        sheet.getRow(i).getCell(j));
            }
        }

        workbook.close();
        fis.close();

        return data;
    }
}
