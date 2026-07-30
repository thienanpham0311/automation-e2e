package data;

import org.testng.annotations.DataProvider;
import utils.ExcelReader;

public class LoginExcelDataProvider {

    @DataProvider(name = "loginExcelData")
    public static Object[][] loginExcelData() {

        String filePath =
                "src/test/resources/testdata/LoginData.xlsx";

        Object[][] data = ExcelReader.readExcel(
                filePath,
                "Login",
                "LOGIN_INVALID");

        for (int i = 0; i < data.length; i++) {

            data[i][2] = Boolean.parseBoolean(
                    (String) data[i][2]
            );
        }

        return data;
    }
}