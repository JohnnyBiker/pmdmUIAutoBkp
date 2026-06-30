package UISteps;


import Pages.PageRepository.hcoSummary_webElements;
import Pages.PageRepository.logoutPage_webElements;
import com.uhg.pmdm.common.ProjectVariables;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import lombok.Setter;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import uiUtility.JS_Executor;
import uiUtility.TakeUIScreenshot;
import uiUtility.TriPredicate;
import uiUtility.decUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.time.Duration;
import java.util.*;
import java.util.function.*;

import static uiUtility.ConditionalWaits.waitUntilClickable;


public class UI_Hooks {
    //Hook Properties
    static public ArrayList<String[]> expectedRows;
    static public Map<String,String> testData;
    static public Map<String,List<String>> testDataList;
    static public WebDriver driver = null;
    static public String browser="",browserZoomPercent="80",incognito="",
            maxWindow="",headless="",closeAllTab="",closeCurrentTab="",
            postSS="",fullWindowSS="", driverPath="", baseUrl="",
            ScenarioName="",enableSeleniumManager="",
            SS_File_Name,env, osEnv,osSize,
            db_url,db_host,db_name,db_port,db_env,db_username,db_password;

    @Setter
    static public int pivotIndex;
    @Setter
    static public boolean isProd;
    public static int ssNumber=0;
    public static Properties setupProperty=null;
    public static Connection con=null;

    //Functional Interfaces
    public static BinaryOperator<Integer> randomInt = (min, max)->(int)(Math.random()*(max-min+1)+min);
    public static BiFunction<List<WebElement>,Integer,String> getNthWebElementText=
            (list, index)->list.get(index).getText();
    public static Function<String,List<WebElement>> getWebElementsByXpath=x->driver.findElements(By.xpath(x));
    public static Predicate<String> isFlagEnabled = flag ->
            flag.equalsIgnoreCase("y") ||
                    flag.equalsIgnoreCase("yes") ||
                    flag.equalsIgnoreCase("true"),
            isStageEnv=envName-> envName.toLowerCase().contains("stg") || envName.toLowerCase().contains("stage"),
            isTestEnv=envName->envName.toLowerCase().contains("test")||envName.toLowerCase().contains("uat"),
            isProdEnv=envName->envName.toLowerCase().contains("prod"),
            isChrome=browser->browser.toLowerCase().contains("chrome")
                    || browser.toLowerCase().contains("google"),
            isEdge=browser-> browser.equalsIgnoreCase("edge") ||
                    browser.equalsIgnoreCase("ms edge")
                    ||browser.equalsIgnoreCase("microsoft edge")
                    ||browser.equalsIgnoreCase("mse");
    public static BiPredicate<String,String>
            isWin64= (osEnv, osSize) -> osEnv.toLowerCase().contains("win") && osSize.equals("64"),
            isWin32= (osEnv, osSize) -> osEnv.toLowerCase().contains("win") && osSize.equals("32"),
            isLin64= (osEnv, osSize) -> osEnv.toLowerCase().contains("lin") && osSize.equals("64"),
            isMac64= (osEnv, osSize) -> osEnv.toLowerCase().contains("mac") && osSize.equals("64"),
            expectedIsNullOrEqualActual=(expected,actual)->expected==null || expected.equals(actual);
    public static BiPredicate<WebElement,String>
            isElementTxtEqualsIgnoreCaseExpected=(w,e)-> w.getText().equalsIgnoreCase(e);

    public static TriPredicate<List<WebElement>,Integer,String> isListElementTxtContainsExpectedOrBlank=(list, index, expected)->
            (list.get(index).getText().toLowerCase().contains(expected.toLowerCase()) || expected.isBlank()),
            isListElementTxtEqualExpected           =(list, index, expected)->list.get(index).getText().equals(expected),
            isListElementTxtEqualsIgnorecaseExpected=(list, index, expected)->list.get(index).getText().equalsIgnoreCase(expected);


    public static Runnable closeCurrentTabExe = () -> driver.close(),
            closeAllTabExe=()->driver.quit(),
            setZoom=()->{
                if(isChrome.test(browser)|| isEdge.test(browser))
                    JS_Executor.zoomChromeAndEdgeBrowser(driver,browserZoomPercent);},
            closeDatabaseConnection=()->{
                try
                {con.close();}
                catch(Exception e){e.printStackTrace();
                    Assertions.fail("Unable to Close DB Connection");}};


