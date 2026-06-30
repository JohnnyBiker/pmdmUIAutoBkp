package uiUtility;

import UISteps.UI_Hooks;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import static uiUtility.ConditionalWaits.waitUntilClickable;


public class MouseActions extends UI_Hooks {
    public  static  void userDoubleClicks(WebElement ele)
    {
        Actions act=new Actions(driver);
        waitUntilClickable(driver,ele,20);
        act.doubleClick(ele).build().perform();
    }
    public  static  void userMoveCursonTo(WebElement ele)
    {
        Actions act=new Actions(driver);

        act.moveToElement(ele).build().perform();
    }
    public  static  void userMouseClicks(WebElement ele)
    {
        Actions act=new Actions(driver);
        waitUntilClickable(driver,ele,20);
        act.click(ele).build().perform();
    }
}

//Not refactored yet
