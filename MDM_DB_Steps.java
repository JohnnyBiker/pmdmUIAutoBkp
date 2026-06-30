package UISteps;

import Pages.PageRepository.MDM_DB_Handler;
import io.cucumber.java.en.Then;

import java.sql.ResultSet;

import static uiUtility.DB_Executor.getQueryResult;

public class MDM_DB_Steps {
    @Then("^User can fetch test data pair of (.*) for Uncollapsed (.*)$")
    public void userCanSeeUncollapsedHcoIds_in_DB(String  idtp,String provTp)
    {
        MDM_DB_Handler.getUncollapsedPair(idtp,provTp);
    }
    @Then("^User can see new hco org name (.*) active in Database for id type (.*)$")
    public void userCanSeeNewOrgNameActive_in_DB(String new_orgName,String  idtp)
    {
        MDM_DB_Handler.checkOrgNameActive(new_orgName,idtp);
    }
    @Then("^User can see existing hco org name voided in Database for id type (.*)$")
    public void userCanSeeExistingOrgNameVoided_in_DB(String  idtp)
    {
        MDM_DB_Handler.checkExistingOrgNameVoided(idtp);
    }
    @Then("^User can fetch test data Org Name for (.*)$")
    public static void fetchOrgName(String idtp)
    {
        MDM_DB_Handler.fetchOrgNameforIdentifierType(idtp);
    }
@Then("^User can fetch test data Active HCO Alternate Id of ID type (.*)$")
public static void fetchTestDataActiveHCOAltId(String idtp)
{
    MDM_DB_Handler.getActiveHCOAltId(idtp);
}

@Then("^User can fetch test data All Active HCO Alternate Identifier Values and Alternate Identifier Types for selected cont_id$")
public static void fetchTestDataListActiveHCOAltIds()
{
    MDM_DB_Handler.getAllActiveAlternatIds();
}
    @Then("^User can launch Query$")
    public void user_can_run_Query() throws Exception {
        //runQuery("select * from mdm.locationgroup where LOCATION_GROUP_ID=747052464979618842;","last_update_user");
        ResultSet res = getQueryResult("select * from mdm.locationgroup where LOCATION_GROUP_ID=747052464979618842;");
        while (res.next())
        {
            System.out.println(res.getString("cont_id"));
            System.out.println(res.getString("last_update_user"));
        }
    }

}