    public static boolean equalsDt(String actDt,String expDt)
    {
        List<String> actDtElements = Arrays.asList(actDt.split("/")),
                     expDtElements = Arrays.asList(expDt.split("/"));

        for(String exp:expDtElements)
            if(!actDtElements.contains(exp))
                return false;

        return true;
    }

    @Before(value="@E2E or @e2e",order=2)
    public void beforeE2EScenario()
    {
        db_url="jdbc:db2";
        System.out.println("E2E Hook");
        db_env=setupProperty.getProperty("db_environment");
        db_username=ProjectVariables.getMdmDBUsername();
        db_password=ProjectVariables.getMdmDBPassword();
        //Decoding Password
        int retry=1;
        while(retry<=3) {
            byte[] decodedBytes = Base64.getDecoder().decode(db_password);
            db_password = new String(decodedBytes);
            retry++;
        }
        db_password= decUtil.deCrypt(db_password);

        if(db_env.equalsIgnoreCase("analytic"))
        {
            db_name=  ProjectVariables.getMdmAnalytic_DBName();
            db_host=ProjectVariables.getMdmAnalytic_DBHost();
            db_port=ProjectVariables.getMdmAnalytic_DBPort();
            db_url=db_url + "://"+ db_host+":"+db_port +"/"+db_name;
        }

        if(db_env.equalsIgnoreCase("core"))
        {
            db_name=  ProjectVariables.getMdmCore_DBName();
            db_host=ProjectVariables.getMdmCore_DBHost();
            db_port=ProjectVariables.getMdmCore_DBPort();
            db_url=db_url + "://"+ db_host+":"+db_port +"/"+db_name;
        }
        System.out.println(db_url);
        System.out.println(db_username+" : "+db_password);
    }
    @Before(order=1)
    public void beforeScenario(Scenario scenario) {
        System.out.println("Default Hook");
        try {
            expectedRows=new ArrayList<String[]>();
            testData=new HashMap<String,String>();
            testDataList=new HashMap<String,List<String>>();
            ssNumber=1;
            SS_File_Name=scenario.getName();
            System.out.println(SS_File_Name);
            setupProperty = new Properties();
            FileInputStream inputStream = new FileInputStream("src/main/resources/UI_SetUp_Details.properties");
            setupProperty.load(inputStream);
            browser = setupProperty.getProperty("browser");
            System.out.println("Browser is :"+ browser);
            env=setupProperty.getProperty("Environment");
            set_execution_environment(env);
            browserZoomPercent=setupProperty.getProperty("zoom_percentage");

            incognito=setupProperty.getProperty("Incognito");
            maxWindow=setupProperty.getProperty("MaximizeWindow");
            headless=setupProperty.getProperty("Headless");
            closeAllTab=setupProperty.getProperty("Close_All_Tabs_After_Execution");
            closeCurrentTab=setupProperty.getProperty("Close_Current_Tab_After_Execution");

            osEnv=setupProperty.getProperty("OS_Env");
            osSize=setupProperty.getProperty("OS_Size");
            postSS=setupProperty.getProperty("post_screenshot");
            fullWindowSS=setupProperty.getProperty("FullWindowSS");
            enableSeleniumManager=setupProperty.getProperty("Enable_Selenium_Manager");

            if(!isFlagEnabled.test(enableSeleniumManager)) {
                if (isWin64.test(osEnv, osSize)) {
                    if (isChrome.test(browser))
                        driverPath = setupProperty.getProperty("win64_chromedriver_path");
                    if (isEdge.test(browser))
                        driverPath = setupProperty.getProperty("win64_edgedriver_path");
                }

                if (isLin64.test(osEnv, osSize)) {
                    if (isChrome.test(browser))
                        driverPath = setupProperty.getProperty("lin64_chromedriver_path");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Something went Wrong!..Unable to Load Browser Properties");
        }
        System.out.println("Hook ended");
    }

    // Java
    static public void setDriver() {
        System.out.println("Browser is :" + browser);
        if (isChrome.test(browser)) {
            if (!isFlagEnabled.test(enableSeleniumManager))
                System.setProperty("webdriver.chrome.driver", driverPath);
            ChromeOptions options = new ChromeOptions();
            options.addArguments("disable-extensions");
            if (isFlagEnabled.test(incognito)) options.addArguments("incognito");
            if (isFlagEnabled.test(headless)) options.addArguments("--headless=old");
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            options.setExperimentalOption("useAutomationExtension", false);

            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("linux chrome")) {
            if (!isFlagEnabled.test(enableSeleniumManager))
                System.setProperty("webdriver.chrome.driver", driverPath);
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-gpu");
            options.addArguments("window-size=1920,1080");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-dev-shm-usage");

            driver = new ChromeDriver(options);
            System.out.println("working fine!");
        } else if (isEdge.test(browser)) {
            if (!isFlagEnabled.test(enableSeleniumManager))
                System.setProperty("webdriver.edge.driver", driverPath);
            EdgeOptions options = new EdgeOptions();
            options.addArguments("disable-extensions");
            if (isFlagEnabled.test(incognito)) options.addArguments("incognito");
            if (isFlagEnabled.test(headless)) options.addArguments("--headless");
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            options.setExperimentalOption("useAutomationExtension", false);
            driver = new EdgeDriver(options);
            //driver = new EdgeDriver();
        } else {
            System.out.println("No Such Browser Available (OOS)");
            Assertions.fail("Unable to Open Browser! This Browser doesn't exist");
        }
    }

    public static void launchURL() {
        try {
            setDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            baseUrl = ProjectVariables.UIEnv();
            System.out.println("URL is:" + baseUrl);

            driver.get(baseUrl);
            if (isFlagEnabled.test(maxWindow)) {
                driver.manage().window().maximize();
            }
            setZoom.run();
            Thread.sleep(5000);

            handleLogoutScreenWithRetry(3);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Something went wrong-Page didn't Open");
            Assertions.fail("Something went wrong-Page didn't Open");
        }
    }

    private static void handleLogoutScreenWithRetry(int maxRetries) {
        int attempt = 0;
        boolean clicked = false;
        while (attempt < maxRetries && !clicked) {
            try {
                logoutPage_webElements pageRepo = new logoutPage_webElements(driver);
                String expectedText = " Logged out Successfully. Click ";
                WebElement logoutText = pageRepo.getLogOutText();
                if (logoutText != null && logoutText.isDisplayed() && logoutText.getText().contains(expectedText)) {
                    WebElement signInButtonHere = pageRepo.getSignInLinkHere();
                    waitUntilClickable(driver, signInButtonHere, 20);
                    signInButtonHere.click();
                    Thread.sleep(3000);
                    if (!pageRepo.getSignInLinkHere().isDisplayed()) {
                        clicked = true;
                    }
                }
            } catch (Exception e) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) { /* ignore */ }
            }
            attempt++;
        }
    }

