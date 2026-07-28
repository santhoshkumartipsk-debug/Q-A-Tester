package Excelutilities;


import java.io.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    static String path = "src/test/resources/TestData.xlsx";

    // ======================
    // READ DATA
    // ======================
    public static String getCellData(String sheetName, int rowNo, int cellNo) {

        try {

            FileInputStream fis = new FileInputStream(path);
            Workbook wb = WorkbookFactory.create(fis);

            Sheet sheet = wb.getSheet(sheetName);
            Row row = sheet.getRow(rowNo);
            Cell cell = row.getCell(cellNo);

            DataFormatter df = new DataFormatter();
            String value = df.formatCellValue(cell);

            wb.close();
            fis.close();

            return value;

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    // ======================
    // WRITE DATA (Order ID)
    // ======================
    public static void setCellData(String sheetName, int rowNo, int cellNo, String value) {

        try {

            FileInputStream fis = new FileInputStream(path);
            Workbook wb = new XSSFWorkbook(fis);

            Sheet sheet = wb.getSheet(sheetName);

            if (sheet == null) {
                sheet = wb.createSheet(sheetName);
            }

            Row row = sheet.getRow(rowNo);
            if (row == null) {
                row = sheet.createRow(rowNo);
            }

            Cell cell = row.createCell(cellNo);
            cell.setCellValue(value);

            fis.close();

            FileOutputStream fos = new FileOutputStream(path);
            wb.write(fos);

            fos.close();
            wb.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
