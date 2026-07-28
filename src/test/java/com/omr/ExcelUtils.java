package com.omr;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	public String getCellData(String sheetName, int rownum, int cellnum) throws IOException {
		File file = new File(
				"C:\\Users\\Velmurugan\\eclipse-workspace\\Latest\\FrameworkClass930AM\\testdata\\OMR_Login_TestData.xlsx");
		FileInputStream fileInputStream = new FileInputStream(file);
		
