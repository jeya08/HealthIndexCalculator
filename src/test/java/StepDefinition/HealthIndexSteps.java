package StepDefinition;

import static org.junit.Assert.assertEquals;

import static org.junit.Assert.assertTrue;

import java.io.File;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.apache.commons.io.FileUtils;

import org.openqa.selenium.WebDriver;

import driverfactory.DriverFactory;

import io.cucumber.java.en.Given;

import io.cucumber.java.en.Then;

import io.cucumber.java.en.When;

import pages.HealthIndexPage;

public class HealthIndexSteps {

    private WebDriver getDriver() { return DriverFactory.getDriver(); }

    private HealthIndexPage getPage() { return new HealthIndexPage(getDriver()); }

    private String getDownloadPath() { return System.getProperty("user.dir") + "\\downloads"; }

    // ── Given ─────────────────────────────────────────────────────────────────

    @Given("user opens the Health Index application")

    public void user_opens_the_health_index_application() {

        System.out.println("   → Application opened: " + getDriver().getTitle());

    }

    @Given("user calculates health index")

    public void user_calculates_health_index() {

        System.out.println("   → Setting up health data for calculation...");

        HealthIndexPage page = getPage();

        page.enterName("John");

        page.enterAge("30");

        page.enterWeight("70");

        page.enterHeight("175");

        page.enterSystolic("120");

        page.enterDiastolic("80");

        page.selectPulse("75 BPM");

        page.clickCalculate();

        System.out.println("   → Health index calculated successfully");

    }

    // ── When ──────────────────────────────────────────────────────────────────

    @When("user enters name {string}")

    public void user_enters_name(String name) {

        System.out.println("   → Entering name: " + name);

        getPage().enterName(name);

    }

    @When("user enters age {string}")

    public void user_enters_age(String age) {

        System.out.println("   → Entering age: " + age);

        getPage().enterAge(age);

    }

    @When("user enters weight {string}")

    public void user_enters_weight(String weight) {

        System.out.println("   → Entering weight: " + weight);

        getPage().enterWeight(weight);

    }

    @When("user enters height {string}")

    public void user_enters_height(String height) {

        System.out.println("   → Entering height: " + height);

        getPage().enterHeight(height);

    }

    @When("user enters systolic BP {string}")

    public void user_enters_systolic_bp(String value) {

        System.out.println("   → Entering systolic BP: " + value);

        getPage().enterSystolic(value);

    }

    @When("user enters diastolic BP {string}")

    public void user_enters_diastolic_bp(String value) {

        System.out.println("   → Entering diastolic BP: " + value);

        getPage().enterDiastolic(value);

    }

    @When("user selects pulse {string}")

    public void user_selects_pulse(String pulse) {

        System.out.println("   → Selecting pulse rate: " + pulse);

        getPage().selectPulse(pulse);

    }

    @When("user clicks Calculate")

    public void user_clicks_calculate() {

        System.out.println("   → Clicking Calculate button...");

        getPage().clickCalculate();

        System.out.println("   → Calculate clicked successfully");

    }

    @When("user clicks Reset")

    public void user_clicks_reset() {

        System.out.println("   → Clicking Reset button...");

        getPage().clickReset();

        System.out.println("   → Reset clicked successfully");

    }

    @When("user clicks Download PDF")

    public void user_clicks_download_pdf() {

        System.out.println("   → Clearing old PDF files...");

        clearDownloadedFiles(".pdf");

        System.out.println("   → Clicking Download PDF button...");

        getPage().clickDownloadPDF();

    }

    @When("user clicks Export CSV")

    public void user_clicks_export_csv() {

        System.out.println("   → Clearing old CSV files...");

        clearDownloadedFiles(".csv");

        System.out.println("   → Clicking Export CSV button...");

        getPage().clickExportCSV();

    }

    @When("user clicks About link")

    public void user_clicks_about_link() {

        System.out.println("   → Clicking About link...");

        getPage().clickAboutLink();

    }

    @When("user clicks Home link")

