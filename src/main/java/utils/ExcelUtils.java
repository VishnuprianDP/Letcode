//package utils;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.IOException;
//
//import org.apache.poi.ss.usermodel.DataFormatter;
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//public class learnApache {
////	public static void main(String[] args) throws IOException {
////		FileInput fis = new FileInput("./test-data/Login-data.xlsx");
////		XSSFWorkbook wbook = new XSSFWorkbook(fis);
////
////		XSSFSheet sheet = wbook.getSheet("Sheet1");
////
////		DataFormatter dft = new DataFormatter();
////
////		int lastRow = sheet.getLastRowNum();
////		short lastCell = sheet.getRow(0).getLastCellNum();
////
////		for (int i = 1; i <= lastRow; i++) {
////
////		    XSSFRow row = sheet.getRow(i);
////		    if (row == null) continue; // skip blank rows
////
////		    for (int j = 0; j < lastCell; j++) {
////
////		        XSSFCell cell = row.getCell(j);
////		        String value = dft.formatCellValue(cell);
////		        System.out.println(value);
////		    }
////		}
////
////		wbook.close();
////		fis.close();
////
////	}
////	
//	
//	public static void main(String[] args)throws IOException {
//		
//		FileInputStream fis=new FileInputStream("./test-data/Login-data.xlsx");
//		XSSFWorkbook wbook=new XSSFWorkbook(fis);
//		XSSFSheet sheet=wbook.getSheet("sheet1");
//				DataFormatter dft=new DataFormatter();
//		int lastRow = sheet.getLastRowNum();
//		short lastCell= sheet.getRow(0).getLastCellNum();
//		for (int i = 1; i <= lastRow; i++) {
//			XSSFRow row = sheet.getRow(i);
//			 if (row == null) continue;
//		
//		for (int j = 0; j < lastCell; j++) {
//			XSSFCell cell = row.getCell(j);
//			String value=dft.formatCellValue(cell);
//			System.out.println(value);
//		}
//		
//		wbook.close();
//		fis.close();
//	}
//	}
//}
package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils {
	
    public static Object[][] getExcelData(String path, String sheetName) throws Exception {

        FileInputStream fis = new FileInputStream(path);
        XSSFWorkbook wb = new XSSFWorkbook(fis); 
        XSSFSheet sheet = wb.getSheet(sheetName);

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getLastCellNum();
       
        //➡️  rows - 1 → skips header, This array is what DataProvider consumes
        Object[][] data = new Object[rows - 1][cols];
        //➡️ DataFormatter avoids type issues,  Converts everything to String safely
        DataFormatter df = new DataFormatter();

//        for (int i = 1; i < rows; i++) {
//            Row row = sheet.getRow(i);
//
//            for (int j = 0; j < cols; j++) {
//                data[i - 1][j] = df.formatCellValue(row.getCell(j));
        
        for (int i = 1; i < rows; i++) {              // start from row 1 (after header)
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = df.formatCellValue(
                        sheet.getRow(i).getCell(j));
      }
        }

        wb.close();
        fis.close();
        return data;
    }
}

