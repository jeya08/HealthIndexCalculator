package driverfactory;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import io.github.bonigarcia.wdm.WebDriverManager;
public class DriverFactory {
   public static WebDriver driver;
   public static Properties prop;
   public WebDriver initDriver() {
       prop = new Properties();
       try {
           FileInputStream fis = new FileInputStream(
               System.getProperty("user.dir")
               + "/src/test/resources/config/config.properties");
           prop.load(fis);
       } catch (IOException e) {
           e.printStackTrace();
       }
       String browser      = prop.getProperty("browser");
       int implicitWait    = Integer.parseInt(prop.getProperty("implicitWait",    "10"));
       int pageLoadTimeout = Integer.parseInt(prop.getProperty("pageLoadTimeout", "20"));
       String downloadPath = System.getProperty("user.dir") + "\\downloads";
       if (browser.equalsIgnoreCase("chrome")) {
           WebDriverManager.chromedriver().setup();
           Map<String, Object> prefs = new HashMap<>();
           prefs.put("download.default_directory",  downloadPath);
           prefs.put("download.prompt_for_download", false);
           prefs.put("download.directory_upgrade",   true);
           prefs.put("safebrowsing.enabled",          true);
           ChromeOptions options = new ChromeOptions();
           options.setExperimentalOption("prefs", prefs);
           driver = new ChromeDriver(options);
       } else if (browser.equalsIgnoreCase("edge")) {
           WebDriverManager.edgedriver()
               .setup();
           Map<String, Object> prefs = new HashMap<>();
           prefs.put("download.default_directory",  downloadPath);
           prefs.put("download.prompt_for_download", false);
           prefs.put("download.directory_upgrade",   true);
           prefs.put("safebrowsing.enabled",          true);
           EdgeOptions options = new EdgeOptions();
           options.setExperimentalOption("prefs", prefs);
           driver = new EdgeDriver(options);
       } else if (browser.equalsIgnoreCase("firefox")) {
           WebDriverManager.firefoxdriver()
               .setup();
           FirefoxProfile profile = new FirefoxProfile();
           profile.setPreference("browser.download.folderList",           2);
           profile.setPreference("browser.download.dir",                   downloadPath);
           profile.setPreference("browser.download.useDownloadDir",        true);
           profile.setPreference("browser.helperApps.neverAsk.saveToDisk",
                   "application/pdf,text/csv,application/octet-stream");
           profile.setPreference("pdfjs.disabled", true);
           FirefoxOptions options = new FirefoxOptions();
           options.setProfile(profile);
           driver = new FirefoxDriver(options);
       }
       driver.manage().window().maximize();
       driver.manage().deleteAllCookies();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
       driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
       driver.get(prop.getProperty("url"));
       return driver;
   }
   public static WebDriver getDriver() {
       return driver;
   }
}