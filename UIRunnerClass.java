package Runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import com.uhg.pmdm.common.ProjectVariables;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import static UISteps.UI_Hooks.ScenarioName;
import static io.cucumber.junit.platform.engine.Constants.FILTER_TAGS_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.EXECUTION_DRY_RUN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("UI_Features/") //change feature directory name
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "UISteps")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@HcoSpAddRecordInAddressDetails") //change tag name
@ConfigurationParameter(key = EXECUTION_DRY_RUN_PROPERTY_NAME, value = "false")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber/cucumber.html, json:target/ResultJsonFile.json, com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:")


public class UIRunnerClass {
	public static Scenario customScenario=null;
	
	@Before
	public void setScenarioName(Scenario scenario){
		customScenario=scenario;
		ProjectVariables.setCurrentScenarioObject(scenario);
		ScenarioName=customScenario.getName();

	}

}
