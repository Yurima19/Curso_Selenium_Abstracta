package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage extends BasePage{


    public HomePage(WebDriver driver){
       super( driver );
       PageFactory.initElements(driver, this);

    }


    @FindBy(id = "signin2")
    private WebElement signin;

    public void clickSignin() {
       signin.click();

    }

    @FindBy(xpath = "//a[@onclick=\"byCat('phone')\"]")
            private WebElement phonesCategory;
    public void clickPhones(){

        phonesCategory.click();
    }

    @FindBy(id ="cartur")
    private WebElement carro;

    public void clickCarro(){

        carro.click();
    }
    @FindBy(xpath ="//a[@onclick=\"byCat('monitor')\"]" )
            private WebElement monitorsCategory;
    public void clickMonitor(){
      monitorsCategory.click();

    }
     @FindBy(xpath ="//a[@onclick=\"byCat('notebook')\"]" )
             private WebElement portatilesCategoria;
    public void clickPortatilesCategoria(){
        portatilesCategoria.click();

    }
    @FindBy(css = "a[data-target='#exampleModal']")
            private WebElement contactoLink;

    public void clickContacto(){
    contactoLink.click();

    }
    @FindBy(id="login2")
            private WebElement loginLink;

    public void clickLogin(){

        loginLink.click();
    }

    @FindBy(id="nameofuser")
            private WebElement userLogueado;

    public String obtenerUserLogueado(){
        wait.until(ExpectedConditions.visibilityOf(userLogueado)).isDisplayed();
        return userLogueado.getText();
    }

    By productos = By.cssSelector("#tbodyid .card-title a");
    public List<String> obtenerNombresProductos(){
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(productos,0));
        return driver.findElements(productos)
                .stream()
                .map(WebElement::getText)
                .toList();
    }
    public String obtenerPrimerProducto(){
        return obtenerNombresProductos().get(0);
    }

    public void esperarCambioProducto(String productoAnterior) {
        wait.until(ExpectedConditions.not(
                ExpectedConditions.textToBePresentInElementLocated(productos, productoAnterior)
        ));
    }
    }