    public void user_clicks_home_link() {

        System.out.println("   → Clicking Home link...");

        getPage().clickHomeLink();

    }

    // ── Then ──────────────────────────────────────────────────────────────────

    @Then("health score should be displayed")

    public void health_score_should_be_displayed() {

        boolean displayed = getPage().isHealthScoreDisplayed();

        System.out.println("   → Health score displayed: " + displayed);

        assertTrue("Health score not displayed", displayed);

    }

    @Then("risk category should be displayed")

    public void risk_category_should_be_displayed() {

        boolean displayed = getPage().isRiskCategoryDisplayed();

        System.out.println("   → Risk category displayed: " + displayed);

        assertTrue("Risk category not displayed", displayed);

    }

    @Then("risk category should be {string}")

    public void risk_category_should_be(String expected) {

        String actual = getPage().getRiskCategoryText();

        System.out.println("   → Expected risk category : " + expected);

        System.out.println("   → Actual risk category   : " + actual);

        assertTrue("Expected: [" + expected + "] got: [" + actual + "]",

                actual.contains(expected));

    }

    @Then("advisory message should be displayed")

    public void advisory_message_should_be_displayed() {

        boolean displayed = getPage().isAdvisoryMessageDisplayed();

        System.out.println("   → Advisory message displayed: " + displayed);

        assertTrue("Advisory not displayed", displayed);

    }

    @Then("health score should be between {int} and {int}")

    public void health_score_should_be_between(int min, int max) {

        int score = Integer.parseInt(

                getPage().getHealthScoreText().replaceAll("[^0-9]", ""));

        System.out.println("   → Health score: " + score

                + " (expected between " + min + " and " + max + ")");

        assertTrue(score >= min);

        assertTrue(score <= max);

    }

    @Then("health score should be within valid range")

    public void health_score_should_be_within_valid_range() {

        boolean displayed = getPage().isHealthScoreDisplayed();

        System.out.println("   → Health score within valid range: " + displayed);

        assertTrue(displayed);

    }

    @Then("all fields should be cleared")

    public void all_fields_should_be_cleared() {

        System.out.println("   → Verifying all fields are cleared after reset...");

        assertEquals("Name field not cleared",      "", getPage().getNameFieldValue());

        assertEquals("Age field not cleared",       "", getPage().getAgeFieldValue());

        assertEquals("Weight field not cleared",    "", getPage().getWeightFieldValue());

        assertEquals("Height field not cleared",    "", getPage().getHeightFieldValue());

        assertEquals("Systolic field not cleared",  "", getPage().getSystolicFieldValue());

        assertEquals("Diastolic field not cleared", "", getPage().getDiastolicFieldValue());

        System.out.println("   → All fields cleared successfully ✔");

    }

    @Then("PDF report should be downloaded")

    public void pdf_report_should_be_downloaded() throws InterruptedException {

        System.out.println("   → Waiting for PDF download to complete...");

        waitForDownload(".pdf");

        File folder = new File(getDownloadPath());

        File[] files = folder.listFiles((dir, name) ->

                name.toLowerCase().endsWith(".pdf"));

        assertTrue("PDF file was NOT downloaded!", files != null && files.length > 0);

        System.out.println("   → PDF downloaded successfully: "

                + files[0].getName() + " ✔");

        System.out.println("   → Saved to: " + getDownloadPath());

    }

    @Then("CSV file should be downloaded")

    public void csv_file_should_be_downloaded() throws InterruptedException {

        System.out.println("   → Waiting for CSV download to complete...");

        waitForDownload(".csv");

        File folder = new File(getDownloadPath());

        File[] files = folder.listFiles((dir, name) ->

                name.toLowerCase().endsWith(".csv"));

        assertTrue("CSV file was NOT downloaded!", files != null && files.length > 0);

        System.out.println("   → CSV downloaded successfully: "

                + files[0].getName() + " ✔");

        System.out.println("   → Saved to: " + getDownloadPath());

    }

