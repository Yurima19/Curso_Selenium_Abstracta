package DataProvider;

import org.testng.annotations.DataProvider;

public class DataTest {
    @DataProvider(name= "usuarios")
    public static Object[][] getDataTest() {
        return new Object[][]{
                {"yurima1", "yurima1"},
                {"yurima3", "yurima3"},

        };

    }
}
