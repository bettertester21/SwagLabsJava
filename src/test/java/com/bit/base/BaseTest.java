package com.bit.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
//import java.util.logging.Logger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.bit.utilities.ExcelReader;

public class BaseTest {

    protected static  WebDriver driver = null;
    protected WebDriverWait wait = null;
    public ExcelReader excel = null;
    protected Properties config = new Properties();
    public FileInputStream fis = null;
    //    protected static Logger log;
//    public static final Logger log = Logger.getLogger(BaseTest.class.getName());
    public static final Logger log = LogManager.getLogger(BaseTest.class.getName());
    // protected static String browser, appUrl;
    // protected String userDir = System.getProperty("user.dir");
    // public String path = userDir + "/src/test/resources/testdata/Testdata.xlsx";


    @BeforeSuite
    public void setUp() {
        log.info("In start of the setUp()");
        String userDir="", browser="", appUrl="", path="";
        int implicitWait, explicitWait;
//    Platform platform = Platform.getCurrent();
        Platform platform = Platform.getCurrent();
        log.info("Current Platform: " + platform);
        log.info("Platform is: " + platform.toString());

        userDir = System.getProperty("user.dir");
        path = userDir + "/src/test/resources/testdata/Testdata.xlsx";
        File file = new File(userDir + "/src/test/resources/configs/log4j2.xml");
        LoggerContext context = (LoggerContext) LogManager.getContext(false);
        context.setConfigLocation(file.toURI());

        excel = new ExcelReader(path);
        if (driver == null) {
            try {
                fis = new FileInputStream(userDir + "/src/test/resources/configs/config.properties");
            } catch (FileNotFoundException e) {
                // TODO Auto-generated catch block
                log.info(e.getMessage());
            }
            try {
                config.load(fis);
                log.info("Config file is loaded!");
            } catch (IOException e) {
                // TODO Auto-generated catch block
                log.info(e.getMessage());
            }


            browser = config.getProperty("browser");
            log.info("Browser: " + browser);
            appUrl = config.getProperty("url");
            log.info("appUrl: " + appUrl);
            implicitWait = Integer.parseInt(config.getProperty("implicit.wait"));
            explicitWait = Integer.parseInt(config.getProperty("explicit.wait"));
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--no-sandbox");
                options.addArguments("--headless"); //!!!should be enabled for Jenkins
                options.addArguments("--disable-dev-shm-usage"); //!!!should be enabled for Jenkins
                options.addArguments("--window-size=1920x1080"); //!!!should be enabled for Jenkins
            if (browser.equalsIgnoreCase("CHROME")) {
                switch (platform) {
                    case MAC:
                        log.info("MAC Platform");
//                        driver = new ChromeDriver();
                        driver = new ChromeDriver(options);
                        break;
                    case WINDOWS:
                        log.info("WINDOWS Platform");
//                        driver = new ChromeDriver();
                        driver = new ChromeDriver(options);
                        break;

                    case LINUX:
                        log.info("LINUX Platform");
//                        driver = new ChromeDriver();
                        driver = new ChromeDriver(options);
                        break;
                    default:
                        log.info("Please select valid browser!\n");
                        driver = new ChromeDriver(options);
                        break;
                }


//                driver = new ChromeDriver(options);
//                WebDriverManager.chromedriver().setup();
//                driver = new ChromeDriver();
                wait = new WebDriverWait(driver, Duration.ofMinutes(explicitWait));
                log.info("Chrome browser is loaded!");
                driver.manage().window().maximize();
                driver.get(appUrl);
            }
            
        }
        

        log.info("In end of the setUp()");
    }

    @AfterSuite
    public void tearDown() {
        log.info("In start of the tearDown()");
        if (driver != null) {
            driver.quit();
            log.info("Browser is closed!");
        }
        log.info("In end of the tearDown()");
    }

    public WebDriver getDriver() {
        return driver;
    }

}