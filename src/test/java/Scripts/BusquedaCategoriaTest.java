package Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import java.time.Duration;


public class BusquedaCategoriaTest {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    //Mostrar productos por categoria Monitor
    @Test
    public void busquedaCelularTest() {
        HomePage home = new HomePage(driver);
        home.clickPhones();
        String productoPhone= home.obtenerPrimerProducto();
        System.out.println("Celular: "+ productoPhone);
        home.clickMonitor();
        home.esperarCambioProducto(productoPhone);
        String productoMonitor= home.obtenerPrimerProducto();
        System.out.println("Monitor: "+ productoMonitor);
        Assert.assertNotEquals(productoPhone, productoMonitor,
                "❌ El producto no cambió al cambiar de categoría");


    }



    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}





