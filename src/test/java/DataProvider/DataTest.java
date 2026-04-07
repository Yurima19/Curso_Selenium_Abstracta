package DataProvider;

import org.testng.annotations.DataProvider;

public class DataTest {
    @DataProvider(name= "usuarios")
    public static Object[][] getDataTest() {
        return new Object[][]{
                {"yurima1", "yurima1","This user already exist."},
                {"abc", "","Please fill out Username and Password."},
                {"","123**","Please fill out Username and Password."},
                {"Juan_Tester123","Juan2026**++","Sign up successful."}

        };

    }
}
