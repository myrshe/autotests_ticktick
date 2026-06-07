package com.example.UntitledTestSuite.helpers;

import com.example.UntitledTestSuite.models.AccountData;
import com.example.UntitledTestSuite.managers.ApplicationManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginHelper extends HelperBase {

    public LoginHelper(ApplicationManager manager) {
        super(manager);
    }

    public void clickLoginButton() {
        clickElement(By.linkText("Войти"));
    }

    public void enterCredentials(AccountData user) {
        fillField(By.cssSelector("input[autocomplete='username']"), user.getUsername());
        fillField(By.cssSelector("input[autocomplete='current-password']"), user.getPassword());
    }

    public boolean isLoggedIn() {
//        return isElementPresent(By.cssSelector(".project-list, #app .main-view"));
        return driver.findElements(By.id("tl-bar-user")).size() > 0;
    }

    public boolean isLoggedIn(String username) {
        try {
            String currentUser = driver.findElement(
                    By.cssSelector(".user-name")
            ).getText();

            return currentUser.equals(username);

        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        try {
            driver.findElement(By.id("tl-bar-user")).click();

            driver.findElement(
                    By.xpath("//span[text()='Выйти']")
            ).click();
        } catch (Exception e) {
            System.out.println("Logout не выполнен");
        }
    }

    public void login(AccountData user) {
        if (isLoggedIn()) {
            System.out.println("isLoggenIn");
            if (isLoggedIn(user.getUsername())) {
                System.out.println("isLoggenIn2");
                return;
            } logout();
        }
        clickLoginButton();
        enterCredentials(user);
        submitLogin();
        waitForDashboardLoad();
    }

    public void loginExpectingFailure(AccountData user) {
        if (isLoggedIn()) {
            logout();
        }

        clickLoginButton();
        enterCredentials(user);
        submitLogin();

    }

    public void loginIfNeeded(AccountData user) {
        if (isLoggedIn()) {
            return;
        }

        clickLoginButton();
        enterCredentials(user);
        submitLogin();
        waitForDashboardLoad();
    }

    public void submitLogin() {
        clickElement(By.xpath("//button[contains(text(), 'Войти')]"));
    }

    public void waitForDashboardLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".project-list, #app .main-view")
        ));
    }

    private void fillField(By locator, String text) {
        WebElement field = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        field.clear();
        field.sendKeys(text);
    }

    private void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }
}