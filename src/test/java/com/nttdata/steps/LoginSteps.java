// LoginSteps.java
package com.nttdata.steps;

import com.nttdata.core.DriverManager;
import com.nttdata.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginSteps {
    private WebDriver driver;

    private static WebDriverWait wait;
    public LoginSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email, String password) {
        WebElement emailInput = DriverManager.getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(LoginPage.emailInput));
        emailInput.sendKeys(email);

        driver.findElement(LoginPage.passwordInput).sendKeys(password);
        driver.findElement(LoginPage.loginButton).click();

        DriverManager.esperaMilisegundos(2000);
    }

    public boolean isLoginErrorDisplayed() {
        try {

            driver.findElement(LoginPage.errorMessage).isDisplayed();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
