package Tests;

import Pages.LoginPage;
import Utility.BaseDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import static Utility.BaseDriver.wait;

import static Utility.BaseDriver.driver;

public class LoginTest extends BaseDriver {

    @Test
    public void loginSuccess () throws InterruptedException {
        driver.get(LoginPage.url);

        LoginPage lp = new LoginPage();

        lp.usernameInput.sendKeys("admin");
        Thread.sleep(3000);
        lp.continueButton.click();
        Thread.sleep(3000);

        wait.until(ExpectedConditions.visibilityOf(lp.passwordInput));

        lp.passwordInput.sendKeys("Admin123");
        Thread.sleep(3000);
        lp.loginButton.click();
        Thread.sleep(3000);
    }
}
