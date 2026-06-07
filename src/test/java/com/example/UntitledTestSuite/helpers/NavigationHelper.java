package com.example.UntitledTestSuite.helpers;

import com.example.UntitledTestSuite.managers.ApplicationManager;

public class NavigationHelper extends HelperBase {
    private final String baseUrl;

    public NavigationHelper(ApplicationManager manager, String baseUrl) {
        super(manager);
        this.baseUrl = baseUrl;
    }

    public void openLoginPage() {
        openPage(baseUrl);
    }

    public void openPage(String url) {
        driver.get(url);
    }
}