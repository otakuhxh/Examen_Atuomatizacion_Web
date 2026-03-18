package com.nttdata.page;

import org.openqa.selenium.By;

public class LoginPage {
    public static By emailInput = By.cssSelector("input[name='email']");
    public static By passwordInput = By.cssSelector("input[name='password']");
    public static By loginButton = By.cssSelector("button#submit-login");
    public static By errorMessage = By.cssSelector(".alert-danger");
}