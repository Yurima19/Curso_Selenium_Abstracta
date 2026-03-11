package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage{


    public HomePage(WebDriver driver){
       super( driver );
       PageFactory.initElements(driver, this);

    }


    @FindBy(id = "signin2")
    private WebElement signin;

    public void clickSignin() {
        click(signin);

    }

    By phonesCategory = By.xpath("//a[@onclick=\"byCat('phone')\"]");
    public void clickPhones(){
      click(phonesCategory);
    }

    @FindBy(id ="cartur")
    private WebElement carro;

    public void clickCarro(){

        click(carro);
    }
    By monitorsCategory = By.xpath(("//a[@onclick=\"byCat('monitor')\"]"));
    public void clickMonitor(){
        click(monitorsCategory);

    }

    By portatilesCategoria =By.xpath(("//a[@onclick=\"byCat('notebook')\"]"));
    public void clickPortatilesCategoria(){
        click(portatilesCategoria);

    }

    By contactoLink = By.cssSelector("a[data-target='#exampleModal']");

    public void clickContacto(){
    click(contactoLink);

    }
    By loginLink = By.id("login2");

    public void clickLogin(){
       click(loginLink);
    }

    By userLogueado = By.id("nameofuser");
    public String obtenerUserLogueado(){
       return getText(userLogueado);
    }
}

