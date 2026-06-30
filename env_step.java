package UISteps;

import com.uhg.pmdm.common.ProjectVariables;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static UISteps.UI_Hooks.*;

public class env_step {

    final static Logger logger = LogManager.getLogger(UISteps.GenericSteps.class.getName());

    @Given("^I can set up execution in (.*) environment$")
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
                setPivotIndex(0);
                setProd(false);
            }
            if (envName.toLowerCase().contains("test")) {
                inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "Testconfig.properties");
                setPivotIndex(0);
                setProd(false);
            }
            if (envName.toLowerCase().contains("prod")) {
                inputStreamConfig = new FileInputStream(ProjectVariables.filePath + "Prodconfig.properties");
                System.out.println("input stream value:" + inputStreamConfig);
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

}
