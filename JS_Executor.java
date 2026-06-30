package uiUtility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Optional;

public class JS_Executor {

    public static void jsClick(WebDriver driver, WebElement buttonElement)
    {
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].click()",buttonElement);
    }

    public static void scroll(WebDriver driver, Point cordinates){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy"+cordinates);
    }
    public static void scrollToCordinate(WebDriver driver, int x,int y){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy("+x+","+y+")");
    }
    public static void scrollToElement(WebDriver driver, WebElement ele){
        Point cordinates = ele.getLocation();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy"+cordinates);
    }
    public static void zoomChromeAndEdgeBrowser(WebDriver driver,String zoomPercent)
    {
        String browserZoomPercent=zoomPercent.split("%")[0];
        for(int i=0;i<browserZoomPercent.length();i++) {
            if (!Character.isDigit(browserZoomPercent.charAt(i)))
            { browserZoomPercent = "100";
                break; }
        }
       // System.out.println(zoomPercent);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom = '"+browserZoomPercent+"%'");
    }
    public static void zoomChromeAndEdgeBrowser(WebDriver driver,int zoomPercent)
    {
        System.out.println(zoomPercent);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom = '"+zoomPercent+"%'");
    }

    public static void borderElement
            (WebDriver driver, WebElement element )
    {
        borderElement( driver,  element,  "red" , "3", "solid");
    }
    public static void borderElement
            (WebDriver driver, WebElement element, String colour )
    {
        borderElement( driver,  element,  colour , "3", "solid");
    }
    public static void borderElement
            (WebDriver driver, WebElement element, String colour ,String thickness)
    {
        borderElement( driver,  element,  colour , thickness, "solid");
    }
    public static void borderElement
    (WebDriver driver, WebElement element, String colour ,String thickness,String type)
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].style.border='"+thickness+"px "
                        +type+" "+colour+"';" ,
                element);
    }
    public static void highlightElement(WebDriver driver, WebElement element,String colour) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                        "arguments[0].style.backgroundColor='"+colour+"';",
                element);
    }
    public static void highlightElement(WebDriver driver, WebElement element) {
        highlightElement(driver, element, "yellow");
    }
}

// Not refactored yet
