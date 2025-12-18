package DDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToReadDataFromExcel {

	public static void main(String[] args) throws Throwable {
         FileInputStream fis=new FileInputStream("./src/test/resources/TestScriptData.xlsx");
         Workbook wb = WorkbookFactory.create(fis);
         Sheet sh = wb.getSheet("Campaigns");
         Row r = sh.getRow(1);
         String campaignName = r.getCell(2).getStringCellValue();
         String targetSize = r.getCell(3).getStringCellValue();//make the int value in to string by '30 and save then it will fetch
         
         System.out.println(campaignName);
         System.out.println(targetSize);

	}

}
