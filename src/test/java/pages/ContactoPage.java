package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ContactoPage extends BasePage {

    public ContactoPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);

    }
    By mail = By.id("recipient-email");
    By contact = By.id("recipient-name");
    By mensaje = By.id("message-text");
    By enviarMensajeBtn = By.xpath("//button[@onclick='send()']");

    public void  nuevoMensaje(String correo, String contacto, String texto) {
        find(mail).sendKeys(correo);
        find(contact).sendKeys(contacto);
        find(mensaje).sendKeys(texto);
        find(enviarMensajeBtn).click();

    }

}
