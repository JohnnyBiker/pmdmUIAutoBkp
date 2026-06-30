package uiUtility;


import UISteps.UI_Hooks;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;

public class TakeUIScreenshot extends UI_Hooks {
    public static void captureFullWindowScreenshot()
    {
        try {
            Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_WINDOWS);
        robot.keyPress(KeyEvent.VK_PRINTSCREEN);
        robot.keyRelease(KeyEvent.VK_PRINTSCREEN);
        robot.keyRelease(KeyEvent.VK_WINDOWS);
        }
        catch (Exception e) {
            e.printStackTrace();
            Assertions.fail("Failed to capture full window screenshot");
        }
    }

    public static void capture(WebDriver driver) {
        try {
            String fileName = SS_File_Name + "_" + (ssNumber++);
            File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(scrFile, new File("test-output/UI_ScreenShots/" + fileName + ".jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void takeScreenshot() {
        try {
            if(isFlagEnabled.test(fullWindowSS))
                TakeUIScreenshot.captureFullWindowScreenshot();
            else
                TakeUIScreenshot.capture(driver);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}