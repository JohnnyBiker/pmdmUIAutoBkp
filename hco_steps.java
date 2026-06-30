package UISteps;

import Pages.hco_page;
import com.uhg.pmdm.common.ProjectVariables;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;

public class hco_steps {

    final static Logger logger = LogManager.getLogger(hco_steps.class.getName());
    public static Scenario customScenario=null;


    @Before
    public void setScenarioName(Scenario scenario){
        customScenario=scenario;
        ProjectVariables.setCurrentScenarioObject(scenario);
        System.out.println(customScenario.getName());
    }

    @And("^User clicks on submit button in HCO Page$")
    public void userClicksOnSubmitButtonInAddressDetailsSection(){
        hco_page.clickOnSubmitButton();
    }

    @Then("^User Scrolls to (.*) section in HCP Page$")
    public void user_scrollTo_HCO_Summary_Page_Sections(String section) {
        hco_page.scrollToHCOSummarySection(section);
    }

    @Then("^User expands HCO Summary page (.*) section$")
    public void user_Expands_HCO_Summary_Page_Sections(String section) {
        hco_page.expandHCOSummarySection(section);
    }

    @And("^User condenses HCO Summary page (.*) section$")
    public void user_Condenses_HCO_Summary_Page_Sections(String section) {
        hco_page.condenseHCOSummarySection(section);
    }

    @And("^User highlights the HCO Summary Page$")
    public void HighlightsTheHCOSummaryPage() {
        hco_page.userHighlightsTheHCOSummaryPageHeader();
    }

    @Then("^User highlights the (.*) section in HCO Summary Page$")
    public void user_highlight_HCO_Summary_Page_Sections(String section) {
        hco_page.highlightHCOSummarySection(section);
    }

    @And("^User outlines the (.*) section in HCO Summary Page with (.*),(.*),(.*)$")
    public void user_borders_HCO_Summary_Page_Sections(String section, String colour,String thickness,String type) {
        hco_page.bordersHCOSummarySection(section, colour,thickness, type);
    }

    @Then("^User highlights the (.*) section in HCO Summary Page with (.*)$")
    public void user_highlight_HCO_Summary_Page_Sections_wColour(String section, String colour) {
        hco_page.highlightHCOSummarySection(section, colour);
    }

    @And("^User highlights all the elements of Name Details Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Name_Details_in_HCO_Summary_Page() {
        hco_page.highlightsNameDetailsSectionElements();
    }

    @And("^User highlights all the elements of Alternate Name Details Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Alternate_Name_Details_in_HCO_Summary_Page() {
        hco_page.highlightsAlternateNameDetailsSectionElements();
    }

    @And("^User highlights all the elements of Taxonomy Details Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Taxonomy_Details_in_HCO_Summary_Page() {
        hco_page.highlightsTaxonomyDetailsSectionElements();
    }

    @And("^User highlights all the elements of Taxonomy by Business Segment Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Taxonomy_by_Business_Segment_in_HCO_Summary_Page() {
        hco_page.highlightsTaxonomyByBusinessSegmentSectionElements();
    }

    @And("^User highlights all the elements of Credential Details Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Credential_Details_in_HCO_Summary_Page() {
        hco_page.highlightsCredentialDetailsSectionElements();
    }

    @And("^User highlights all the elements of NPI Details Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_NPI_Details_in_HCO_Summary_Page() {
        hco_page.highlightsNPIDetailsSectionElements();
    }

    @And("^User highlights all the elements of Identification Details Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Identification_Details_in_HCO_Summary_Page() {
        hco_page.highlightsIdentificationDetailsSectionElements();
    }

    @And("^User highlights all the elements of Electronic Communications Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Electronic_Communications_in_HCO_Summary_Page() {
        hco_page.highlightsElectronicCommunicationsSectionElements();
    }

    @And("^User highlights all the elements of Alternate Identifiers Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Alternate_Identifiers_in_HCO_Summary_Page() {
        hco_page.highlightsAlternateIdentifiersSectionElements();
    }

    @And("^User highlights all the elements of NICE Alternate Identifiers Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Nice_Alternate_Identifiers_in_HCO_Summary_Page() {
        hco_page.highlightsNiceAlternateIdentifiersSectionElements();
    }

    @And("^User highlights all the elements of TINs Used Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_TINs_Used_in_HCO_Summary_Page() {
        hco_page.highlightsTinsUsedSectionElements();
    }

    @And("^User highlights all the elements of TINs Owned Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_TINs_Owned_in_HCO_Summary_Page() {
        hco_page.highlightsTinsOwnedSectionElements();
    }

    @And("^User highlights all the elements of Process Exception Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Process_Exception_in_HCO_Summary_Page() {
        hco_page.highlightsProcessExceptionSectionElements();
    }

    @And("^User highlights all the elements of Sanction Data Section in HCO Summary Page$")
    public void user_highlight_all_elements_of_Sanction_Data_in_HCO_Summary_Page() {
        hco_page.highlightsSanctionDataSectionElements();
    }

    @Then("^User clicks on HCO-SP page link for TIN (.*) and (.*)$")
    public void user_clicks_HCOSP_Url_for_TinUsed(String tin,String tinTp) {
        hco_page.userClicksHCOSP_Url_forTinUsed(tin,tinTp);
    }

    @Then("^User clicks on HCO-TE page link for TIN (.*) and (.*)$")
    public void user_clicks_HCOSP_Url_for_TinOwned(String tin,String tinTp) {
        hco_page.userClicksHCOSP_Url_forTinOwned(tin,tinTp);
    }
//Sorting

    // Name Details Section
    @Then("^User Set Record Limit (.*) HCO Summary page Name Details section$")
    public void user_setRecordLimit_HCO_Summary_Page_nameDetails_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryNameDetailsSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Name Details section$")
    public void user_clicks_on_sortButton_in_Hco_nameDetails_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_nameDetails(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Name Details section (.*)$")
    public void user_checks_on_sorting_in_Hco_nameDetails_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_nameDetails(sortColumn, order);
    }

