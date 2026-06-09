package Pages;

import Utility.BaseDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    //Username : Admin
    //Password : Admin123
    //Location : Inpatient Ward

    public static String url = "https://o3.openmrs.org/openmrs/spa/login";

    public LoginPage() {
        PageFactory.initElements(BaseDriver.driver,this);
    }

    @FindBy(id = "username")
    public WebElement usernameInput;

    @FindBy(css = "[type=\"submit\"]")
    public WebElement continueButton;

    @FindBy(id = "password")
    public WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    public WebElement loginButton;
}
