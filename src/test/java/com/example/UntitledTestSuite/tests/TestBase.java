package com.example.UntitledTestSuite.tests;

import com.example.UntitledTestSuite.managers.ApplicationManager;
import org.junit.*;

public class TestBase {
    protected static ApplicationManager app;
    @BeforeClass
    public static void setUp() {
        app = ApplicationManager.getInstance();
        app.navigation().openLoginPage();
    }

    @AfterClass
    public static void tearDown() {
        ApplicationManager.tearDownInstance();
    }
}