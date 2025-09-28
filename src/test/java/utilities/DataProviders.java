package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	//DataProvider 1
    @DataProvider(name="LoginData")
	public String[][] getData() throws IOException {
		
		String path=".\\testData\\Opencart_LoginData.xlsx";
		
		ExcelUtility xlutil= new ExcelUtility(path);
		
		int totalrows=xlutil.getRowCount("sheet1");
		int totalcols=xlutil.getCellCount("sheet1",1);
		
		//created for two dimension array which can store the data user and password
		String[][] logindata= new String[totalrows][totalcols];
		
		//1   //read the data from xl storing in two deminsional array

		for(int i=1; i<=totalrows;i++) {
			
			for(int j=0; j<totalcols; j++) {
				
				logindata[i-1][j]=xlutil.getCellData("Sheet1", i, j);
			}
		}
		
		//returning two dimension array
		return logindata;
	}
	
	    //DataProvider 2
	
		//DataProvider 3
		
		//DataProvider 4

}
