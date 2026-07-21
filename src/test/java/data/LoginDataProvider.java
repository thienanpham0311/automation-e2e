package data;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][]{

                {
                        "nrt16sep@gmail.com",
                        "Abc123##",
                        true
                },

                {
                        "abc@gmail.com",
                        "123456",
                        false
                },

                {
                        "anpham@gmail.com",
                        "abc123",
                        false
                },

                {
                        "anp",
                        "gegegetest",
                        false
                }
        };
    }
}
