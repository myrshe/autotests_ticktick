package com.example.UntitledTestSuite.managers;

import com.example.UntitledTestSuite.helpers.LoginHelper;
import com.example.UntitledTestSuite.helpers.NavigationHelper;
import com.example.UntitledTestSuite.helpers.TaskHelper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import com.example.UntitledTestSuite.config.Settings;

public class ApplicationManager {

    private static ThreadLocal<ApplicationManager> appInstance = new ThreadLocal<>();

    private WebDriver driver;
    private WebDriverWait wait;
    private final String baseUrl;

    private NavigationHelper navigation;
    private LoginHelper login;
    private TaskHelper task;

    private ApplicationManager() {
        driver = new ChromeDriver();
        baseUrl = Settings.getBaseUrl();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        navigation = new NavigationHelper(this, baseUrl);
        login = new LoginHelper(this);
        task = new TaskHelper(this);
    }

    public static ApplicationManager getInstance() {
        if (appInstance.get() == null) {
            ApplicationManager newInstance = new ApplicationManager();
            appInstance.set(newInstance);
        }
        return appInstance.get();
    }

    public static void tearDownInstance() {
        ApplicationManager app = appInstance.get();
        if (app != null && app.driver != null) {
            app.driver.quit();
            appInstance.remove();
        }
    }

    public WebDriver getDriver() { return driver; }
    public WebDriverWait getWait() { return wait; }
    public NavigationHelper navigation() { return navigation; }
    public LoginHelper login() { return login; }
    public TaskHelper task() { return task; }

    private void stop() {
        if (driver != null) driver.quit();
    }
}