    // Alternate Name Details Section
    @Then("^User Set Record Limit (.*) HCO Summary page Alternate Name Details section$")
    public void user_setRecordLimit_HCO_Summary_Page_altNameDetails_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryAltNameDetailsSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Alternate Name Details section$")
    public void user_clicks_on_sortButton_in_Hco_altNameDetails_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_altNameDetails(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Alternate Name Details section (.*)$")
    public void user_checks_on_sorting_in_Hco_altNameDetails_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_altNameDetails(sortColumn, order);
    }

    // Taxonomy Details Section
    @Then("^User Set Record Limit (.*) HCO Summary page Taxonomy Details section$")
    public void user_setRecordLimit_HCO_Summary_Page_taxonomyDetails_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryTaxonomyDetailsSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Taxonomy Details section$")
    public void user_clicks_on_sortButton_in_Hco_taxonomyDetails_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_taxonomyDetails(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Taxonomy Details section (.*)$")
    public void user_checks_on_sorting_in_Hco_taxonomyDetails_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_taxonomyDetails(sortColumn, order);
    }

    // Taxonomy by Business Segment Section
    @Then("^User Set Record Limit (.*) HCO Summary page Taxonomy by Business Segment section$")
    public void user_setRecordLimit_HCO_Summary_Page_taxonomyByBusinessSegment_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryTaxonomyByBusinessSegmentSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Taxonomy by Business Segment section$")
    public void user_clicks_on_sortButton_in_Hco_taxonomyByBusinessSegment_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_taxonomyByBusinessSegment(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Taxonomy by Business Segment section (.*)$")
    public void user_checks_on_sorting_in_Hco_taxonomyByBusinessSegment_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_taxonomyByBusinessSegment(sortColumn, order);
    }

    // Credential Details Section
    @Then("^User Set Record Limit (.*) HCO Summary page Credential Details section$")
    public void user_setRecordLimit_HCO_Summary_Page_credentialDetails_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryCredentialDetailsSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Credential Details section$")
    public void user_clicks_on_sortButton_in_Hco_credentialDetails_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_credentialDetails(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Credential Details section (.*)$")
    public void user_checks_on_sorting_in_Hco_credentialDetails_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_credentialDetails(sortColumn, order);
    }

