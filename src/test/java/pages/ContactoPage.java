package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactoPage extends BasePage {

    public ContactoPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);

    }
    @FindBy(id ="recipient-email" )
            private WebElement mail;
    @FindBy(id="recipient-name")
            private WebElement contact;
    @FindBy(id = "message-text")
            private WebElement mensaje;
    @FindBy(xpath = "//button[@onclick='send()']")
            private WebElement enviarMensajeBtn;


    public void  nuevoMensaje(String correo, String contacto, String texto) {
        mail.sendKeys(correo);
        contact.sendKeys(contacto);
        mensaje.sendKeys(texto);
        enviarMensajeBtn.click();

    }

}