    static  public void set_execution_environment(String envName) {

        ProjectVariables.setEnvironmentName(envName);

        if (System.getProperty("environment") == null) {
            System.setProperty("environment", envName);
            ProjectVariables.setEnvironmentName(envName);
        }
        try {
            InputStream inputStreamConfig = null;

            if (isStageEnv.test(envName)) {
                inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "Stgconfig.properties");
                setPivotIndex(0);
                setProd(false);
            }
            if (isTestEnv.test(envName)) {
                inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "Testconfig.properties");
                setPivotIndex(0);
                setProd(false);
            }
            if (isProdEnv.test(envName)) {
                inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "Prodconfig.properties");
                setPivotIndex(1);
                setProd(true);
            }
            ProjectVariables.setEnvironmentName(envName);

            ProjectVariables.properties = new Properties();
            ProjectVariables.properties.load(inputStreamConfig);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @After
    public void afterScenario(Scenario scenario) throws Exception{
        //Thread.sleep(3000);
        if(isFlagEnabled.test(postSS)) {
            if(isFlagEnabled.test(fullWindowSS))
            {TakeUIScreenshot.captureFullWindowScreenshot();}
            else
            {TakeUIScreenshot.capture(driver);}
        }
        if(isFlagEnabled.test(closeCurrentTab) && driver!=null)
            closeCurrentTabExe.run();
        if(isFlagEnabled.test(closeAllTab) && driver!=null)
            closeAllTabExe.run();
        if(con!=null && !con.isClosed())
            closeDatabaseConnection.run();
    }
}
