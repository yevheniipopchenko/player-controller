package com.playercontroller.tests;

import com.playercontroller.config.ConfigurationManager;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    @BeforeSuite(alwaysRun = true)
    @Step("Initialize test suite")
    public void initTestSuite() {
        logger.info("=== Starting Test Suite ===");
        logger.info("Base URL: {}", ConfigurationManager.getBaseUrl());
        logger.info("Thread count: {}", ConfigurationManager.getThreadCount());
        logger.info("Timeout: {} seconds", ConfigurationManager.getTimeoutSeconds());
        logger.info("Supervisor login: {}", ConfigurationManager.getSupervisorLogin());
        logger.info("Admin login: {}", ConfigurationManager.getAdminLogin());
    }

    @Step("{stepDescription}")
    protected void logStep(String stepDescription) {
        logger.info("STEP: {}", stepDescription);
    }

    @Step("Verify: {verification}")
    protected void logVerification(String verification) {
        logger.info("VERIFY: {}", verification);
    }

}