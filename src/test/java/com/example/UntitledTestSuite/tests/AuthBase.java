package com.example.UntitledTestSuite.tests;

import com.example.UntitledTestSuite.models.AccountData;
import com.example.UntitledTestSuite.config.Settings;
import org.junit.BeforeClass;
import org.junit.AfterClass;

public class AuthBase extends TestBase {

    @BeforeClass
    public static void authSetUp() {
        AccountData user = new AccountData(Settings.getLogin(), Settings.getPassword());
        app.login().loginIfNeeded(user);
    }

    @AfterClass
    public static void authTearDown() {
        app.login().logout();
    }
}