package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataUtil {


	public static File file= new File(System.getProperty("user.dir")+"\\src\\test\\resources\\TestUsersData.xlsx");
	
	public static HashMap<String,String> getUserData(String userkey) throws Exception {
		
		HashMap<String,String> data =new HashMap<String,String>();
	
		FileInputStream fis = new FileInputStream(file);
		XSSFWorkbook workBook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workBook.getSheet("users");
			for(Row row: sheet)
			{
				if(row.getCell(0).getStringCellValue().equalsIgnoreCase(userkey))
				{
					data.put("username",row.getCell(1).getStringCellValue());
					data.put("password",row.getCell(2).getStringCellValue());
					break;
				}
			}
		
		workBook.close();
		fis.close();
		return data;

	}

}