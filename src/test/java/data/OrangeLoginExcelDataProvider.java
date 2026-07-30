package data;

import org.testng.annotations.DataProvider;
import utils.ExcelReader;


public class OrangeLoginExcelDataProvider {

    private static final String FILE_PATH =
            "src/test/resources/testdata/OrangeHRM_LoginData.xlsx";

    private static final String SHEET_NAME = "LoginData";

    @DataProvider(name = "loginData")
    public static Object[][] loginData() {
        return ExcelReader.readExcel(FILE_PATH, SHEET_NAME);
    }
}