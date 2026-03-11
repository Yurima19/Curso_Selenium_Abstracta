package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class PedidoPage extends BasePage {

    public PedidoPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);

    }

    By name = By.id("name");
    By country = By.id("country");
    By city = By.id("city");
    By card = By.id("card");
    By month = By.id("month");
    By year = By.id("year");
    By compra = By.xpath("//button[@onclick='purchaseOrder()']");

  @Step("Completando datos del pedido")
    public void realizarPedido(String nombre, String pais, String ciudad, String tarjeta, String mes, String anno) {
        find(name).sendKeys(nombre);
        find(country).sendKeys(pais);
        find(city).sendKeys(ciudad);
        find(card).sendKeys(tarjeta);
        find(month).sendKeys(mes);
        find(year).sendKeys(anno);
        find(compra).click();


    }

    By alertaCompra = By.cssSelector("div.sweet-alert.showSweetAlert.visible");

  @Step("Verifico que que muestre la alerta de compra")
    public boolean isAlertPresent(){
       return find(alertaCompra).isDisplayed();

    }

    }



