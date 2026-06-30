package uiUtility;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ConditionalWaits {
    public static void waitUntilClickable(WebDriver driver, WebElement element,int secDuration)
    {
        try{
            WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(secDuration));
            w.until(ExpectedConditions.elementToBeClickable(element));
        }
        catch(TimeoutException e)
        {
            Assertions.fail("Element is not Clickable->"+element);
        }

    }

    public static void waitUntilVisible(WebDriver driver, WebElement element,int secDuration)
    {
        WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(secDuration));
        w.until(ExpectedConditions.visibilityOf(element));
    }
    public static void waitUntilElementIsSelected(WebDriver driver, WebElement element,int secDuration)
    {
        try{
        WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(secDuration));
        w.until(ExpectedConditions.elementToBeSelected(element));
        }
        catch(Exception e)
        {
            Assertions.fail("Element is not Selected->"+element);
        }
    }

    public static void waitUntilAlertIsPresent(WebDriver driver,int secDuration)
    {
        WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(secDuration));
        w.until(ExpectedConditions.alertIsPresent());
    }

    public static void waitUntilVisibilityOfAllElementsByXpath(WebDriver driver, String xp,int secDuration)
    {
        WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(secDuration));
        w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xp)));
    }
    public static void waitUntilVisibilityOfAllListElements(WebDriver driver, List<WebElement> wl, int secDuration)
    {
        WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(secDuration));
        w.until(ExpectedConditions.visibilityOfAllElements(wl));
    }



}