    // NPI Details Section
    @Then("^User Set Record Limit (.*) HCO Summary page NPI Details section$")
    public void user_setRecordLimit_HCO_Summary_Page_npiDetails_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryNpiDetailsSection(size);
    }

    @Then("^User (.*) on (.*) sort button in NPI Details section$")
    public void user_clicks_on_sortButton_in_Hco_npiDetails_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_npiDetails(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in NPI Details section (.*)$")
    public void user_checks_on_sorting_in_Hco_npiDetails_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_npiDetails(sortColumn, order);
    }

    // Identification Details Section
    @Then("^User Set Record Limit (.*) HCO Summary page Identification Details section$")
    public void user_setRecordLimit_HCO_Summary_Page_identificationDetails_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryIdentificationDetailsSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Identification Details section$")
    public void user_clicks_on_sortButton_in_Hco_identificationDetails_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_identificationDetails(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Identification Details section (.*)$")
    public void user_checks_on_sorting_in_Hco_identificationDetails_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_identificationDetails(sortColumn, order);
    }

    // Electronic Communications Section
    @Then("^User Set Record Limit (.*) HCO Summary page Electronic Communications section$")
    public void user_setRecordLimit_HCO_Summary_Page_electronicCommunications_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryElectronicCommunicationsSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Electronic Communications section$")
    public void user_clicks_on_sortButton_in_Hco_electronicCommunications_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_electronicCommunications(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Electronic Communications section (.*)$")
    public void user_checks_on_sorting_in_Hco_electronicCommunications_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_electronicCommunications(sortColumn, order);
    }

    // NICE Alternate Identifiers Section
    @Then("^User Set Record Limit (.*) HCO Summary page NICE Alternate Identifiers section$")
    public void user_setRecordLimit_HCO_Summary_Page_niceAlternateIdentifiers_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryNiceAlternateIdentifiersSection(size);
    }

    @Then("^User (.*) on (.*) sort button in NICE Alternate Identifiers section$")
    public void user_clicks_on_sortButton_in_Hco_niceAlternateIdentifiers_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_niceAlternateIdentifiers(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in NICE Alternate Identifiers section (.*)$")
    public void user_checks_on_sorting_in_Hco_niceAlternateIdentifiers_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_niceAlternateIdentifiers(sortColumn, order);
    }

    // TINs Used Section
    @Then("^User Set Record Limit (.*) HCO Summary page TINs Used section$")
    public void user_setRecordLimit_HCO_Summary_Page_tinsUsed_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryTinsUsedSection(size);
    }

    @Then("^User (.*) on (.*) sort button in TINs Used section$")
    public void user_clicks_on_sortButton_in_Hco_tinsUsed_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_tinsUsed(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in TINs Used section (.*)$")
    public void user_checks_on_sorting_in_Hco_tinsUsed_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_tinsUsed(sortColumn, order);
    }

    // TINs Owned Section
    @Then("^User Set Record Limit (.*) HCO Summary page TINs Owned section$")
    public void user_setRecordLimit_HCO_Summary_Page_tinsOwned_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryTinsOwnedSection(size);
    }

    @Then("^User (.*) on (.*) sort button in TINs Owned section$")
    public void user_clicks_on_sortButton_in_Hco_tinsOwned_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_tinsOwned(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in TINs Owned section (.*)$")
    public void user_checks_on_sorting_in_Hco_tinsOwned_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_tinsOwned(sortColumn, order);
    }

    // Process Exception Section
    @Then("^User Set Record Limit (.*) HCO Summary page Process Exception section$")
    public void user_setRecordLimit_HCO_Summary_Page_processException_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryProcessExceptionSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Process Exception section$")
    public void user_clicks_on_sortButton_in_Hco_processException_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_processException(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Process Exception section (.*)$")
    public void user_checks_on_sorting_in_Hco_processException_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_processException(sortColumn, order);
    }

    // Sanction Data Section
    @Then("^User Set Record Limit (.*) HCO Summary page Sanction Data section$")
    public void user_setRecordLimit_HCO_Summary_Page_sanctionData_Sections(String size) {
        hco_page.setRecordLimitHCOSummarySanctionDataSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Sanction Data section$")
    public void user_clicks_on_sortButton_in_Hco_sanctionData_section(String clickType, String sortColumn) {
        hco_page.sortColumn_HcoSummary_sanctionData(clickType, sortColumn);
    }

    @Then("^User can see (.*) is sorted in Sanction Data section (.*)$")
    public void user_checks_on_sorting_in_Hco_sanctionData_section(String sortColumn, String order) {
        hco_page.sortColumn_Validate_HcoSummary_sanctionData(sortColumn, order);
    }

    @Then("^User Set Record Limit (.*) HCO Summary page Alternate Identifiers section$")
    public void user_setRecordLimit_HCO_Summary_Page_altId_Sections(String size) {
        hco_page.setRecordLimitHCOSummaryAltIdSection(size);
    }

    @Then("^User (.*) on (.*) sort button in Alternate Identifiers section$")
    public void user_clicks_on_sortButton_in_Hco_AltId_section(String clickType,String sortColumn) {
        hco_page.sortColumn_HcoSummary_altId(clickType,sortColumn);
    }
    @Then("^User can see (.*) is sorted in Alternate Identifier section (.*)$")
    public void user_checks_on_sorting_in_Hco_AltId_section(String sortColumn,String order) {
        hco_page.sortColumn_Validate_HcoSummary_altId(sortColumn,order);
    }

    @And("^User navigate to HCO Summary Page$")
    public void userNavigateToHCOSummaryPage() throws InterruptedException {
        hco_page.SummaryPage();
    }

    @Then("^User sees all the buttons and record in Alternate Identifiers section$")
    public void userSeesAllTheButtonsAndRecordInAlternateIdentifiersSection() {
        hco_page.Alternate_Identifier_Section();
    }

    @Then("^User clicks on save buttons in Alternate Identifiers edit section$")
    public void userClicksOnSaveButtonInAltIdEditSection() {
        hco_page.click_Save_in_Alternate_Identifier_Edit_Section();
    }

    @Then("^User clicks on (.*) buttons in Uncollapse-Y pop-up in HCO Summary Page$")
    public void userClicksOnSaveButtonInUnCollapseY_popUp(String button) {
        hco_page.click_button_in_HCO_Summary_UnCollapseY_popUp(button);
    }
    @Then("^User clicks on save buttons in Nice Alternate Identifiers edit section$")
    public void userClicksOnSaveButtonInNiceAltIdEditSection() {
        hco_page.click_Save_in_Nice_Alternate_Identifier_Edit_Section();
    }


    @Then("^User clicks on save button in Taxonomy Details Level (.*) edit section$")
    public void userClicksOnSaveButtonInTaxonomyDetailsEditSectionLevelN(int level) {
        hco_page.click_Save_in_TaxonomyDetails_Edit_Section_LevelN( level);
    }


    @Then("^User clicks on save buttons in Name Details edit section$")
    public void userClicksOnSaveButtonInNameDetailsEditSection() {
        hco_page.click_Save_in_NameDetails_Edit_Section();
    }

    @Then("^User clicks on save buttons in Alternate Name Details edit section$")
    public void userClicksOnSaveButtonInAlternateNameDetailsEditSection() {
        hco_page.click_Save_in_altNameDetails_Edit_Section();
    }

    @Then("^User clicks on Submit buttons in HCO Summary Page$")
    public void userClicksOnSubmitButtonInHCOSummaryPage() {
        hco_page.click_Submit_in_HCO_Summary();
    }

    @Then("^User can see (.*),(.*),(.*) for selected Alternate Id in UI$")
    public void userValidateAltIdUIWithValue( String effDt,String CancDt, String canRes) {
        hco_page.ValidateRecordInAlternateIdentifier(effDt, CancDt, canRes);
    }

    @When("^User clicks on Add Row button in Alternate Identifiers section and add (.*) record with (.*) and (.*)$")
    public void userClicksOnAddRowButtonAndAddIdentifierTypeRecordWithValue(String Identifier_Type, String Identifier_Value, String Effective_Date) {
        hco_page.AddRecordInAlternateIdentifier(Identifier_Type,Identifier_Value,Effective_Date);
    }

    @When("^User clicks on Edit button in Alternate Identifiers section for Identifier Type (.*) and Identifier Value (.*)$")
    public void userClicksOnEditButton_In_HCO_AlternateIdentifierSection(String Identifier_Type, String Identifier_Value) {
        hco_page.editRecordInAlternateIdentifier(Identifier_Type,Identifier_Value);
    }

    @When("^User clicks on Edit button in Nice Alternate Identifiers section for (.*) and (.*)$")
    public void userClicksOnEditButton_In_HCO_NiceAlternateIdentifierSection_WithValue(String grpId, String facId) {
        hco_page.editRecordInNiceAlternateIdentifier(grpId,facId);
    }

    @When("^User clicks on Edit button in Taxonomy Details Level 1 for provType (.*) and provDesc (.*)$")
    public void userClicksOnEditButton_In_HCO_TaxonomyDetailsSection_Level1_WithValue(String provTpCd, String provTpDesc) {
        hco_page.editRecordInTaxonomyDetailsLevel1(provTpCd,provTpDesc);
    }

    @When("^User clicks on Edit button in Taxonomy Details Level 2 for Classification Type Code (.*), Classification Description (.*) and Source Code (.*)$")
    public void userClicksOnEditButton_In_HCO_TaxonomyDetailsSection_Level2_WithValue(String classificationTpCd, String classificationDesc,String sourceCd) {
        hco_page.editRecordInTaxonomyDetailsLevel2(classificationTpCd,classificationDesc,sourceCd);
    }

    @When("^User clicks on Edit button in Taxonomy Details Level 3 for Classification Type Code (.*), Classification Description (.*) and Source Code (.*)$")
    public void userClicksOnEditButton_In_HCO_TaxonomyDetailsSection_Level3_WithValue(String specialityTpCd, String specialityDesc,String sourceCd) {
        hco_page.editRecordInTaxonomyDetailsLevel3(specialityTpCd,specialityDesc,sourceCd);
    }


    @When("^User clicks on Expand button in Taxonomy Details Level 2 for Classification Type Code (.*), Classification Description (.*) and Source Code (.*)$")
    public void userClicksOnExpandButton_In_HCO_TaxonomyDetailsSection_Level2_WithValue(String classificationTpCd, String classificationDesc,String sourceCd) {
        hco_page.expandRecordInTaxonomyDetailsLevel2(classificationTpCd,classificationDesc,sourceCd);
    }
    @When("^User clicks on Expand button in Taxonomy Details Level 1 for provType (.*) and provDesc (.*)$")
    public void userClicksOnExpandButton_In_HCO_TaxonomyDetailsSection_Level1_WithValue(String provTpCd, String provTpDesc) {
        hco_page.expandRecordInTaxonomyDetailsLevel1(provTpCd,provTpDesc);
    }

    @When("^User clicks on Edit button in Name Detail section for Name Usage Type (.*) and Organization Name (.*)$")
    public void userClicksOnEditButton_in_HCO_Summary_nameDetailSection_WithValue(String nameUsageType, String orgName) {
        hco_page.editRecordInNameDetailsforValue(nameUsageType,orgName);
    }
    @When("User clicks on Edit button in Name Detail section for Matching Org Name")
    public void userClicksOnEditButton_in_HCO_Summary_nameDetailSection_WithOrg_Name() {
        hco_page.editRecordInNameDetailsfor_OrgName_Value();
    }

    @When("^User clicks on Edit button in Alternate Identifiers section for any active Alternate Id$")
    public void userClicksOnEditButton_in_HCO_Summary_altIds() {
        hco_page.editRecordInAlternateIdentifier_for_any_active_Value();
    }

    @When("^User clicks on Edit button in Alternate Name Detail section for Name Usage Type (.*) and Organization Name (.*)$")
    public void userClicksOnEditButton_in_HCO_Summary_altNameDetailSection_WithValue(String nameUsageType, String orgName){
        hco_page.editRecordInAltNameDetailsforValue(nameUsageType,orgName);
    }
    @Then("^User enters (.*) in HCO Name Details Organization Name Edit section$")
    public void  userEditsHCO_NameDetailsSection_enters_orgName(String orgName)
    {
        hco_page.enterOrgName_HCO_nameDetails_editSection(orgName);}

    @Then("^User enters (.*) in HCO Alternate Name Details Organization Name Edit section$")
    public void  userEditsHCO_altNameDetailsSection_enters_orgName(String orgName)
    {
        hco_page.enterOrgName_HCO_altnameDetails_editSection(orgName);}

    @Then("^User enters (.*) in HCO Alternate Name Details Effective Date Edit section$")
    public void  userEditsHCO_altNameDetailsSection_enters_effDate(String effDate)
    {
        hco_page.enterEffDate_HCO_altnameDetails_editSection(effDate);}

    @Then("^User selects (.*) in HCO Alternate Name Details Effective Date Edit section$")
    public void  userEditsHCO_altNameDetailsSection_enters_effDate_byDtPkr(String effDate)
    {
        hco_page.selectsEffDate_HCO_altnameDetails_editSection(effDate);}

    @Then("^User enters (.*) in HCO Alternate Name Details Cancel Date Edit section$")
    public void  userEditsHCO_altNameDetailsSection_enters_canDate(String canDate)
    {
        hco_page.enterCancelDate_HCO_altnameDetails_editSection(canDate);}

    @Then("^User selects (.*) in HCO Alternate Name Details Cancel Date Edit section$")
    public void  userEditsHCO_altNameDetailsSection_selects_canDate(String canDate)
    {
        hco_page.selectCancelDate_HCO_altnameDetails_editSection(canDate);}

    @Then("^User enters (.*) in Alternate Identifiers edit effective date section$")
    public void  userEntersEffectiveDateinAlternateId_edit_effDateSection(String effDate)
    {
        hco_page.enterEffDate_altId_editSection(effDate);}

    @Then("^User enters (.*) in Alternate Identifiers edit cancel date section$")
    public void  userEntersEffectiveDateinAlternateId_edit_cancelDateSection(String cancelDate)
    { hco_page.enterCancelDate_altId_editSection(cancelDate);}

    @Then("^User enters (.*) in Nice Alternate Identifiers edit cancel date section$")
    public void  userEntersCancelDateinNiceAlternateId_edit_cancelDateSection(String cancelDate)
    { hco_page.enterCancelDate_niceAltId_editSection(cancelDate);}

    @Then("^User enters (.*) in edit effective date section Taxonomy Details Level (.*)$")
    public void  userEntersEffDateinTaxonomyDetailsLevelN_edit_effectiveDateSection(String effDate,int level)
    { hco_page.enterEffDate_TaxonomyDetails_editSectionLevelN(effDate,level);}

    @Then("^User enters (.*) in edit cancel date section Taxonomy Details Level (.*)$")
    public void  userEntersCancelDateinTaxonomyDetailsLN_edit_cancelDateSection(String cancelDate,int level)
    { hco_page.enterCancelDate_TaxonomyDetails_editSectionLevelN(cancelDate,level);}

    @Then("^User selects (.*) from Alternate Identifiers edit UnCollapse drop-down$")
    public void  userSelectsUncollapsefromAlternateIdentifierEdit_unCollapseSection(String unCollapse)
    { hco_page.selectUnCollapse_altId_unCollapseSection(unCollapse);}

    @Then("^User selects (.*) from Alternate Identifiers edit Cancel Reason drop-down$")
    public void  userSelectsCancelReasonFromAlternateIdentifierEdit_cancelReasonSection(String cancelReason)
    { hco_page.selectCancReason_altId_cancelReasonSection(cancelReason);}

    @Then("^User sees all the buttons and record in Name Details section$")
    public void userSeesAllTheButtonsAndRecordInNameDetailsSection() {
        hco_page.Name_Details_Section();
    }

    @When("^User clicks on Add Row button in Name Details section and add (.*) record with (.*) and (.*)$")
    public void userClicksOnAddRowButtonInNameDetailsSectionAndAddName_Usage_TypeRecordWithOrganization_NameAndEffective_Date(String Name_Usage_Type, String Organization_Name, String Effective_Date) {
        hco_page.AddRecordInNameDetails(Name_Usage_Type,Organization_Name,Effective_Date);
    }

    @Then("^User should see pop-up with text (.*) in HCO Summary Page$")//for toast messages
    public void userShouldSeePopUpWithSuccessMessageInHCOSummaryPage(String popUpText) {
        hco_page.successPopUpTextValidation_HCO_Summary(popUpText);
    }

    @Then("^User should see the pop up with header (.*) in HCO Summary Page$")
    public void userShouldSeeDeletePopUpInHcoPage(String header_text) {
        hco_page.BeforeDeletePopUpInHcoPage(header_text);
    }

    @When("^User clicks on Delete button in the pop up in HCO Summary Page$")
    public void userClicksOnDeleteButton() {
        hco_page.clicksOnDeleteButtonFromPopUp();
    }

    @Then("^User should see the pop up after clicked delete with header (.*) in HCO Page$")
    public void userShouldSeeThePopUpAfterClickedDelete(String header_text) {
        hco_page.AfterDeletePopUpInHcoPage(header_text);
    }

    @Then("^User should see UnCollapse-Y Confirmation Warning pop-up in HCO Summary Page with message (.*)$")//for warning or error popup
    public void userShouldSeePopUpWithMessageInHCOSummaryPage(String popUpText) {
        hco_page.popUp_Text_and_Heading_Validation_HCO_Summary_UnCollapseY_popUp(popUpText);
    }
    @Then("^User sees all the buttons and record in Alternate Name Details section$")
    public void userSeesAllTheButtonsAndRecordInAlternateNameDetailsSection() {
        hco_page.Alternate_Name_Details_Section();
    }

    @Then("^User sees all the buttons and record in NPI Details section$")
    public void userSeesAllTheButtonsAndRecordInNPIDetailsSection() {
        hco_page.NPI_Details_Section();
    }

    @Then("^User sees all the buttons and record in NICE Alternate Identifiers Details section$")
    public void userSeesAllTheButtonsAndRecordInNICEAlternateIdentifiersDetailsSection() {
        hco_page.NICE_Alternate_Identifiers_Section();
    }

    @When("^User clicks on Add Row button in Alternate Name Details section and add (.*) record with (.*) and (.*)$")
    public void userClicksOnAddRowButtonInAlternateNameDetailsSection(String Name_Usage_Type, String Organization_Name, String Effective_Date) {
        hco_page.AddRecordInAlternateNameDetails(Name_Usage_Type,Organization_Name,Effective_Date);
    }

    @When("^User clicks on Add Row button in NPI Details section and add (.*) record with (.*)$")
    public void userClicksOnAddRowButtonInNPIDetailsSection(String National_Provider_Identifier, String Effective_Date) {
        hco_page.AddRecordInNPIDetails(National_Provider_Identifier,Effective_Date);
    }

    @When("^User clicks on Add Row button in NICE Alternate Identifiers section with (.*), (.*), (.*), (.*), (.*) and (.*)$")
    public void userClicksOnAddRowButtonInNICEAlternateIdentifiersSection(String Group_id,String Facility_id,String Group_type,String Group_name,String Facility_name,String Effective_Date) {
        hco_page.AddRecordInNICEAlternateIdentifiers(Group_id,Facility_id,Group_type,Group_name,Facility_name,Effective_Date);
    }


    @Then("^User clicks on Edit button in Alternate Name Details section to for (.*) and (.*)$")
    public void userClicksOnEditButtonInAlternateNameDetailsSection(String Name_Usage_Type, String Organization_Name) {
        hco_page.editRecordInAlternateNameDetails(Name_Usage_Type,Organization_Name);
    }

    @Then("^User clicks on Edit button in Taxonomy Details section to for (.*) and (.*)$")
    public void userClicksOnEditButtonInTaxonomyDetailsSection(String Provider_Type_Code, String Provider_Type_Description) {
        hco_page.editRecordInTaxonomyDetails(Provider_Type_Code,Provider_Type_Description);
    }

    @When("^User click on (.*) Button  in HCO Summary Page Alternate Identifiers Section$")
    public static void userClicksOnButtonInHCOSummaryAltId(String btn)
    {
        hco_page.clickButtonInHCOSummaryAlternateId(btn);
    }

    @When("^User clicks on (.*) Button  in HCO Summary Page Name Details Section$")
    public static void userClicksOnButtonInHCOSummaryNameDetails(String btn)
    {
        hco_page.clickButtonInHCOSummaryNameDetails(btn);
    }

    @When("^User clicks on (.*) Button  in HCO Summary Page Alternate Name Details Section$")
    public static void userClicksOnButtonInHCOSummaryAlternateNameDetails(String btn)
    {
        hco_page.clickButtonInHCOSummaryAlternateNameDetails(btn);
    }

    @When("^User clicks on (.*) Button  in HCO Summary Page NPI Details Section$")
    public static void userClicksOnButtonInHCOSummaryNPIDetails(String btn)
    {
        hco_page.clickButtonInHCOSummaryNPIDetails(btn);
    }

    @When("^User clicks on (.*) Button  in HCO Summary Page NICE Alternate Identifiers Details Section$")
    public static void userClicksOnButtonInHCOSummaryNICEAlternateIdentifiersDetails(String btn)
    {
        hco_page.clickButtonInHCOSummaryNICEAlternateIdentifiersDetails(btn);
    }

    @When("^User clicks on (.*) Button  in HCO Summary Page Taxonomy Details Section level 1$")
    public static void userClicksOnButtonInHCOSummaryTaxonomyNameDetailsLevel1(String btn)
    {
        hco_page.clickButtonInHCOSummaryTaxonomyNameDetailsLevel1(btn);
    }

    @And("^User collects expected results in HCO Summary Page Alternate Identifiers for (.*) (.*) (.*) (.*)$")
    public static void userCollectsExpectedResultValuesInHCOSummaryAlternateId(String idTp,String idVal,String cancReason,String lastUpdateUser)
    {
        hco_page.collectExpectedResultValues_HCOSummary_AltId(idTp,idVal,cancReason,lastUpdateUser);
    }

    @And("^User collects expected results in HCO Summary Page Name Details for (.*),(.*),(.*),(.*)$")
    public static void userCollectsExpectedResultValuesInHCOSummaryNameDetails(String nameUsageType,String orgName,String lastUpdatedDate,String lastUpdateUser)
    {
        hco_page.collectExpectedResultValues_HCOSummary_NameDetails(nameUsageType,orgName,lastUpdatedDate,lastUpdateUser);
    }

    @And("^User collects expected results in HCO Summary Page Alternate Name Details for (.*), (.*), (.*) and (.*)$")
    public static void userCollectsExpectedResultValuesInHCOSummaryAlternateNameDetails(String nameUsageType,String orgName,String lastUpdatedDate,String lastUpdateUser)
    {
        hco_page.collectExpectedResultValues_HCOSummary_AlternateNameDetails(nameUsageType,orgName,lastUpdatedDate,lastUpdateUser);
    }

    @And("^User collects expected results in HCO Summary Page NPI Details for (.*), (.*), (.*) and (.*)$")
    public static void userCollectsExpectedResultValuesInHCOSummaryNPIDetails(String npi,String npiStatus,String npiSourceTypeCode,String lastUpdateUser)
    {
        hco_page.collectExpectedResultValues_HCOSummary_NPIDetails(npi,npiStatus,npiSourceTypeCode,lastUpdateUser);
    }

    @When("^User collects expected results in HCO Summary Page NICE Alternate Identifiers Details for (.*), (.*), (.*), (.*), (.*) and (.*)$")
    public static void userCollectsExpectedResultValuesInHCOSummaryNICEAlternateIdentifiers(String groupId,String facilityId,String groupType,String groupName,String cancelReason,String lastUpdateUser)
    {
        hco_page.collectExpectedResultValues_HCOSummary_NICEAlternateIdentifiers(groupId,facilityId,groupType,groupName,cancelReason,lastUpdateUser);
    }

    @And("^User collects expected results in HCO Summary Page Taxonomy Details for (.*), (.*) and (.*) level 1$")
    public static void userCollectsExpectedResultValuesInHCOSummaryTaxonomyDetailsLevel1(String providerTypeCode,String providerTypeDescription,String lastUpdateUser)
    {
        hco_page.collectExpectedResultValues_HCOSummary_TaxonomyDetails_Level1(providerTypeCode,providerTypeDescription,lastUpdateUser);
    }

    @Then("^User enters filter values in HCO Summary Page Alternate Identifiers for (.*) (.*) (.*) (.*)$")
    public static void userEntersFilterValuesInHCOSummaryAlternateId(String idTp,String idVal,String cancReason,String lastUpdateUser)
    {
        hco_page.userEntersFilterValues_HCO_Summary_alId(idTp,idVal,cancReason,lastUpdateUser);
    }

    @Then("^User enters filter values in HCO Summary Page Name Details for (.*),(.*),(.*),(.*)$")
    public static void userEntersFilterValuesInHCOSummaryNameDetails(String nameUsageType,String orgName,String lastUpdatedDate,String lastUpdateUser)
    {
        hco_page.userEntersFilterValues_HCO_Summary_NameDetails(nameUsageType,orgName,lastUpdatedDate,lastUpdateUser);
    }

    @Then("^User enters filter values in HCO Summary Page Alternate Name Details for (.*), (.*), (.*) and (.*)$")
    public static void userEntersFilterValuesInHCOSummaryAlternateNameDetails(String nameUsageType,String orgName,String lastUpdatedDate,String lastUpdateUser)
    {
        hco_page.userEntersFilterValues_HCO_Summary_AlternateNameDetails(nameUsageType,orgName,lastUpdatedDate,lastUpdateUser);
    }

    @Then("^User enters filter values in HCO Summary Page NPI Details for (.*), (.*), (.*) and (.*)$")
    public static void userEntersFilterValuesInHCOSummaryNPIDetails(String npi,String npiStatus,String npiSourceTypeCode,String lastUpdateUser)
    {
        hco_page.userEntersFilterValues_HCO_Summary_NPIDetails(npi,npiStatus,npiSourceTypeCode,lastUpdateUser);
    }

    @Then("^User enters filter values in HCO Summary Page Taxonomy Details level 1 for (.*), (.*) and (.*)$")
    public static void userEntersFilterValuesInHCOSummaryTaxonomyDetailsLevel1(String providerTypeCode,String providerTypeDescription,String lastUpdateUser)
    {
        hco_page.userEntersFilterValues_HCO_Summary_TaxonomyDetailsLevel1(providerTypeCode,providerTypeDescription,lastUpdateUser);
    }

    @Then("^User enters filter values in HCO Summary Page NICE Alternate Identifiers Details for (.*), (.*), (.*), (.*), (.*) and (.*)$")
    public static void userEntersFilterValuesInHCOSummaryNICEAlternateIdentifiers(String groupId,String facilityId,String groupType,String groupName,String cancelReason,String lastUpdateUser)
    {
        hco_page.userEntersFilterValues_HCO_Summary_NICEAltIdentifiers(groupId,facilityId,groupType,groupName,cancelReason,lastUpdateUser);
    }

    @Then("User can see expected filter results in HCO Summary Page Alternate Identifiers Section")
    public static void userVerifyFilterValuesInHCOSummaryAlternateId()
    {
        hco_page.userVerifyFilterValues_HCO_Summary_alId();
    }

    @Then("User can see expected filter results in HCO Summary Page Name Details Section")
    public static void userVerifyFilterValuesInHCOSummaryNameDetails()
    {
        hco_page.userVerifyFilterValues_HCO_Summary_NameDetails();
    }

    @Then("User can see expected filter results in HCO Summary Page Alternate Name Details Section")
    public static void userVerifyFilterValuesInHCOSummaryAlternateNameDetails()
    {
        hco_page.userVerifyFilterValues_HCO_Summary_AlternateNameDetails();
    }

    @Then("User can see expected filter results in HCO Summary Page NPI Details Section")
    public static void userVerifyFilterValuesInHCOSummaryNPIDetails()
    {
        hco_page.userVerifyFilterValues_HCO_Summary_NPIDetails();
    }

    @Then("User can see expected filter results in HCO Summary Page Taxonomy Details Section level 1")
    public static void userVerifyFilterValuesInHCOSummaryTaxonomyDetailsLevel1()
    {
        hco_page.userVerifyFilterValues_HCO_Summary_TaxonomyDetailsLevel1();
    }

    @Then("User can see expected filter results in HCO Summary Page NICE Alternate Identifier Section")
    public static void userVerifyFilterValuesInHCOSummaryNiceAlternateIdentifier()
    {
        hco_page.userVerifyFilterValues_HCO_Summary_NiceAlternateIdentifier();
    }

    @When("^User clicks on Delete button from the record in (.*) section in HCO Summary Page$")
    public void userClicksOnDeleteButtonFromTheRecordInSectionInHCOSummaryPage(String section) {
        hco_page.ClicksOnDeleteButtonFromRecord(section);
    }
//filter steps
    //credentialDetails
    @Then("^User collects expected results in HCO Summary Page Credential Details for (.*)$")
    public void userCollectFilterExpectedRecords_credentialDetails(String credType)
    {
        hco_page.collectFilterData_credentialDetails(credType);
    }
    @Then("^User enters filter values in HCO Summary Page Credential Details for (.*)$")
    public void userEntersFilterData_credentialDetails(String a1)
    {
        hco_page.enterFilterDate_credentialDetails(a1);
    }
    @Then ("^User can see expected filter results in HCO Summary Page Credential Details Section$")
    public void userVerifyFilterSdpHCP_credentialDetails()
    {
        hco_page.verifyFilter_credentialDetails();
    }
    @Then("^User clicks on (.*) Button  in HCO Summary Page Credential Details Section$")
    public void clickBtnSdpHCP_credentialDetails(String btn)
    {
        hco_page.clickBtn_credentialDetails(btn);
    }

    //Identification Details
    @Then("^User collects expected results in HCO Summary Page Identification Details for (.*),(.*),(.*),(.*),(.*)$")
    public void userCollectFilterExpectedRecords_IdentificationDetails(String a1,String a2,String a3,String a4,String a5)
    {
        hco_page.collectFilterData_identificationDetails(a1,a2,a3,a4,a5);
    }
    @Then("^User enters filter values in HCO Summary Page Identification Details for (.*),(.*),(.*),(.*),(.*)$")
    public void userEntersFilterData_IdentificationDetails(String a1,String a2,String a3,String a4,String a5)
    {
        hco_page.enterFilterDate_identificationDetails(a1,a2,a3,a4,a5);
    }
    @Then ("^User can see expected filter results in HCO Summary Page Identification Details Section$")
    public void userVerifyFilterSdpHCP_IdentificationDetails()
    {
        hco_page.verifyFilter_identificationDetails();
    }
    @Then("^User clicks on (.*) Button  in HCO Summary Page Identification Details Section$")
    public void clickBtnSdpHCP_IdentificationDetails(String btn)
    {
        hco_page.clickBtn_identificationDetails(btn);
    }
//Electronic Communications
    @Then("^User collects expected results in HCO Summary Page Electronic Communications for (.*),(.*),(.*)$")
    public void userCollectFilterExpectedRecords_ElectronicCommunications(String a1,String a2,String a3)
    {
        hco_page.collectFilterData_electronicCommunications(a1,a2,a3);
    }
    @Then("^User enters filter values in HCO Summary Page Electronic Communications for (.*),(.*),(.*)$")
    public void userEntersFilterData_ElectronicCommunications(String a1,String a2,String a3)
    {
        hco_page.enterFilterDate_electronicCommunications(a1,a2,a3);
    }
    @Then ("^User can see expected filter results in HCO Summary Page Electronic Communications Section$")
    public void userVerifyFilterSdpHCP_ElectronicCommunications()
    {
        hco_page.verifyFilter_electronicCommunications();
    }
    @Then("^User clicks on (.*) Button  in HCO Summary Page Electronic Communications Section$")
    public void clickBtnSdpHCP_ElectronicCommunications(String btn)
    {
        hco_page.clickBtn_electronicCommunications(btn);
    }
//TINs Used
    @Then("^User collects expected results in HCO Summary Page TINs Used for (.*),(.*),(.*)$")
    public void userCollectFilterExpectedRecords_TINsUsed(String a1,String a2,String a3)
    {
        hco_page.collectFilterData_tinsUsed(a1,a2,a3);
    }
    @Then("^User enters filter values in HCO Summary Page TINs Used for (.*),(.*),(.*)$")
    public void userEntersFilterData_TINsUsed(String a1,String a2,String a3)
    {
        hco_page.enterFilterDate_tinsUsed(a1,a2,a3);
    }
    @Then ("^User can see expected filter results in HCO Summary Page TINs Used Section$")
    public void userVerifyFilterSdpHCP_TINsUsed()
    {
        hco_page.verifyFilter_tinsUsed();
    }
    @Then("^User clicks on (.*) Button  in HCO Summary Page TINs Used Section$")
    public void clickBtnSdpHCP_TINsUsed(String btn)
    {
        hco_page.clickBtn_tinsUsed(btn);
    }

//TINs Owned
    @Then("^User collects expected results in HCO Summary Page TINs Owned for (.*),(.*)$")
    public void userCollectFilterExpectedRecords_TINsOwned(String a1,String a2)
    {
        hco_page.collectFilterData_tinsOwned(a1,a2);
    }
    @Then("^User enters filter values in HCO Summary Page TINs Owned for (.*),(.*)$")
    public void userEntersFilterData_TINsOwned(String a1,String a2)
    {
        hco_page.enterFilterDate_tinsOwned(a1,a2);
    }
    @Then ("^User can see expected filter results in HCO Summary Page TINs Owned Section$")
    public void userVerifyFilterSdpHCP_TINsOwned()
    {
        hco_page.verifyFilter_tinsOwned();
    }
    @Then("^User clicks on (.*) Button  in HCO Summary Page TINs Owned Section$")
    public void clickBtnSdpHCP_TINsOwned(String btn)
    {
        hco_page.clickBtn_tinsOwned(btn);
    }

//Process Exception
    @Then("^User collects expected results in HCO Summary Page Process Exception for (.*),(.*)$")
    public void userCollectFilterExpectedRecords_ProcessException(String a1,String a2)
    {
        hco_page.collectFilterData_processException(a1,a2);
    }
    @Then("^User enters filter values in HCO Summary Page Process Exception for (.*),(.*)$")
    public void userEntersFilterData_ProcessException(String a1,String a2)
    {
        hco_page.enterFilterDate_processException(a1,a2);
    }
    @Then ("^User can see expected filter results in HCO Summary Page Process Exception Section$")
    public void userVerifyFilterSdpHCP_ProcessException()
    {
        hco_page.verifyFilter_processException();
    }
    @Then("^User clicks on (.*) Button  in HCO Summary Page Process Exception Section$")
    public void clickBtnSdpHCP_ProcessException(String btn)
    {
        hco_page.clickBtn_processException(btn);
    }

//Sanction Data
    @Then("^User collects expected results in HCO Summary Page Sanction Data for (.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*)$")
    public void userCollectFilterExpectedRecords_SanctionData(String a1, String a2, String a3, String a4, String a5, String a6, String a7, String a8, String a9, String a10, String a11, String a12, String a13, String a14, String a15, String a16, String a17)
    {
        hco_page.collectFilterData_sanctionData(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17);
    }
    @Then("^User enters filter values in HCO Summary Page Sanction Data for Blank$")
    public void userEntersBlankFilterData_SanctionData()
    {
        hco_page.enterFilterDate_sanctionData("", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "");
    }
    @Then("^User enters filter values in HCO Summary Page Sanction Data for (.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*),(.*)$")
    public void userEntersFilterData_SanctionData(String a1, String a2, String a3, String a4, String a5, String a6, String a7, String a8, String a9, String a10, String a11, String a12, String a13, String a14, String a15, String a16, String a17)
    {
        hco_page.enterFilterDate_sanctionData(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17);
    }
    @Then ("^User can see expected filter results in HCO Summary Page Sanction Data Section$")
    public void userVerifyFilterSdpHCP_SanctionData()
    {
        hco_page.verifyFilter_sanctionData();
    }

    @Then("^User clicks on (.*) Button  in HCO Summary Page Sanction Data Section$")
    public void clickBtnSdpHCP_SanctionData(String btn)
    {
        hco_page.clickBtn_sanctionData(btn);
    }

    @Then("^User (should|shouldn't) see (.*),(.*),(.*) in HCO Page Alternate Identifier Section$")
    public void AddAndDeleteRecordInHCOPageAlternateIdentifierSection(String should, String Identifier_Type, String Identifier_Value, String Effective_Date) {
        boolean isRecordPresent = hco_page.isRecordPresentInAlternateIdentifierSection(Identifier_Type, Identifier_Value, Effective_Date);

        if ("should".equals(should)) {
            Assert.assertTrue("Record is not present in Alternate Identifier Section", isRecordPresent);
        } else {
            Assert.assertFalse("Record is present in Alternate Identifier Section", isRecordPresent);
        }
    }

    @Then("^User (should|shouldn't) see (.*),(.*),(.*) in HCO Page Name Details Section$")
    public void AddAndDeleteInHCOPageNameDetailsSection(String should, String Name_Usage_Type, String Organization_Name, String Effective_Date) {

        boolean isRecordPresent = hco_page.isRecordPresentInNameDetailsSection(Name_Usage_Type, Organization_Name, Effective_Date);

        if ("should".equals(should)) {
            Assert.assertTrue("Record is not present in Name Details Section", isRecordPresent);
        } else {
            Assert.assertFalse("Record is present in Name Details Section", isRecordPresent);
        }
    }

    @Then("^User (should|shouldn't) see (.*),(.*),(.*) in HCO Page Alternate Name Details Section$")
    public void AddAndDeleteInHCOPageAlternateNameDetailsSection(String should, String Name_Usage_Type, String Organization_Name, String Effective_Date) {
        boolean isRecordPresent = hco_page.isRecordPresentInAlternateNameDetailsSection(Name_Usage_Type, Organization_Name, Effective_Date);

        if ("should".equals(should)) {
            Assert.assertTrue("Record is not present in Alternate Name Details Section", isRecordPresent);
        } else {
            Assert.assertFalse("Record is present in Alternate Name Details Section", isRecordPresent);
        }
    }

    @Then("^User (should|shouldn't) see (.*),(.*) in HCO Page NPI Details Section$")
    public void AddAndDeleteInHCOPageNPIDetailsSection(String should, String National_Provider_Identifier, String NPI_Start_Date) {
        boolean isRecordPresent = hco_page.isRecordPresentInNPIDetailsSection(National_Provider_Identifier, NPI_Start_Date);

        if ("should".equals(should)) {
            Assert.assertTrue("Record is not present in NPI Details Section", isRecordPresent);
        } else {
            Assert.assertFalse("Record is present in NPI Details Section", isRecordPresent);
        }
    }

    @Then("^User (should|shouldn't) see (.*),(.*) in HCO Page NICE Alternate Identifiers Section$")
    public void AddAndDeleteInHCOPageNICEAlternateIdentifiersSection(String should, String Group_id, String Facility_id, String Group_type, String Group_name, String Facility_name, String Effective_Date) {
        boolean isRecordPresent = hco_page.isRecordPresentInNICEAlternateIdentifiersSection(Group_id, Facility_id, Group_type, Group_name, Facility_name, Effective_Date);

        if ("should".equals(should)) {
            Assert.assertTrue("Record is not present in NICE Alternate Identifiers Section", isRecordPresent);
        } else {
            Assert.assertFalse("Record is present in NICE Alternate Identifiers Section", isRecordPresent);
        }
    }
}
