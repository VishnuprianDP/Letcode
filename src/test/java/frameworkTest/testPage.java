package frameworkTest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import framework.BaseClass;
import framework.ExcelUtility;
import framework.loginPage;

//Test inherits setup, teardown, driver.
public class testPage extends BaseClass {

	

	    @DataProvider(name = "loginData")
	    public Object[][] getLoginData() throws Exception {

	        // ✅ EXCEL PATH IS GIVEN HERE
	        String excelPath = "src/test/resources/testdata.xlsx";

	        // Sheet name inside Excel
	        return ExcelUtility.getExcelData(excelPath, "Login");
	    }

	    @Test(dataProvider = "loginData")
	    public void loginTest(String username, String password) {

	        loginPage lp = new loginPage(driver);
	        lp.loginSetup(username, password);
	    }
	}
