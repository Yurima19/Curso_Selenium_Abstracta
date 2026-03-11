package Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import java.time.Duration;


public class BusquedaCategoriaTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    //Mostrar productos por categoria monitor
  @Test
  public void busquedaMonitorTest() {
      HomePage home = new HomePage(driver);
      home.clickMonitor();
        }
    //Mostrar productos por categoria monitor

    @Test
  public void busquedaTelefonoTest2()
    {
    HomePage home = new HomePage(driver);
    home.clickPhones();
    }
   @Test
   public void busquedaPortatilTest3(){
        HomePage home = new HomePage(driver);
        home.clickPortatilesCategoria();
    }

@AfterMethod
    public void  tearDown()
    {
        driver.quit();
    }
  }





