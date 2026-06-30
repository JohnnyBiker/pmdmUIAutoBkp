package UISteps;

import Pages.hco_SP_page;
import Pages.hco_page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class hco_sp_steps {

    @Then("^User can switch to (.*) page$")
    public void check_user_can_switch_to_Target_Page(String targetPage) {
        hco_SP_page.validateAndSwitchToTargetPage(targetPage);
    }

    @When("^User expands HCO-SP Summary page (.*) section$")
    public void user_Expands_HCO_SP_Summary_Page_Sections(String section) {
        hco_SP_page.expandSPSummarySection(section);
    }

    @When("^User condenses HCO-SP Summary page (.*) section$")
    public void user_condenses_HCO_SP_Summary_Page_Sections(String section) {
        hco_SP_page.condenseSPSummarySection(section);
    }

    @And("^User highlights the HCO-SP Summary Page$")
    public void HighlightsTheHCOSummaryPage() {
        hco_SP_page.userHighlightsTheHcoSpSummaryPageHeader();
    }

//    @Then("^User highlights the (.*) section in HCO-SP Summary Page$")
//    public void user_highlight_HCO_SP_Summary_Page_Sections(String section) {
//        hco_SP_page.highlightHCO_SPSummarySection(section);
//    }

    @Then("^User highlights the (.*) section in HCO-SP Summary Page with (.*)$")
    public void user_highlight_HCO_Summary_Page_Sections_wColour(String section, String colour) {
        hco_SP_page.highlightHCOSPSummarySection(section, colour);
    }

    @And("^User highlights all the elements of HCO-HCP Affiliations Section in HCO-SP Summary Page$")
    public void user_highlight_all_elements_of_HCO_HCP_Affiliations_in_HcoSp_Summary_Page() {
        hco_SP_page.highlightsHCO_HCP_AffiliationsSectionElements();
    }

    @And("^User highlights all the elements of Address Details Section in HCO-SP Summary Page$")
    public void user_highlight_all_elements_of_Address_Details_in_HcoSp_Summary_Page() {
        hco_SP_page.highlightsAddress_DetailsSectionElements();
    }

    @And("^User highlights all the elements of Alternate Other Identifiers Section in HCO-SP Summary Page$")
    public void user_highlight_all_elements_of_AlternateOtherIdentifiers_in_HcoSp_Summary_Page() {
        hco_SP_page.highlightsAlternateOtherIdentifiersSectionElements();
    }

    @And("^User highlights all the elements of Contract Group Model Code Section in HCO-SP Summary Page$")
    public void user_highlight_all_elements_of_Contract_Group_Model_Code_in_HcoSp_Summary_Page() {
        hco_SP_page.highlightsContractGroupModelCodeSectionElements();
    }

    @And("^User highlights all the elements of Accreditation Section in HCO-SP Summary Page$")
    public void user_highlight_all_elements_of_Accreditation_in_HcoSp_Summary_Page() {
        hco_SP_page.highlightsAccreditationSectionElements();
    }

    @And("^User outlines the (.*) section in HCO-SP Summary Page with (.*),(.*),(.*)$")
    public void user_borders_HCO_Summary_Page_Sections(String section, String colour,String thickness,String type) {
        hco_SP_page.bordersHCOSPSummarySection(section, colour,thickness, type);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page HCO-HCP Affiliations section$")
    public void user_SetLimit_HCO_SP_Summary_Page_HCO_HCP_Affiliation_Sections(String size) {
        hco_SP_page.setSizeSPSummaryHCOHCPAffilSection(size);
    }


    @Then("^User collects expected results in HCO SP Summary Page HCO-HCP Affiliations section for (.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_HCOHCP_Affil_section(String hcpLtk,String hcpMpin,String hcpPulseCode,String hcpName,String cancReason,String lastUpdateUser)
    {
        hco_SP_page.setFilterDataHCOHCPAffilSection(hcpLtk, hcpMpin, hcpPulseCode, hcpName, cancReason, lastUpdateUser);
    }

    @Then("^User collects expected results in HCO SP Summary Page Alternate Other Identifiers section for (.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AltOthIdssection(String idTp,String idVal,String cancReason,String lastUpdateUser)
    {
        hco_SP_page.setFilterDataAltOthIds(idTp, idVal, cancReason, lastUpdateUser);
    }

    @Then("^User collects expected results in HCO SP Summary Page Address Details section HCP-Practice Relationships Level 2 for (.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddDetail_hcpPracRel(String ltk,String name,String cancReasonCd,String lastUpdateUser)
    {
        hco_SP_page.setFilterDataAddDetailsHcpPracRel(ltk, name, cancReasonCd, lastUpdateUser);
    }
    @Then("^User collects expected results in HCO SP Summary Page Address Details section NICE Identifiers Level 2 for (.*),(.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddDetails_section_L2_NiceId(String grpId,String facId,String grpTp,String grpName,String facName,String cancRes,String lastUpdateUser)
    {
        hco_SP_page.setFilterDataAddDetailsL2NiceId(grpId, facId, grpTp, grpName, facName, cancRes, lastUpdateUser);
    }

    @Then("^User collects expected results in HCO SP Summary Page HCP Prac Rel Alternate Ids section for (.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_hcppracRel_AltIdssection(String idVal,String idTp,String effDt,String canDt,String canRes)
    {
        hco_SP_page.setFilterDatahcpPracRel_AltIds(idVal,idTp,effDt,canDt,canRes);
    }

    @Then("^User collects expected results in HCO SP Summary Page Accreditation section for (.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_Accredition_section(String accTp,String accDesc,String accSubTp,String SrcSys ,String lastUpdateUser)
    {
        hco_SP_page.setFilterDataAccreditation(accTp, accDesc, accSubTp,SrcSys, lastUpdateUser);
    }
    @Then("^User collects expected results in HCO SP Summary Page Address Details section Level 1 for (.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddressDetails_section_L1(String addressUsageType,String primaryIndicator,String addressLineOne,String addressLineTwo,String city,String zipPostalCode,String provinceStateType,String countryName,String handicapAccessibleIndicator,String siteSurveyScore,String AddressStdStatus,String PMDMAID)
    {
        hco_SP_page.setFilterDataAddressDetailsL1( addressUsageType, primaryIndicator, addressLineOne, addressLineTwo, city, zipPostalCode, provinceStateType, countryName, handicapAccessibleIndicator, siteSurveyScore, AddressStdStatus, PMDMAID);
    }

    @Then("^User collects expected results in HCO SP Summary Page Address Details section Location Languages Level for (.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddressDetails_section_LocLangLevel(String locLang,String locLangSpokenVal,String locLangWrittenVal,String lastUpdUser)
    {
        hco_SP_page.setFilterDataAddressDetailsLocLang(locLang, locLangSpokenVal, locLangWrittenVal, lastUpdUser);
    }

    @Then("^User collects expected results in HCO SP Summary Page Address Details section Provider Limitations Level for (.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddressDetails_section_provLim(String begage,String endAge,String gen,String lastUpdUser)
    {
        hco_SP_page.setFilterDataAddressDetailsProvLim(begage, endAge, gen, lastUpdUser);
    }

    @Then("^User collects expected results in HCO SP Summary Page Address Details section CLIA Certification Details Level for (.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddressDetails_section_cliaCert
            (String cliaNum,String cliaLvlTpCd,String cliaLvlTpDesc,String cliaTermTp,String cliaTermTpDesc)
    {
        hco_SP_page.setFilterDataAddressDetailsCliaCerts(cliaNum, cliaLvlTpCd, cliaLvlTpDesc, cliaTermTp,cliaTermTpDesc);
    }

    @Then("^User collects expected results in HCO SP Summary Page Address Details section Billing Locations Contact Details Level for (.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddressDetails_section_bilLocContDet(String contMethUsgVal,String prefContMethInd,String srcSysTp,String cont,String contMethVal,String lastUpdUser)
    {
        hco_SP_page.setFilterDataAddressDetailsBilLocContDet(contMethUsgVal, prefContMethInd, srcSysTp, cont,contMethVal,lastUpdUser);
    }
    @Then("^User collects expected results in HCO SP Summary Page Address Details section Contact Details Level for (.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddressDetails_section_contDet
            (String contMethUsgVal,String primInd,String adSysTp,String cont,String contMethVal,String lastUpdUser)
    {
        hco_SP_page.setFilterDataAddressDetailsContDet(contMethUsgVal, primInd, adSysTp, cont,contMethVal,lastUpdUser);
    }

    @Then("^User collects expected results in HCO SP Summary Page Address Details section Billing Locations Level for (.*),(.*),(.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddressDetails_section_billingLoc(String addL1,String addL2,String city,String zip,String provStTp,String countryName,String pmdmaid,String lastUpdUser)
    {
        hco_SP_page.setFilterDataAddressDetails_billingLoc( addL1, addL2, city, zip, provStTp, countryName, pmdmaid, lastUpdUser);
    }

    @Then("^User collects expected results in HCO SP Summary Page Address Details section Provider Schedule Details Level for (.*),(.*) and (.*)$")
    public void user_collect_expected_results_HCO_SP_Summary_Page_AddressDetails_section_provSched(String dayOfWeek,String statusVal,String lastUpdUser)
    {
        hco_SP_page.setFilterDataAddressDetails_provSched(dayOfWeek, statusVal, lastUpdUser);
    }
    @Then("^User enters filter values in HCO SP Summary Page HCO-HCP Affiliations section for (.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_enter_filter_values_HCO_SP_Summary_Page_HCOHCP_Affil_section(String hcpLtk,String hcpMpin,String hcpPulseCode,String hcpName,String cancReason,String lastUpdateUser)
    {
        hco_SP_page.enterFilterDataHCOHCPAffilSection(hcpLtk, hcpMpin, hcpPulseCode, hcpName, cancReason, lastUpdateUser);
    }

    @Then("^User enters filter values in HCO SP Summary Page Address Details section Level 1 for (.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_enter_filter_values_HCO_SP_Summary_Page_AddressDetailsLevel1(String addressUsageType,String primaryIndicator,String addressLineOne,String addressLineTwo,String city,String zipPostalCode,String provinceStateType,String countryName,String handicapAccessibleIndicator,String siteSurveyScore,String AddressStdStatus,String PMDMAID)
    {
        hco_SP_page.enterFilterDataAddressDetailsL1( addressUsageType, primaryIndicator, addressLineOne, addressLineTwo, city, zipPostalCode, provinceStateType, countryName, handicapAccessibleIndicator, siteSurveyScore, AddressStdStatus, PMDMAID);
    }
    @Then("^User enters filter values in HCO SP Summary Page Alternate Other Identifiers section for (.*),(.*),(.*) and (.*)$")
    public void user_enter_filter_values_HCO_SP_Summary_Page_AlternateOtherIdentifiers(String idTp,String idVal,String cancReason,String lastUpdateUser)
    {
        hco_SP_page.enterFilterDataAltOthId(idTp, idVal, cancReason, lastUpdateUser) ;
    }

    @Then("^User enters filter values in HCO SP Summary Page HCP Prac Rel Alternate Ids section for (.*),(.*),(.*),(.*) and (.*)$")
    public void user_enter_filter_values_HCO_SP_Summary_Page_HcpPracRel_AlternateIds(String idTp,String idVal,String effDt,String canDt,String cancRes)
    {
        hco_SP_page.enterFilterDataHcpPracRelAltId(idVal,idTp,effDt,canDt,cancRes) ;
    }

@Then("^User enters filter values in HCO SP Summary Page Address Details section HCP-Practice Relationships Level 2 for (.*),(.*),(.*) and (.*)$")
public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetailsL2HcpPracRel(String ltk,String name,String cancReasonCd,String lastUpdateUser)
{
    hco_SP_page.enterFilterDataAddrDetailsL2_HcpPracRel(ltk, name, cancReasonCd, lastUpdateUser) ;
}

@Then("^User enters filter values in HCO SP Summary Page Address Details section Provider Schedule Details Level for (.*),(.*) and (.*)$")
public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetailsProvSched(String dayOfWeek,String statusVal,String lastUpdateUser)
{
    hco_SP_page.enterFilterDataAddrDetails_provSched(dayOfWeek, statusVal, lastUpdateUser) ;
}
@Then("^User enters filter values in HCO SP Summary Page Address Details section Location Languages Level for (.*),(.*),(.*) and (.*)$")
public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetailsLocLang(String locLang,String locLangSpokenVal,String locLangWrittenVal,String lastUpdateUser)
{
    hco_SP_page.enterFilterDataAddrDetails_LocLang(locLang, locLangSpokenVal, locLangWrittenVal, lastUpdateUser) ;
}

@Then("^User enters filter values in HCO SP Summary Page Address Details section Provider Limitations Level for (.*),(.*),(.*) and (.*)$")
public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetailsProvLim(String begAge,String endAge,String gen,String lastUpdateUser)
{
    hco_SP_page.enterFilterDataAddrDetails_provLim(begAge, endAge,gen, lastUpdateUser) ;
}

@Then("^User enters filter values in HCO SP Summary Page Address Details section Billing Locations Contact Details Level for (.*),(.*),(.*),(.*),(.*) and (.*)$")
public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetails_BillLocContdetails(String contMethUsgVal,String prefContMethInd,String srcSysTp,String cont,String contMethVal,String lastUpdUser)
{
    hco_SP_page.enterFilterDataAddrDetails_billingLocContDetails( contMethUsgVal, prefContMethInd, srcSysTp, cont, contMethVal, lastUpdUser) ;
}

@Then("^User enters filter values in HCO SP Summary Page Address Details section Billing Locations Level for (.*),(.*),(.*),(.*),(.*),(.*),(.*) and (.*)$")
public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetails_billIngLoc
        (String addL1,String addL2,String city,String zip,String provStTp,String countryName,String pmdmaid,String lastUpdUser)
{
    hco_SP_page.enterFilterDataAddrDetails_billingLoc
            ( addL1, addL2, city, zip, provStTp, countryName, pmdmaid, lastUpdUser) ;
}
@Then("^User enters filter values in HCO SP Summary Page Address Details section Contact Details Level for (.*),(.*),(.*),(.*),(.*) and (.*)$")
public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetailsContdetails
        (String contMethUsgVal,String primInd,String adSysTp,String cont,String contMethVal,String lastUpdUser)
{
    hco_SP_page.enterFilterDataAddrDetails_contDetails( contMethUsgVal, primInd, adSysTp, cont, contMethVal, lastUpdUser) ;
}
@Then("^User enters filter values in HCO SP Summary Page Address Details section CLIA Certification Details Level for (.*),(.*),(.*),(.*) and (.*)$")
public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetailsCliaCert
        (String cliaNum,String cliaLvlTpCd,String cliaLvlTpDesc,String cliaTermTp,String cliaTermTpDesc)
{
    hco_SP_page.enterFilterDataAddrDetails_cliaCerts(cliaNum, cliaLvlTpCd,cliaLvlTpDesc, cliaTermTp,cliaTermTpDesc) ;
}
    @Then("^User enters filter values in HCO SP Summary Page Address Details section NICE Identifiers Level 2 for (.*),(.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void user_enter_filter_values_HCO_SP_Summary_Page_AddDetailsL2_NiceIds(String grpId,String facId,String grpTp,String grpName,String facName,String cancReason,String lastUpdateUser)
    {
        hco_SP_page.enterFilterDataAddDetailsL2NiceIds(grpId, facId, grpTp, grpName, facName, cancReason, lastUpdateUser) ;
    }
    @Then("^User enters filter values in HCO SP Summary Page Accreditation section for (.*),(.*),(.*),(.*) and (.*)$")
    public void user_enter_filter_values_HCO_SP_Summary_Page_Acc(String accTp,String accDesc,String accSubTp,String srcSys,String lastUpdateUser)
    {
        hco_SP_page.enterFilterDataAcc(accTp, accDesc, accSubTp,srcSys, lastUpdateUser) ;
    }
    @Then("User can see expected filter results in HCO SP Summary Page HCO-HCP Affiliations section")
    public void user_verify_filter_values_HCO_SP_Summary_Page_HCOHCP_Affil_section()
    {
        hco_SP_page.verifyFilterDataHCOHCPAffilSection();
    }
    @Then("^User can see expected filter results in HCO SP Summary Page Alternate Other Identifiers section$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AlternateOtherIdentifiers_section()
    {
        hco_SP_page.verifyFilterAltOthIds();
    }

    @Then("^User can see expected filter results in HCO SP Summary Page Address Details section Location Languages Level$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetails_LocLang()
    {
        hco_SP_page.verifyFilterAddDetailsLocLang();
    }

    @Then("^User can see expected filter results in HCO SP Summary Page Address Details section Provider Schedule Details Level$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetails_provSched()
    {
        hco_SP_page.verifyFilterAddDetails_provSched();
    }

    @Then("User can see expected filter results in HCO SP Summary Page Address Details section CLIA Certification Details Level")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetails_cliaCerts()
    {
        hco_SP_page.verifyFilterAddDetails_cliaCerts();
    }
    @Then("^User can see expected filter results in HCO SP Summary Page Address Details section Contact Details Level$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetails_contDet()
    {
        hco_SP_page.verifyFilterAddDetails_contactDetails();
    }

    @Then("^User can see expected filter results in HCO SP Summary Page Address Details section Billing Locations Level$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetails_billingLoc()
    {
        hco_SP_page.verifyFilterAddDetails_billingLoc();
    }

    @Then("^User can see expected filter results in HCO SP Summary Page Address Details section Billing Locations Contact Details Level$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetails_billingDetContDet()
    {
        hco_SP_page.verifyFilterAddDetails_billingDetContactDetails();
    }

    @Then("^User can see expected filter results in HCO SP Summary Page Address Details section Provider Limitations Level$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetails_provLim()
    {
        hco_SP_page.verifyFilterAddDetails_provLim();
    }
    @Then("^User can see expected filter results in HCO SP Summary Page Address Details section HCP-Practice Relationships Level 2$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetailsL2_HcpPracRel_section()
    {
        hco_SP_page.verifyFilterAddDetailsL2HcpPracRel();
    }
    @Then("^User can see expected filter results in HCO SP Summary Page Address Details section NICE Identifiers Level 2$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetailsL2_NiceIds_section()
    {
        hco_SP_page.verifyFilterAddDetailsL2_Niceids();
    }

    @Then("^User can see expected filter results in HCO SP Summary Page HCP Prac Rel Alternate Ids section$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddDetailsL3_hcpPracRel_altIds_section()
    {
        hco_SP_page.verifyFilterAddDetailsL3_hcpPracRel_Altids();
    }
    @Then("^User can see expected filter results in HCO SP Summary Page Accreditation section$")
    public void user_verify_filter_values_HCO_SP_Summary_Page_Accreditation_section()
    {
        hco_SP_page.verifyFilterAccreditation();
    }

    @Then("User can see expected filter results in HCO SP Summary Page Address Details section Level 1")
    public void user_verify_filter_values_HCO_SP_Summary_Page_AddressDetailsL1()
    {
        hco_SP_page.verifyFilterDataAddressDetailsL1();
    }

    @Then("^User clicks on (.*) Button  in HCO SP Summary Page HCO-HCP Affiliations section$")
    public static void user_clicks_button_HCO_SP_Summary_Page_HCOHCP_Affil_section(String btnName)
    {
        hco_SP_page.clickBtnHCOHCPAffilSection(btnName);
    }

    @Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section Level 1$")
    public static void user_clicks_button_HCO_SP_Summary_Page_AddressDetailsLevel1(String btnName)
    {
        hco_SP_page.clickBtnAddressDetailsLevel1(btnName);
    }

    @Then("^User clicks on (.*) Button  in HCO SP Summary Page Alternate Other Identifiers section$")
    public static void user_clicks_button_HCO_SP_Summary_Page_AlternateOtherIdentifiers(String btnName)
    {
        hco_SP_page.clickBtnAltOthIds(btnName);
    }
@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section NICE Identifiers Level 2$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetailsNiceIds(String btnName)
{
    hco_SP_page.clickBtnAddDetailsNiceIds(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page HCP Prac Rel Alternate Ids section$")
public static void user_clicks_button_HCO_SP_Summary_Page_hcpPracRel_AltIds(String btnName)
{
    hco_SP_page.clickBtnHCPPracRelAltIds(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section HCP-Practice Relationships Level 2$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetailsHcpPracRel(String btnName)
{
    hco_SP_page.clickBtnAddDetailsHcpPracRel(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section Provider Schedule Details Level$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetails_provSched(String btnName)
{
    hco_SP_page.clickBtnAddDetailsProcSched(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section Provider Limitations Level$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetails_provLim(String btnName)
{
    hco_SP_page.clickBtnAddDetailsProcLim(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section CLIA Certification Details Level$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetails_cliaCert(String btnName)
{
    hco_SP_page.clickBtnAddDetailsCliaCerts(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section Billing Locations Level$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetails_billingLoc(String btnName)
{
    hco_SP_page.clickBtnAddDetailsBillLoc(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section Contact Details Level$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetails_contDetails(String btnName)
{
    hco_SP_page.clickBtnAddDetailsContDet(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section Billing Locations Contact Details Level$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetails_BillLoc_contDetails(String btnName)
{
    hco_SP_page.clickBtnAddDetailsBillLocContDet(btnName);
}

@Then("^User clicks on (.*) Button  in HCO SP Summary Page Address Details section Location Languages Level$")
public static void user_clicks_button_HCO_SP_Summary_Page_AddDetailsLocLang(String btnName)
{
    hco_SP_page.clickBtnAddDetailsLocLang(btnName);
}

    @Then("^User clicks on (.*) Button  in HCO SP Summary Page Accreditation section$")
    public static void user_clicks_button_HCO_SP_Summary_Page_Accreditation(String btnName)
    {
        hco_SP_page.clickBtnAccreditation(btnName);
    }
    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section Level 1$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel1_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL1(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section NICE Identifiers Level 2$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_NICE_ID_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_niceId(size);
    }
    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section HCP-Practice Relationships Level 2$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_hcpPracRel_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_hcpPracRel(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section Contact Details Level$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_ContactDetails_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_contactDetails(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section Location Languages Level$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_LocLang_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_locLang(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section Provider Schedule Details Level$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_provSched_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_provSched(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section Provider Limitations Level$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_provLim_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_provLim(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section CLIA Certification Details Level$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_CLIA_certDet_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_CLIA_certDet(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section Billing Locations Level$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_BillingLications_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_billingLocations(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Address Details section Billing Locations Contact Details Level$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel2_BillingLocations_contactDetails_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL2_billingLocations_contactDetails(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page Alternate Other Identifiers section$")
    public void user_SetLimit_HCO_SP_Summary_Page_AlternateOtherIdentifiers_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAltOthIds(size);
    }

    @Then("^User Set Record Limit (.*) HCO-SP Summary page HCP Prac Rel Alternate Ids section$")
    public void user_SetLimit_HCO_SP_Summary_Page_AddressDetailsLevel3_hcpPracRel_AltIds_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAddressDetailsL3_hcpPracRel_altIds(size);
    }
    @Then("^User Set Record Limit (.*) HCO-SP Summary page Accreditation section$")
    public void user_SetLimit_HCO_SP_Summary_Page_Accreditation_Sections(String size) {
        hco_SP_page.setSizeSPSummaryAccresditation(size);
    }
    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page HCO-HCP Affiliations section$")
    public void user_clicks_on_sortButton_in_Hco_SP_HCOHCP_Affil_section(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_HCO_HCP_Affiliation(clickType,sortColumn);
    }


    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section Level 1$")
    public void user_clicks_on_sortButton_in_Hco_SP_AddressDetailsL1(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddresDetailsL1(clickType,sortColumn);
    }
    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Alternate Other Identifiers section$")
    public void user_clicks_on_sortButton_in_AltOthId(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AltOthId(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page HCP Prac Rel Alternate Ids section$")
    public void user_clicks_on_sortButton_in_Hco_SP_AddressDetailsL3_AltId(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_HcpPracRel_AltId(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section HCP-Practice Relationships Level 2$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_HCP_Prac_Rel(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_HCP_Prac_Rel(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section Contact Details Level$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_contactDetails(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_contactDetails(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section Location Languages Level$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_locLang(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_locLangs(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section Provider Schedule Details Level$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_provSchedDet(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_provSchedDet(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section Provider Limitations Level$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_provLim(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_provLim(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section CLIA Certification Details Level$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_cliaCertDet(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_cliaCertDet(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section Billing Locations Level$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_billingLocations(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_billingLocations(clickType,sortColumn);
    }


    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section Billing Locations Contact Details Level$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_billingLocations_contactDetails(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_billingLocations_contactDetails(clickType,sortColumn);
    }

    @When("^User (.*) on (.*) sort button in HCO-SP Summary page Address Details section NICE Identifiers Level 2$")
    public void user_clicks_on_sortButton_in_AddrDetails_L2_NiceIds(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_AddrDetailsL2_NiceIds(clickType,sortColumn);
    }

    @Then("^User (.*) on (.*) sort button in HCO-SP Summary page Accreditation section$")
    public void user_clicks_on_sortButton_in_Accreditation(String clickType,String sortColumn) {
        hco_SP_page.sortColumn_HcoSpSummary_Accreditation(clickType,sortColumn);
    }

    @Then("^User can see (.*) is sorted in HCO-SP Summary page HCO-HCP Affiliations section (.*)$")
    public void user_checks_on_sorting_in_Hco_AltId_section(String sortColumn,String order) {
        hco_SP_page.sortColumn_Validate_HcoSpSummary_HCO_HCP_Affiliation(sortColumn,order);
    }

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section Level 1 (.*)$")
public void user_checks_on_sorting_in_Addressdetails_section_Level1(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddrssDetails_Section_Level1(sortColumn,order);
}
@Then("^User can see (.*) is sorted in HCO-SP Summary page Alternate Other Identifiers section (.*)$")
public void user_checks_on_sorting_in_AltOthId(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AltOthIds(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section HCP-Practice Relationships Level 2 (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_hcpPracRel(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_hcpPracRel(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section Contact Details Level (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_contactDetails(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_contactDetails(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section Location Languages Level (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_locLang(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_locLang(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section Provider Schedule Details Level (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_provSchedDet(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_provSchedDet(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section Provider Limitations Level (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_provLim(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_provLim(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section CLIA Certification Details Level (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_cliaCertDet(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_cliaCertDet(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section Billing Locations Level (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_billingLoc(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_billingLocs(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section Billing Locations Contact Details Level (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_billingLoc_contactMethod(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_billingLocs_contactMethod(sortColumn,order);
}
@Then("^User can see (.*) is sorted in HCO-SP Summary page HCP Prac Rel Alternate Ids section (.*)$")
public void user_checks_on_sorting_in_AddDetailsL3_hcpPracRel_altIds(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL3_hcpPracRel_altIds(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Address Details section NICE Identifiers Level 2 (.*)$")
public void user_checks_on_sorting_in_AddDetailsL2_NiceIds(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_AddDetailsL2_NiceIds(sortColumn,order);
}

@Then("^User can see (.*) is sorted in HCO-SP Summary page Accreditation section (.*)$")
public void user_checks_on_sorting_in_Accreditation(String sortColumn,String order) {
    hco_SP_page.sortColumn_Validate_HcoSpSummary_Accreditation(sortColumn,order);
}
    @Then("^User expands (.*) Level 2 Section HCO-SP Summary page Address Details section$")
    public void user_ExpandsL2_HCO_SP_Summary_Page_AddressDetails_Sections(String section) {
        hco_SP_page.expandL2SPSummaryAddressDetailsSection(section);
    }
    @Then("^User expands Billing Locations Contact Details Level Section HCO-SP Summary page for (.*) and (.*)$")
    public void user_ExpandsL3_HCO_SP_Summary_Page_AddressDetails_BillingLoc_ContDetails(String addL1,String zip) {
        hco_SP_page.expandL3SPSummaryAddressDetailsBillingLocContDetails(addL1,zip);
    }

    @Then("^User expands HCP-Practice Relationships Level 3 AltId Section HCO-SP Summary page for (.*) and (.*)$")
    public void user_ExpandsL3_HCO_SP_Summary_Page_AddressDetails_Sections(String ltk,String name) {
        hco_SP_page.expandL3SPSummaryAddressDetailsAltIdSection(ltk,name);
    }

    @Then("^User enter (.*) in HCO HCP Affiliation Edit Section$")
    public void user_enters_Cancel_Date_in_HCO_SP_Summary_Page_HCOHCPAffiliation_Sections(String cancelDt) {
    hco_SP_page.enterHCOHCPAffiliationCancelDate(cancelDt);
    }

    @Then("^User enter (.*) and (.*) in Alternate Other Identifiers Edit Section$")
    public void user_enters_StartDate_Cancel_Date_in_HCO_SP_Summary_Page_AlternateOtherId_Sections(String startDt,String cancelDt) {
        hco_SP_page.enterAltOtherIdStartDateCancelDate(startDt,cancelDt);
    }

    @Then("^User enter (.*) in Address Details Section L1 Edit Section$")
    public void user_enters_Cancel_Date_in_HCO_SP_Summary_Page_AddressDetailsL1_Section(String cancelDt) {
        hco_SP_page.enterAddressDetailsL1CancelDate(cancelDt);
    }

    @Then("^User enter (.*) in Address Details Section NICE Identifiers Level Edit Section$")
    public void user_enters_Cancel_Date_in_HCO_SP_Summary_Page_AddressDetails_NiceLevel_editSection(String cancelDt) {
        hco_SP_page.enterAddressDetailsNiceLevelCancelDate(cancelDt);
    }

    @Then("^User enter (.*) in Accreditation Section Edit Section$")
    public void user_enters_Cancel_Date_in_HCO_SP_Summary_Page_Accreditation_Section(String cancelDt) {
        hco_SP_page.enterAccreditationCancelDate(cancelDt);
    }

    @Then("^User clicks on save button in HCO_SP Page HCO HCP Affiliation Edit Section$")
    public void user_clicks_save_button_in_HCO_SP_Summary_Page_HCOHCPAffiliation_Sections() {
        hco_SP_page.saveHCOSP_Update_HCOHCPAffiliation();
    }

    @Then("^User clicks on save button in HCO_SP Page Alternate Other Identifier Edit Section$")
    public void user_clicks_save_button_in_HCO_SP_Summary_Page_AltOthId_Sections() {
        hco_SP_page.saveHCOSP_Update_AlternateOtherId();
    }

    @Then("^User clicks on save button in HCO_SP Page Address Details L1 Edit Section$")
    public void user_clicks_save_button_in_HCO_SP_Summary_Page_AddressDetailsL1_Section() {
        hco_SP_page.saveHCOSP_Update_AddressDetailsL1();
    }

    @Then("^User clicks on save button in HCO_SP Page Address Details NICE Identifiers Level Edit Section$")
    public void user_clicks_save_button_in_HCO_SP_Summary_Page_AddressDetails_NICE_Identifiers_Section() {
        hco_SP_page.saveHCOSP_Update_AddressDetails_NICE_IdentifiersLevel();
    }

    @Then("^User clicks on save button in HCO_SP Page Accreditation Edit Section$")
    public void user_clicks_save_button_in_HCO_SP_Summary_Page_Adccreditation_Section() {
        hco_SP_page.saveHCOSP_Update_Accreditation();
    }

    @Then("^User can see Warning Pop Up in HCO_SP Page with message (.*)$")
    public void user_verifies_Warning_popup_message_in_HCO_SP_Summary_Page(String msg) {
        hco_SP_page.warningPopUpTextValidation_HCO_Summary(msg);
    }

    @Then("^User clicks (.*) Button on Warning Pop Up in HCO_SP Page$")
    public void user_clicks_button_Warning_popup_in_HCO_SP_Summary_Page(String btn) {
        hco_SP_page.warningPopUpClickButton_HCO_Summary(btn);
    }

    @Then("^User should see pop-up with text (.*) in HCO SP Summary Page$")
    public void user_verifies_popup_message_in_HCO_SP_Summary_Page(String msg) {
        hco_SP_page.successPopUpTextValidation_HCO_SP_Summary(msg);
    }

    @Then("^User selects (.*) in HCO HCP Affiliation Edit Section$")
    public void user_enters_Cancel_Reason_in_HCO_SP_Summary_Page_HCOHCPAffiliation_Sections(String cancelRes) {
        hco_SP_page.enterHCOHCPAffiliationCancelReason(cancelRes);
    }

    @Then("^User selects (.*) in Alternate Other Identifiers Edit Section$")
    public void user_enters_Cancel_Reason_in_HCO_SP_Summary_Page_AltOthId_Sections(String cancelRes) {
        hco_SP_page.enterAlternateOtherIdCancelReason(cancelRes);
    }

    @Then("^User clicks on edit button in HCO HCP Affiliation Section for (.*) and (.*)$")
    public void user_clicks_edit_button_HCO_SP_Summary_Page_Sections(String hcpltk,String hcpMpin) {
        hco_SP_page.editButtonHCOHCPAffill(hcpltk,hcpMpin);
    }


    @Then("^User validates cancel date as (.*) on HCO-SP page HCO HCP Affiliation section for (.*) and (.*)$")
    public void user_clicks_verifies_Cancel_Date_HCO_SP_Summary_Page_HCOHCPAffil_Sections(String cancDt,String hcpltk,String hcpMpin) {
        hco_SP_page.verifyCancDtHCOHCPAffil(cancDt,hcpltk,hcpMpin);
    }

    @Then("^User validates effective start date as (.*) on HCO-SP page Alternate Other Identifiers section for (.*) and (.*)$")
    public void user_clicks_verifies_eff_Start_Date_HCO_SP_Summary_Page_altOtherId_Sections(String effDt,String hcpltk,String hcpMpin) {
        hco_SP_page.verifyStartDateAltOtherId(effDt,hcpltk,hcpMpin);
    }

    @Then("^User validates cancel date as (.*) on HCO-SP page Alternate Other Identifiers for (.*) and (.*)$")
    public void user_clicks_verifies_cancel_Date_HCO_SP_Summary_Page_altOtherId_Sections(String cancDt,String hcpltk,String hcpMpin) {
        hco_SP_page.verifyCancelDateAltOtherId(cancDt,hcpltk,hcpMpin);
    }

    @Then("^User validates cancel reason as (.*) on HCO-SP page Alternate Other Identifiers for (.*) and (.*)$")
    public void user_clicks_verifies_cancel_reason_HCO_SP_Summary_Page_altOtherId_Sections(String cancRes,String hcpltk,String hcpMpin) {
        hco_SP_page.verifyCancelReasonAltOtherId(cancRes,hcpltk,hcpMpin);
    }

    @Then("^User validates cancel Reason as (.*) on HCO-SP page HCO HCP Affiliation section for (.*) and (.*)$")
    public void user_clicks_verifies_Cancel_Reason_HCO_SP_Summary_Page_HCOHCPAffil_Sections(String cancRes,String hcpltk,String hcpMpin) {
    hco_SP_page.verifyCancReasonHCOHCPAffil(cancRes,hcpltk,hcpMpin);
}

    @Then("^User clicks on edit button in Alternate Other Identifiers Section for (.*) and (.*)$")
    public void user_clicks_edit_button_HCO_SP_Summary_Page_AlternateOtherId_Section(String idTp,String idVal) {
        hco_SP_page.editButtonAltOtherId(idTp,idVal);
    }

    @Then("^User clicks on edit button in Address Details Section L1 for (.*) and (.*) in HCO SP Summary Page$")
    public void user_clicks_edit_button_HCO_SP_Summary_Page_AddressDetailsSectionsL1(String addLineOne,String postalZip) {
        hco_SP_page.editButtonAddressDetailsL1(addLineOne,postalZip);
    }

    @Then("^User validates cancel date as (.*) on HCO-SP page Address Details L1 section for (.*) and (.*)$")
    public void user_validates_cancel_Date_HCO_SP_Summary_Page_AddressDetailsSectionsL1(String cancDt,String addLineOne,String postalZip) {
        hco_SP_page.validateCancelDateAddressDetailsL1(cancDt,addLineOne,postalZip);
    }

    @Then("^User clicks on edit button in Address Details Section NICE Identifiers Level for (.*) and (.*) in HCO SP Summary Page$")
    public void user_clicks_edit_button_HCO_SP_Summary_Page_AddressDetailsSectionsNiceIdLevel(String grpId,String facId) {
        hco_SP_page.editButtonAddressDetailsNiceIdLevel(grpId,facId);
    }

    @Then("^User clicks on edit button in Address Details Section HCP-Practice Relationships Level for (.*) and (.*) in HCO SP Summary Page$")
    public void user_clicks_edit_button_HCO_SP_Summary_Page_AddressDetailsSectionHCPPracRelLevel(String hcpLtk,String hcpName) {
        hco_SP_page.editButtonAddressDetailsHCPPracRelLevel(hcpLtk,hcpName);
    }

    @Then("^User should see Cancel Date as (.*) in Address Details Section NICE Identifiers Level for (.*) and (.*) in HCO SP Summary Page$")
    public void user_see_cancel_date_HCO_SP_Summary_Page_AddressDetailsSectionsNiceIdLevel(String canDt,String grpId,String facId) {
        hco_SP_page.validateCancelDateAddressDetailsNiceIdLevel(canDt,grpId,facId);
    }


    @Then("^User validates Accreditation Cancel Date as (.*) in Accreditation Section for (.*) and (.*) in HCO SP Summary Page$")
    public void user_see_cancel_date_HCO_SP_Summary_Page_AccreditationSection(String canDt,String accrType,String accrdesc) {
        hco_SP_page.validateCancelDateAccreditation(canDt,accrType,accrdesc);
    }
    @Then("^User clicks on Expand button in Address Details Section L1 for (.*) and (.*) in HCO SP Summary Page$")
    public void user_clicks_expand_button_HCO_SP_Summary_Page_AddressDetailsSectionsL1(String addLineOne,String postalZip) {
        hco_SP_page.expandButtonAddressDetailsL1(addLineOne,postalZip);
    }

    @Then("^User clicks on edit button in HCO SP Summary Page Accreditation Section for (.*) and (.*)$")
    public void user_clicks_edit_button_HCO_SP_Summary_Page_Accreditation(String accrType,String accrdesc) {
        hco_SP_page.editButtonAccreditation(accrType,accrdesc);
    }

    @Then("^User sees all the buttons and record in HCO-HCP Affiliations section$")
    public void userSeesAllTheButtonsAndRecordInHCO_HCP_AffiliationsSection() {
        hco_SP_page.HCO_HCP_Affiliations_Section();
    }

    @Then("^User sees all the buttons and record in Accreditation section$")
    public void userSeesAllTheButtonsAndRecordInAccreditationSection() {
        hco_SP_page.Accreditation_Section();
    }

    @Then("^User sees all the buttons and record in Alternate Other Identifiers section$")
    public void userSeesAllTheButtonsAndRecordInAlternateOtherIdentifiersSection() {
        hco_SP_page.Alternate_Other_Identifiers_Section();
    }

    @Then("^User sees all the buttons and record in Address Details section$")
    public void userSeesAllTheButtonsAndRecordInAddressDetailsSection() {
        hco_SP_page.Address_Details_Section();
    }

    @When("^User clicks on Add Row button in Accreditation section and add (.*) record with (.*) and (.*)$")
    public void userClicksOnAddRowButtonInAccreditationSectionAndAddIdentifierTypeRecordWithIdentifier_ValueAndEffectiveDate(String Accreditation_Type, String Accreditation_Sub_Type, String Accreditation_Effective_Date) {
        hco_SP_page.AddRecordInAccreditation(Accreditation_Type, Accreditation_Sub_Type, Accreditation_Effective_Date);
    }

    @When("^User clicks on Add Row button in Alternate Identifiers section in SP Page and add (.*) record with (.*) and (.*)$")
    public void userClicksOnAddRowButtonAlternateIdentifiersSectionAndAddRecordInSpPageWithValue(String Identifier_Type, String Identifier_Value, String Effective_Date) {
        hco_SP_page.AddRecordInAlternateIdentifierInHcoSpPage(Identifier_Type,Identifier_Value,Effective_Date);
    }

    @When("^User clicks on Add Row button in Address Details section in SP Page and add record with (.*),(.*),(.*),(.*),(.*),(.*),(.*) and (.*)$")
    public void userClicksOnAddressDetailsSectionAddRowButtonInSpPageWithValue(String Effective_Date, String PrimaryIndicator, String AddressLineOne,
                                                                               String AddressLineTwo, String City, String ZipPostalCode, String ProvinceStateType, String HandicapAccessibleIndicator) {
        hco_SP_page.AddRecordInAddressDetailsInHcoSpPage(Effective_Date,PrimaryIndicator,AddressLineOne,AddressLineTwo,City,ZipPostalCode,ProvinceStateType,HandicapAccessibleIndicator);
    }

    @And("^User clicks on submit button in SP Page$")
        public void userClicksOnSaveButtonInAddressDetailsSection(){
        hco_SP_page.clickOnSubmitButton();
    }


    @When("^User clicks on Delete button from the record in (.*) section$")
    public void userClicksOnDeleteButtonFromTheRecord(String section) {
        hco_SP_page.ClicksOnDeleteButtonFromRecord(section);
    }

    @Then("^User should see the pop up with header (.*) in HCO-SP Page$")
    public void userShouldSeeThePopUp(String header_text) {
        hco_SP_page.BeforeDeletePopUp(header_text);
    }

    @And("^User clicks on Delete button in the pop up$")
    public void userClicksOnDeleteButton() {
        hco_SP_page.clicksOnDeleteButtonFromPopUp();
    }

    @Then("^User should see the pop up after clicked delete with header (.*) in HCO-SP Page$")
    public void userShouldSeeThePopUpAfterClickedDelete(String header_text) {
        hco_SP_page.AfterDeletePopUp(header_text);
    }

    @Then("^User should see pop-up with text (.*) in HCO-SP Summary Page$")//for toast messages
    public void userShouldSeePopUpWithSuccessMessageInHCOSummaryPage(String popUpText) {
        hco_SP_page.successPopUpTextValidation_HCO_SP_Summary_After_Add(popUpText);
    }

    @Then("^User (should|shouldn't) see (.*),(.*),(.*) in HCO-SP Page Accreditation Section$")
    public void AddAndDeleteRecordInHcoSpPageAccreditationSection(String should, String Accreditation_Type, String Accreditation_Sub_Type, String Accreditation_Effective_Date) {
        boolean isRecordPresent = hco_SP_page.isRecordPresentInAccreditationSection(Accreditation_Type, Accreditation_Sub_Type, Accreditation_Effective_Date);

        if ("should".equals(should)) {
            Assert.assertTrue("Record is not present in Accreditation Section", isRecordPresent);
        } else {
            Assert.assertFalse("Record is present in Accreditation Section", isRecordPresent);
        }
    }

    @Then("^User (should|shouldn't) see (.*),(.*),(.*) in HCO-SP Page Alternate Other Identifiers Section$")
    public void AddAndDeleteRecordInHcoSpPageAlternateOtherIdentifiersSection(String should, String Identifier_Type, String Identifier_Value, String Effective_Date) {
        boolean isRecordPresent = hco_SP_page.isRecordPresentInAlternateOtherIdentifiersSection(Identifier_Type, Identifier_Value, Effective_Date);

        if ("should".equals(should)) {
            Assert.assertTrue("Record is not present in Alternate Other Identifiers Section", isRecordPresent);
        } else {
            Assert.assertFalse("Record is present in Alternate Other Identifiers Section", isRecordPresent);
        }
    }

    @Then("^User (should|shouldn't) see (.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*) in HCO-SP Page Address Details Section$")
    public void AddAndDeleteRecordInHcoSpPageAddressDetailsSection(String should, String Effective_Date, String Primary_Indicator, String Address_Line_One, String Address_Line_Two,String City,String Zip_Postal_Code,String Province_State_Type,String Handicap_Accessible_Indicator) {
        boolean isRecordPresent = hco_SP_page.isRecordPresentInAddressDetailsSection(Effective_Date, Primary_Indicator, Address_Line_One, Address_Line_Two, City, Zip_Postal_Code, Province_State_Type, Handicap_Accessible_Indicator);

        if ("should".equals(should)) {
            Assert.assertTrue("Record is not present in Address Details Section", isRecordPresent);
        } else {
            Assert.assertFalse("Record is present in Address Details Section", isRecordPresent);
        }
    }

}
