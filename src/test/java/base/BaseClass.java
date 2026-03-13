package base;

import org.openqa.selenium.WebDriver;

import driverfactory.DriverFactory;

import io.cucumber.java.After;

import io.cucumber.java.Before;

import io.cucumber.java.BeforeAll;

import io.cucumber.java.AfterAll;

import io.cucumber.java.Scenario;

public class BaseClass {

    public static WebDriver driver;

    DriverFactory df = new DriverFactory();

    // ── Tracks pass/fail counts across all scenarios ──

    private static int totalTests  = 0;

    private static int passedTests = 0;

    private static int failedTests = 0;

    private static String browserName = "";

    private static long suiteStartTime;

    @Before

    public void setUp(Scenario scenario) {

        // First scenario — print suite header

        if (totalTests == 0) {

            browserName = DriverFactory.prop != null

                ? DriverFactory.prop.getProperty("browser", "chrome")

                : "chrome";

            suiteStartTime = System.currentTimeMillis();

            System.out.println("\n╔══════════════════════════════════════════════════╗");

            System.out.println("║        HEALTH INDEX EVALUATOR — TEST SUITE       ║");

            System.out.println("║              TEAM TESTERS                        ║");

            System.out.println("╚══════════════════════════════════════════════════╝");

            System.out.println("  Browser  : " + browserName.toUpperCase());

            System.out.println("  Started  : " + new java.util.Date());

            System.out.println("──────────────────────────────────────────────────");

        }

        totalTests++;

        System.out.println("\n▶  [TEST " + totalTests + " STARTED]  " + scenario.getName());

        System.out.println("   Tags     : " + scenario.getSourceTagNames());

        System.out.println("   Feature  : " + scenario.getUri());

        driver = df.initDriver();

        browserName = DriverFactory.prop.getProperty("browser", "chrome");

        System.out.println("   Browser  : " + browserName.toUpperCase() + " launched successfully");

    }

    @After

    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {

            failedTests++;

            System.out.println("\n✘  [TEST " + totalTests + " FAILED]   " + scenario.getName());

            System.out.println("   Status  : FAILED ✘");

        } else {

            passedTests++;

            System.out.println("\n✔  [TEST " + totalTests + " PASSED]   " + scenario.getName());

            System.out.println("   Status  : PASSED ✔");

        }

        System.out.println("──────────────────────────────────────────────────");

        if (driver != null) {

            driver.quit();

            driver = null;

            System.out.println("   Browser closed.");

        }

    }

    @io.cucumber.java.AfterAll

    public static void printSummary() {

        long duration = (System.currentTimeMillis() - suiteStartTime) / 1000;

        System.out.println("\n╔══════════════════════════════════════════════════╗");

        System.out.println("║               TEST EXECUTION SUMMARY             ║");

        System.out.println("╚══════════════════════════════════════════════════╝");

        System.out.println("  Browser      : " + browserName.toUpperCase());

        System.out.println("  Total Tests  : " + totalTests);

        System.out.println("  Passed       : " + passedTests + " ✔");

        System.out.println("  Failed       : " + failedTests + " ✘");

        System.out.println("  Pass Rate    : " + (totalTests > 0

                ? (passedTests * 100 / totalTests) : 0) + "%");

        System.out.println("  Duration     : " + duration + " seconds");

        System.out.println("  Completed At : " + new java.util.Date());

        if (failedTests == 0) {

            System.out.println("\n  ✔  ALL TESTS PASSED SUCCESSFULLY!");

        } else {

            System.out.println("\n  ✘  " + failedTests + " TEST(S) FAILED — Please review.");

        }

        System.out.println("══════════════════════════════════════════════════\n");

    }

}
 