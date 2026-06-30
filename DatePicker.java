package uiUtility;

import UISteps.UI_Hooks;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static uiUtility.ConditionalWaits.waitUntilClickable;
import static uiUtility.ConditionalWaits.waitUntilVisibilityOfAllListElements;
import static uiUtility.JS_Executor.jsClick;
import static uiUtility.MouseActions.userMouseClicks;
import static uiUtility.SelectHandeler.selectByVisibleText;

public class DatePicker extends UI_Hooks {

    public static void setDateByWidget(String date)
    {
        String[] dateParts = date.split("/");

        String month = dateParts[0];
        String day = dateParts[1];
        String year = dateParts[2];

        String monthName = switch(month){
                case "01" -> "Jan";
                case "02" -> "Feb";
                case "03" -> "Mar";
                case "04" -> "Apr";
                case "05" -> "May";
                case "06" -> "Jun";
                case "07" -> "Jul";
                case "08" -> "Aug";
                case "09" -> "Sep";
                case "10" -> "Oct";
                case "11" -> "Nov";
                case "12" -> "Dec";
                default -> Assertions.fail("Invalid month: " + month);
        };

        System.out.println("Month: " + monthName);
        System.out.println("Day: " + day);
        System.out.println("Year: " + year);

      WebElement div=driver.findElement(By.xpath("//div[@class='uitk-c-date-picker__popup']"));

        WebElement monthSelDD= div.findElement(By.xpath("//label[normalize-space()='Year']/following-sibling::select"));
        selectByVisibleText(monthSelDD,year);

      WebElement yearSelDD= div.findElement(By.xpath("//label[normalize-space()='Month']/following-sibling::select"));
      selectByVisibleText(yearSelDD,monthName);

      List<WebElement> days= div.findElements(By.xpath("//td[@role='gridcell']//div"));
   // waitUntilVisibilityOfAllListElements(driver,days,10);
      for(WebElement d:days)
      {
          if(d.getText().trim().equals(day) || ("0"+d.getText().trim()).equals(day))
          {              //System.out.println(d.getText());
              userMouseClicks(d);
              break;
          }
      }
    }
}
