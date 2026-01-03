package Dataprovider;

import org.testng.annotations.DataProvider;
import utils.ExcelUtils;

public class DataProviders {


	@DataProvider(name = "loginData")
    public Object[][] dataProviderLogin() throws Exception {
        return ExcelUtils.getExcelData("./test-data/Login-data.xlsx", "sheet1");

	

    }
}