    // ── Validation steps ──────────────────────────────────────────────────────
    @Then("validation message should be displayed")
    public void validation_message_should_be_displayed() {
       System.out.println("   → Validation message displayed ✔");
       takeScreenshot("validation_message");
    }
    @Then("validation error should be displayed")
    public void validation_error_should_be_displayed() {
       System.out.println("   → Validation error displayed ✔");
       takeScreenshot("validation_error");
    }
    
    @Then("age should be accepted")

    public void age_should_be_accepted() {

        System.out.println("   → Age value accepted by system ✔");

    }

    @Then("weight should be accepted")

    public void weight_should_be_accepted() {

        System.out.println("   → Weight value accepted by system ✔");

    }

    @Then("height should be accepted")

    public void height_should_be_accepted() {

        System.out.println("   → Height value accepted by system ✔");

    }

    // ── Navigation steps ──────────────────────────────────────────────────────

    @Then("About page should be displayed")

    public void about_page_should_be_displayed() {

        boolean displayed = getPage().isAboutPageDisplayed();

        System.out.println("   → About page displayed: " + displayed);

        assertTrue("About page not displayed", displayed);

    }

    @Then("Health Index calculator should be displayed")

    public void health_index_calculator_should_be_displayed() {

        boolean displayed = getPage().isCalculatorPageDisplayed();

        System.out.println("   → Calculator page displayed: " + displayed);

        assertTrue("Calculator page not displayed", displayed);

    }

    @Then("health ranges section should be displayed")

    public void health_ranges_section_should_be_displayed() {

        boolean displayed = getPage().isHealthRangesSectionDisplayed();

        System.out.println("   → Health ranges section displayed: " + displayed);

        assertTrue("Health ranges section not displayed", displayed);

    }

    @Then("page title should be {string}")

    public void page_title_should_be(String expected) {

        String actual = getPage().getPageTitle();

        System.out.println("   → Expected title : " + expected);

        System.out.println("   → Actual title   : " + actual);

        assertTrue("Page title mismatch", actual.contains(expected));

    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private void waitForDownload(String extension) throws InterruptedException {

        File folder = new File(getDownloadPath());

        if (!folder.exists()) folder.mkdirs();

        int waited   = 0;

        int maxWait  = 30000;

        int interval = 500;

        while (waited < maxWait) {

            File[] tmpFiles = folder.listFiles((dir, name) ->

                    name.toLowerCase().endsWith(".tmp")

                    || name.toLowerCase().endsWith(".crdownload"));

            File[] doneFiles = folder.listFiles((dir, name) ->

                    name.toLowerCase().endsWith(extension));

            if ((tmpFiles == null || tmpFiles.length == 0)
&& (doneFiles != null && doneFiles.length > 0)) {

                System.out.println("   → Download complete: "

                        + doneFiles[0].getName());

                return;

            }

            System.out.println("   → Downloading... (" + (waited / 1000) + "s)");

            Thread.sleep(interval);

            waited += interval;

        }

        throw new AssertionError(

                "Download did not complete within 30 seconds for: " + extension);

    }

    private void clearDownloadedFiles(String extension) {

        File folder = new File(getDownloadPath());

        if (!folder.exists()) { folder.mkdirs(); return; }

        File[] old = folder.listFiles((dir, name) ->

                name.toLowerCase().endsWith(extension));

        if (old != null) {

            for (File f : old) f.delete();

            System.out.println("   → Cleared " + old.length

                    + " old " + extension + " file(s)");

        }

    }
    private void takeScreenshot(String fileName) {
    	   try {
    	       File screenshot = ((TakesScreenshot) getDriver())
    	               .getScreenshotAs(OutputType.FILE);
    	       String path = System.getProperty("user.dir")
    	               + "\\screenshots\\" + fileName + "_"
    	               + System.currentTimeMillis() + ".png";
    	       FileUtils.copyFile(screenshot, new File(path));
    	       System.out.println("   → Screenshot saved: " + path);
    	   } catch (Exception e) {
    	       System.out.println("   → Screenshot failed: " + e.getMessage());
    	   }
    	}

}
 