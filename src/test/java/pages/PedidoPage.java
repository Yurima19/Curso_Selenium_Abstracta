package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PedidoPage extends BasePage {

    public PedidoPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);

    }
    @FindBy(id="name")
    private WebElement name;
   @FindBy(id = "country")
   private WebElement country;
    @FindBy(id="city")
    private WebElement city;
    @FindBy(id="card")
    private WebElement card;
    @FindBy(id="month")
    private WebElement month;
    @FindBy(id="year")
    private WebElement year;
    @FindBy(xpath = "//button[@onclick='purchaseOrder()']")
    private WebElement compra;

  @Step("Completando datos del pedido")
    public void realizarPedido(String nombre, String pais, String ciudad, String tarjeta, String mes, String anno) {
        name.sendKeys(nombre);
       country.sendKeys(pais);
       city.sendKeys(ciudad);
       card.sendKeys(tarjeta);
       month.sendKeys(mes);
       year.sendKeys(anno);
       compra.click();


    }
     @FindBy(css = "div.sweet-alert.showSweetAlert.visible")
     private WebElement alertaCompra;
  @Step("Verifico que que muestre la alerta de compra")
    public boolean isAlertPresent(){
       return alertaCompra.isDisplayed();

    }
public String compraTexto(){
    return alertaCompra.getText();
}
    }



