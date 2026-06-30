package UISteps;

import Pages.ReconPage;
import io.cucumber.java.en.Then;
import uiUtility.TakeUIScreenshot;

import static UISteps.UI_Hooks.*;

public class MDM_GenricUtilitySteps {

    @Then("^User waits until (.*) seconds$")
    public void waitUntilSecods(int sec) throws Exception {
          try{Thread.sleep(sec * 1000L);}catch(Exception ignored){}
    }

    @Then("^User Takes Screenshot$")
    public static void takeScreenshot() {
        TakeUIScreenshot.takeScreenshot();
    }
}
