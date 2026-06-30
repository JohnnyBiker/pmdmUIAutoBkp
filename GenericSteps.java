package UISteps;

import com.uhg.pmdm.common.ProjectVariables;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class GenericSteps {
	final static Logger logger = LogManager.getLogger(GenericSteps.class.getName());

	@Given("^I can set up execution environment \"([^\"]*)\"$")
	public void i_can_set_execution_environment(String envName) {

		ProjectVariables.setEnvironmentName(envName);

		if (System.getProperty("environment") == null) {
			System.setProperty("environment", envName);
			ProjectVariables.setEnvironmentName(envName);
		}
		try {
			InputStream inputStreamConfig = null;

			if (envName.toLowerCase().contains("stg")) {
				inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "Stgconfig.properties");
			}
			if (envName.toLowerCase().contains("test")) {
				inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "Testconfig.properties");
			}
			if (envName.toLowerCase().contains("uat")) {
				inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "UATconfig.properties");
			}
			if (envName.toLowerCase().contains("prod")) {
				inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "Prodconfig.properties");
			}
			ProjectVariables.setEnvironmentName(envName);

			ProjectVariables.properties = new Properties();
			ProjectVariables.properties.load(inputStreamConfig);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Given("^I can setup flag for test data creation$")
	public void I_can_setup_flag_for_test_data_creation() {

		ProjectVariables.testDataFlag = "true";

	}

}
