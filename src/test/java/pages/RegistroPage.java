package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegistroPage extends BasePage {
    public RegistroPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
        @FindBy(id = "sign-username")
        private WebElement userName;
        @FindBy(id = "sign-password")
        private WebElement passwordUser;
        @FindBy(xpath = "//button[@onclick='register()']")
        private WebElement registroButton;

        public void registroUsser(String usuario, String pass){
            wait.until(ExpectedConditions.visibilityOf(userName));
            userName.clear();
            userName.sendKeys(usuario);
            passwordUser.clear();
            passwordUser.sendKeys(pass);
         registroButton.click();
        }


    }

