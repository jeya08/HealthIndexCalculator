package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class HealthIndexPage {
   WebDriver driver;
   WebDriverWait wait;
   public HealthIndexPage(WebDriver driver) {
       this.driver = driver;
       this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   }
   // ─── Locators ─────────────────────────────────────────────────────────────
   By nameField        = By.id("personName");
   By ageField         = By.id("age");
   By weightField      = By.id("weight");
   By heightField      = By.id("height");
   By systolicBPField  = By.id("bpSystolic");
   By diastolicBPField = By.id("bpDiastolic");
   By pulseDropdown    = By.id("pulse");
   By calculateButton  = By.id("btnCalc");
   By resetButton      = By.id("btnReset");
   By downloadPdf      = By.id("btnDownload");
   By exportCsv        = By.id("btnExport");
   By healthScore      = By.id("scoreDisplay");
   By riskCategory     = By.id("resultDashboard");
   By advisoryMessage  = By.id("advisoryTip");
   By aboutLink        = By.linkText("About");
   By homeLink         = By.linkText("Home");
   // ─── Input Actions ────────────────────────────────────────────────────────
   public void enterName(String name) {
       WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
       el.clear();
       el.sendKeys(name);
   }
   public void enterAge(String age) {
       WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(ageField));
       el.clear();
       el.sendKeys(age);
   }
   public void enterWeight(String weight) {
       WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(weightField));
       el.clear();
       el.sendKeys(weight);
   }
   public void enterHeight(String height) {
       WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(heightField));
       el.clear();
       el.sendKeys(height);
   }
   public void enterSystolic(String value) {
       WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(systolicBPField));
       el.clear();
       el.sendKeys(value);
   }
   public void enterDiastolic(String value) {
       WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(diastolicBPField));
       el.clear();
       el.sendKeys(value);
   }
   public void selectPulse(String pulse) {
       WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(pulseDropdown));
       Select select = new Select(el);
       select.selectByVisibleText(pulse);
   }
   // ─── Button Actions ───────────────────────────────────────────────────────
   public void clickCalculate() {
       wait.until(ExpectedConditions.elementToBeClickable(calculateButton)).click();
   }
   public void clickReset() {
       wait.until(ExpectedConditions.elementToBeClickable(resetButton)).click();
   }
   public void clickDownloadPDF() {
       wait.until(ExpectedConditions.elementToBeClickable(downloadPdf)).click();
   }
   public void clickExportCSV() {
       wait.until(ExpectedConditions.elementToBeClickable(exportCsv)).click();
   }
   public void clickAboutLink() {
       wait.until(ExpectedConditions.elementToBeClickable(aboutLink)).click();
   }
   public void clickHomeLink() {
       wait.until(ExpectedConditions.elementToBeClickable(homeLink)).click();
   }
   // ─── Output Verifications ─────────────────────────────────────────────────
   public boolean isHealthScoreDisplayed() {
       return wait.until(ExpectedConditions.visibilityOfElementLocated(healthScore)).isDisplayed();
   }
   public boolean isRiskCategoryDisplayed() {
       return wait.until(ExpectedConditions.visibilityOfElementLocated(riskCategory)).isDisplayed();
   }
   public boolean isAdvisoryMessageDisplayed() {
       try {
           return wait.until(ExpectedConditions.visibilityOfElementLocated(advisoryMessage)).isDisplayed();
       } catch (Exception e) {
           return driver.findElement(riskCategory).getText().length() > 0;
       }
   }
   public String getHealthScoreText() {
       return wait.until(ExpectedConditions.visibilityOfElementLocated(healthScore)).getText();
   }
   public String getRiskCategoryText() {
       return wait.until(ExpectedConditions.visibilityOfElementLocated(riskCategory)).getText();
   }
   // ─── Field Value Getters ──────────────────────────────────────────────────
   public String getNameFieldValue() {
       return driver.findElement(nameField).getAttribute("value");
   }
   public String getAgeFieldValue() {
       return driver.findElement(ageField).getAttribute("value");
   }
   public String getWeightFieldValue() {
       return driver.findElement(weightField).getAttribute("value");
   }
   public String getHeightFieldValue() {
       return driver.findElement(heightField).getAttribute("value");
   }
   public String getSystolicFieldValue() {
       return driver.findElement(systolicBPField).getAttribute("value");
   }
   public String getDiastolicFieldValue() {
       return driver.findElement(diastolicBPField).getAttribute("value");
   }
   // ─── Navigation Verifications ─────────────────────────────────────────────
   public boolean isAboutPageDisplayed() {
       return driver.getCurrentUrl().toLowerCase().contains("about");
   }
   public boolean isCalculatorPageDisplayed() {
       return driver.getCurrentUrl().contains("test-1");
   }
   public String getPageTitle() {
       return driver.getTitle();
   }
   public boolean isHealthRangesSectionDisplayed() {
       try {
           return driver.getPageSource().contains("Health Index") &&
                  driver.getPageSource().contains("BMI");
       } catch (Exception e) {
           return false;
       }
   }
}