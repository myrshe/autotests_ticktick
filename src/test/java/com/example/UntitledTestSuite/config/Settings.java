package com.example.UntitledTestSuite.config;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class Settings {

    private static final String FILE = "Settings.xml";

    private static String baseUrl;
    private static String login;
    private static String password;

    private static Document document;

    static {
        try {
            File file = new File(FILE);

            if (!file.exists()) {
                throw new RuntimeException("Settings file not found");
            }

            document = DocumentBuilderFactory
                    .newInstance()
                    .newDocumentBuilder()
                    .parse(file);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getBaseUrl() {
        if (baseUrl == null) {
            baseUrl = document.getElementsByTagName("baseUrl")
                    .item(0)
                    .getTextContent();
        }
        return baseUrl;
    }

    public static String getLogin() {
        if (login == null) {
            login = document.getElementsByTagName("login")
                    .item(0)
                    .getTextContent();
        }
        return login;
    }

    public static String getPassword() {
        if (password == null) {
            password = document.getElementsByTagName("password")
                    .item(0)
                    .getTextContent();
        }
        return password;
    }
}