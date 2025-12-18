package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String toReadDataFromExcelFile(String sheetName,int rowNum,int cellNum) throws Throwable {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestScriptData.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        String data = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
        wb.close();
        return data;
        
	}
	
	public int toGetLastRowNum(String sheetName) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/TestScriptData.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet(sheetName);
        int rowCount = sh.getLastRowNum();
        return rowCount;
		
	}

}
