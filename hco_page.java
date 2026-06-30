package Pages;

import Pages.PageRepository.hcoSummary_webElements;
import UISteps.UI_Hooks;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.uhg.pmdm.common.ProjectVariables;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import uiUtility.*;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static uiUtility.ConditionalWaits.waitUntilClickable;
import static uiUtility.ConditionalWaits.waitUntilVisible;
import static uiUtility.JS_Executor.jsClick;
import static uiUtility.MouseActions.userMouseClicks;

public class hco_page extends UI_Hooks
{

    final static Logger logger = LogManager.getLogger(hco_page.class.getName());
    //	static ChromeDriver driver = null;
    private static final boolean False = false;
    private static final boolean True = true;


    @Before
    public void setScenarioName(Scenario scenario){
        ProjectVariables.setCurrentScenarioObject(scenario);
    }

    public static void clickOnSubmitButton() {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement submit = pageRepo.getSubmit();
        if (submit.isDisplayed()) {
            jsClick(driver, submit);
        } else {
            Assertions.fail("Submit button is not Displayed...");
            TakeUIScreenshot.capture(driver);
        }
    }

//    public static void ProviderType(String pro_type) //refactor needed
//    {
//        try {
//            if (Objects.equals(pro_type, "HCP")) {
////				if (driver.findElement(By.xpath(".//td[contains(text(),'HCP')]")).isDisplayed() == False) {
////					ExtentCucumberAdapter.addTestStepLog("Provider Type is not HCP");
////					Assertions.fail("Provider Type is not HCP");
////					driver.close();
//                //			Clicking on HCP
//                driver.findElement(By.xpath(".//td[contains(text(),'HCP')]")).click();
//            }
////			}
//            else {
////				if (driver.findElement(By.xpath(".//td[contains(text(),'HCO')]")).isDisplayed() == False) {
////					ExtentCucumberAdapter.addTestStepLog("Provider Type is not HCO");
////					Assertions.fail("Provider Type is not HCO");
////					driver.close();
//                //			Clicking on HCO
//                driver.findElement(By.xpath(".//td[contains(text(),'HCO')]")).click();
//
//            }
//        } catch (Exception e) {
//            System.out.println("Something went wrong-Label or Provider Type is neither HCO nor HCP");
//            TakeUIScreenshot.capture(driver);
//            Assertions.fail("Something went wrong-Label or Provider Type is neither HCO nor HCP");
//            e.printStackTrace();
//
//        }
//    }




    public static void SummaryPage() throws InterruptedException //refactor needed
    {
        try {
            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            String title= pageRepo.getHcoSummaryHeader().getText();
            System.out.println("*"+title+"*");
            Assertions.assertEquals("  HCO Summary",title);
        }
        catch (Exception e) {
            System.out.println("Something went wrong-Label or Summary Page is neither HCO nor HCP");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Something went wrong-Label or Summary Page is neither HCO nor HCP");
            e.printStackTrace();
        }
        finally {
            Thread.sleep(10000);
        }
    }

    public static void userHighlightsTheHCOSummaryPageHeader(){
        try
        {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            WebElement ele = pageRepo.getHcoSummaryHeader();
            JS_Executor.highlightElement(driver, ele);
        }
        catch (Exception e){
            System.out.println("Something went wrong-Label or Summary Page is not HCO");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Something went wrong-Label or Summary Page is not HCO");
            e.printStackTrace();

        }
    }

    public  static void scrollToHCOSummarySection(String Section)
    {
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            WebElement ele = null;
            if (Section.equalsIgnoreCase("Alternate Identifiers")) {
                ele = pageRepo.getAlternateIdentifiersSection();

            }
            if (Section.equalsIgnoreCase("Name Details")) {
                ele = pageRepo.getNameDetailsSection();
            }
            if (Section.equalsIgnoreCase("Alternate Name Details")) {
                ele = pageRepo.getAlternateNameDetailsSection();
            }
            System.out.println("location : "+ele.getLocation());
            JS_Executor.scrollToElement(driver, ele);
        } catch (Exception e) {
            TakeUIScreenshot.capture(driver);
            e.printStackTrace();
        }
    }

    public static void userClicksHCOSP_Url_forTinUsed(String tin,String tinTp)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> tinList = pageRepo.getHcoTinsUsed_TinURL_Lists();
        List<WebElement> tinTypeList = pageRepo.getHcoTinsUsed_TinTypeLists();
        WebElement tinUrl=null;
        for(int i=0;i<tinList.size();i++)
        {
            if(tinList.get(i).getText().equals(tin) && tinTypeList.get(i).getText().equalsIgnoreCase(tinTp))
            {
                tinUrl=tinList.get(i);
                waitUntilClickable(driver,tinUrl,20);
                tinUrl.click();
                break;
            }
        }
    }

    public static void userClicksHCOSP_Url_forTinOwned(String tin,String tinTp)
    {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> tinList = pageRepo.getHcoTinsOwned_TinURL_Lists();
        List<WebElement> tinTypeList = pageRepo.getHcoTinsOwned_TinTypeLists();

        for (int i = 0; i < tinList.size(); i++) {
            if (tinList.get(i).getText().equals(tin) && tinTypeList.get(i).getText().equalsIgnoreCase(tinTp)) {
                WebElement tinUrl = tinList.get(i);
                waitUntilClickable(driver, tinUrl, 20);
                tinUrl.click();
                break;
            }
        }
    }

//    public static void expandHCOSummarySection(String Section)
//    {
//        boolean expSuccess=false;
//        int i=1;
//        try {
//            do {
//                if(i++>=10)break;
//                try {
//                    hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
//                    WebElement ele = null;
//                    System.out.println("|"+Section+"|");
//                    if (Section.equalsIgnoreCase("Alternate Identifiers")) {
//                        ele = pageRepo.getAlternateIdentifiersSection();
//
//                    }
//                    if (Section.equalsIgnoreCase("Name Details")) {
//                        ele = pageRepo.getNameDetailsSection();
//                    }
//                    if (Section.equalsIgnoreCase("Alternate Name Details")) {
//                        ele = pageRepo.getAlternateNameDetailsSection();
//                    }
//
//                    if (Section.equalsIgnoreCase("Taxonomy by Business Segment")) {
//                        ele = pageRepo.getTaxonomyByBusinessSegmentSection();
//                    }
//                    if (Section.equalsIgnoreCase("Taxonomy Details")) {
//                        ele = pageRepo.getTaxonomyDetailsSection();
//                    }
//                    if (Section.equalsIgnoreCase("Credential Details")) {
//                        ele = pageRepo.getCredentialDetailsSection();
//                    }
//                    if (Section.equalsIgnoreCase("Identification Details")) {
//                        ele = pageRepo.getIdentificationDetailsSection();
//                    }
//                    if (Section.equalsIgnoreCase("NPI Details")) {
//                        ele = pageRepo.getNpiDetailsSection();
//                    }
//                    if (Section.equalsIgnoreCase("Electronic Communications")) {
//                        ele = pageRepo.getElectronicCommunicationsSection();
//                    }
//                    if (Section.equalsIgnoreCase("NICE Alternate Identifiers")) {
//                        ele = pageRepo.getNiceAlternateIdentifiersSection();
//                    }
//                    if (Section.equalsIgnoreCase("TINs Used")) {
//                        ele = pageRepo.getTinsUsedSection();
//                    }
//                    if (Section.equalsIgnoreCase("TINs Owned")) {
//                        ele = pageRepo.getTinsOwnedSection();
//                    }
//                    if (Section.equalsIgnoreCase("Process Exception")) {
//                        ele = pageRepo.getProcessExceptionSection();
//                    }
//                    if (Section.equalsIgnoreCase("Sanction Data")) {
//                        ele = pageRepo.getSanctionDataSection();
//                    }
//                    assert ele != null;
//                    JS_Executor.scroll(driver, ele.getLocation());
//                    waitUntilClickable(driver, ele, 30);
//                    String areaExapandedStatus=ele.getAttribute("aria-expanded");
//                    if(areaExapandedStatus.toLowerCase().contains("false"))
//                        //ele.click();
////                        jsClick(driver,ele);
//                        userMouseClicks(ele);
//
//                    else
//                        expSuccess = true;
//                } catch (StaleElementReferenceException se) {
//                    expSuccess = false;
//                }
//            }while(!expSuccess);
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            System.out.println(Section+ " section is not expanded");
//            TakeUIScreenshot.capture(driver);
//            Assertions.fail(Section+ " section is not expanded");
//        }
//    }

    // In hco_page.java

    public static void expandHCOSummarySection(String Section) {
        boolean expSuccess = false;
        int attempts = 0;
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);

        while (!expSuccess && attempts < 5)
        {
            System.out.println("Attempt Number : "+attempts);
            try {
                WebElement sectionElement = getSectionElement(Section, pageRepo);
                JS_Executor.scroll(driver, sectionElement.getLocation());
                waitUntilClickable(driver, sectionElement, 30);

                String areaExpandedStatus = sectionElement.getAttribute("aria-expanded");
                if (areaExpandedStatus != null && areaExpandedStatus.equalsIgnoreCase("false")) {
                    jsClick(driver, sectionElement);
                }

                // Wait for filter button to be visible
                WebElement filterBtn = getFilterButtonForSection(Section, pageRepo);
                try {
                    waitUntilVisible(driver, filterBtn, 10);
                    if (filterBtn.isDisplayed()) {
                        expSuccess = true;
                    } else {
                        throw new NoSuchElementException("Filter button not visible");
                    }
                } catch (Exception e) {
                    driver.navigate().refresh();
                    // Wait for the section element or filter button to be visible again
                    waitUntilVisible(driver, getSectionElement(Section, pageRepo), 20);
                    // Click the expand button again after refresh
                    WebElement refreshedSectionElement = getSectionElement(Section, pageRepo);
                    JS_Executor.scroll(driver, refreshedSectionElement.getLocation());
                    waitUntilClickable(driver, refreshedSectionElement, 30);
                    String refreshedAreaExpandedStatus = refreshedSectionElement.getAttribute("aria-expanded");
                    if (refreshedAreaExpandedStatus != null && refreshedAreaExpandedStatus.equalsIgnoreCase("false")) {
                        driver.navigate().refresh();
                       // jsClick(driver, refreshedSectionElement);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                break;
            }
            attempts++;
        }

        if (!expSuccess) {
            Assertions.fail("Filter button not visible after expanding section and refreshing.");
        }
    }

    // Helper to get section element
    private static WebElement getSectionElement(String Section, hcoSummary_webElements pageRepo) {
        return switch (Section.toLowerCase()) {
            case "alternate identifiers" -> pageRepo.getAlternateIdentifiersSection();
            case "name details" -> pageRepo.getNameDetailsSection();
            case "alternate name details" -> pageRepo.getAlternateNameDetailsSection();
            case "taxonomy by business segment" -> pageRepo.getTaxonomyByBusinessSegmentSection();
            case "taxonomy details" -> pageRepo.getTaxonomyDetailsSection();
            case "credential details" -> pageRepo.getCredentialDetailsSection();
            case "identification details" -> pageRepo.getIdentificationDetailsSection();
            case "npi details" -> pageRepo.getNpiDetailsSection();
            case "electronic communications" -> pageRepo.getElectronicCommunicationsSection();
            case "nice alternate identifiers" -> pageRepo.getNiceAlternateIdentifiersSection();
            case "tins used" -> pageRepo.getTinsUsedSection();
            case "tins owned" -> pageRepo.getTinsOwnedSection();
            case "process exception" -> pageRepo.getProcessExceptionSection();
            case "sanction data" -> pageRepo.getSanctionDataSection();
            default -> throw new IllegalArgumentException("Unknown section: " + Section);
        };
    }

    // Helper to get filter button for a section
    private static WebElement getFilterButtonForSection(String Section, hcoSummary_webElements pageRepo) {
        return switch (Section.toLowerCase()) {
            case "alternate name details" -> pageRepo.getAlternateNameDetailsShowFilters();
            case "name details" -> pageRepo.getNameDetailsShowFilters();
            case "alternate identifiers" -> pageRepo.getAlternateIdentifiersShowFilters();
            case "taxonomy by business segment" -> pageRepo.getTaxonomyByBusinessSegmentShowFiltersButton();
            case "taxonomy details" -> pageRepo.getTaxonomyDetailsLevel1ShowFilters();
            case "credential details" -> pageRepo.getCredentialDetailsShowFiltersButton();
            case "identification details" -> pageRepo.getIdentificationDetailsShowFiltersButton();
            case "npi details" -> pageRepo.getNPIDetailsShowFilters();
            case "electronic communications" -> pageRepo.getElectronicCommunicationsShowFiltersButton();
            case "nice alternate identifiers" -> pageRepo.getNICEAlternateIdentifierShowFilters();
            case "tins used" -> pageRepo.getTinsUsedShowFiltersButton();
            case "tins owned" -> pageRepo.getTinsOwnedShowFiltersButton();
            case "process exception" -> pageRepo.getProcessExceptionShowFiltersButton();
            case "sanction data" -> pageRepo.getSanctionDataShowFiltersButton();
            // Add other cases as needed
            default -> throw new IllegalArgumentException("Unknown section: " + Section);
        };
    }

//    // Helper to get refresh button
//    private static WebElement getRefreshButton(hcoSummary_webElements pageRepo) {
//        return pageRepo.getRefresh();
//    }

    public static void condenseHCOSummarySection(String Section)
    {
        boolean expSuccess;
        int i=1;
        try {
            do {
                if(i++>=3)break;
                try {
                    hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
                    WebElement ele = null;
                    System.out.println("|"+Section+"|");
                    if (Section.equalsIgnoreCase("Name Details")) {
                        ele = pageRepo.getNameDetailsSection();
                    }
                    if (Section.equalsIgnoreCase("Alternate Name Details")) {
                        ele = pageRepo.getAlternateNameDetailsSection();
                    }

                    if (Section.equalsIgnoreCase("Taxonomy by Business Segment")) {
                        ele = pageRepo.getTaxonomyByBusinessSegmentSection();
                    }
                    if (Section.equalsIgnoreCase("Taxonomy Details")) {
                        ele = pageRepo.getTaxonomyDetailsSection();
                    }
                    if (Section.equalsIgnoreCase("Credential Details")) {
                        ele = pageRepo.getCredentialDetailsSection();
                    }
                    if (Section.equalsIgnoreCase("Identification Details")) {
                        ele = pageRepo.getIdentificationDetailsSection();
                    }
                    if (Section.equalsIgnoreCase("NPI Details")) {
                        ele = pageRepo.getNpiDetailsSection();
                    }
                    if (Section.equalsIgnoreCase("Electronic Communications")) {
                        ele = pageRepo.getElectronicCommunicationsSection();
                    }
                    if (Section.equalsIgnoreCase("Alternate Identifiers")) {
                        ele = pageRepo.getAlternateIdentifiersSection();
                    }
                    if (Section.equalsIgnoreCase("NICE Alternate Identifiers")) {
                        ele = pageRepo.getNiceAlternateIdentifiersSection();
                    }
                    if (Section.equalsIgnoreCase("TINs Used")) {
                        ele = pageRepo.getTinsUsedSection();
                    }
                    if (Section.equalsIgnoreCase("TINs Owned")) {
                        ele = pageRepo.getTinsOwnedSection();
                    }
                    if (Section.equalsIgnoreCase("Process Exception")) {
                        ele = pageRepo.getProcessExceptionSection();
                    }
                    if (Section.equalsIgnoreCase("Sanction Data")) {
                        ele = pageRepo.getSanctionDataSection();
                    }
                    assert ele != null;
                    JS_Executor.scroll(driver, ele.getLocation());
                    waitUntilClickable(driver, ele, 30);
                    //ele.click();
                    jsClick(driver,ele);
                    //userMouseClicks(ele);
                    expSuccess = true;
                } catch (StaleElementReferenceException se) {
                    expSuccess = false;
                }
            }while(!expSuccess);
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println(Section+ " section is not expanded");
            TakeUIScreenshot.capture(driver);
            Assertions.fail(Section+ " section is not expanded");
        }
    }

    public static void bordersHCOSummarySection
            (String Section, String colour,String thickness,String type)
    {

        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            WebElement ele = null;
            System.out.println("|"+Section+"|");
            if (Section.equalsIgnoreCase("Alternate Identifiers")) {
                ele = pageRepo.getAlternateIdentifiers();
            }
            if (Section.equalsIgnoreCase("Name Details")) {
                ele = pageRepo.getNameDetails();
            }
            if (Section.equalsIgnoreCase("Alternate Name Details")) {
                ele = pageRepo.getAlternateNameDetails();
            }
            if (Section.equalsIgnoreCase("Taxonomy by Business Segment")) {
                ele = pageRepo.getTaxonomyByBusinessSegment();
            }
            if (Section.equalsIgnoreCase("Taxonomy Details")) {
                ele = pageRepo.getTaxonomyDetails();
            }
            if (Section.equalsIgnoreCase("Credential Details")) {
                ele = pageRepo.getCredentialDetails();
            }
            if (Section.equalsIgnoreCase("Identification Details")) {
                ele = pageRepo.getIdentificationDetails();
            }
            if (Section.equalsIgnoreCase("NPI Details")) {
                ele = pageRepo.getNpiDetails();
            }
            if (Section.equalsIgnoreCase("Electronic Communications")) {
                ele = pageRepo.getElectronicCommunications();
            }
            if (Section.equalsIgnoreCase("NICE Alternate Identifiers")) {
                ele = pageRepo.getNiceAlternateIdentifiers();
            }
            if (Section.equalsIgnoreCase("TINs Used")) {
                ele = pageRepo.getTinsUsed();
            }
            if (Section.equalsIgnoreCase("TINs Owned")) {
                ele = pageRepo.getTinsOwned();
            }
            if (Section.equalsIgnoreCase("Process Exception")) {
                ele = pageRepo.getProcessException();
            }
            if (Section.equalsIgnoreCase("Sanction Data")) {
                ele = pageRepo.getSanctionData();
            }

            assert ele != null;
            JS_Executor.scroll(driver, ele.getLocation());
            waitUntilClickable(driver, ele, 30);

            JS_Executor.borderElement(driver,ele,colour,thickness,type);
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println(Section+ " section is not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail(Section+ " section is not highlighted", e);
        }
    }
    public static void highlightHCOSummarySection(String Section)
    {highlightHCOSummarySection(Section,"yellow");}

    public static void highlightHCOSummarySection(String Section,String highlightColour)
    {

    try {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement ele = null;
        System.out.println("|"+Section+"|");
        if (Section.equalsIgnoreCase("Alternate Identifiers")) {
            ele = pageRepo.getAlternateIdentifiers();
        }
        if (Section.equalsIgnoreCase("Name Details")) {
            ele = pageRepo.getNameDetails();
        }
        if (Section.equalsIgnoreCase("Alternate Name Details")) {
            ele = pageRepo.getAlternateNameDetails();
        }
        if (Section.equalsIgnoreCase("Taxonomy by Business Segment")) {
            ele = pageRepo.getTaxonomyByBusinessSegment();
        }
        if (Section.equalsIgnoreCase("Taxonomy Details")) {
            ele = pageRepo.getTaxonomyDetails();
        }
        if (Section.equalsIgnoreCase("Credential Details")) {
            ele = pageRepo.getCredentialDetails();
        }
        if (Section.equalsIgnoreCase("Identification Details")) {
            ele = pageRepo.getIdentificationDetails();
        }
        if (Section.equalsIgnoreCase("NPI Details")) {
            ele = pageRepo.getNpiDetails();
        }
        if (Section.equalsIgnoreCase("Electronic Communications")) {
            ele = pageRepo.getElectronicCommunications();
        }
        if (Section.equalsIgnoreCase("NICE Alternate Identifiers")) {
            ele = pageRepo.getNiceAlternateIdentifiers();
        }
        if (Section.equalsIgnoreCase("TINs Used")) {
            ele = pageRepo.getTinsUsed();
        }
        if (Section.equalsIgnoreCase("TINs Owned")) {
            ele = pageRepo.getTinsOwned();
        }
        if (Section.equalsIgnoreCase("Process Exception")) {
            ele = pageRepo.getProcessException();
        }
        if (Section.equalsIgnoreCase("Sanction Data")) {
            ele = pageRepo.getSanctionData();
        }

        assert ele != null;
        JS_Executor.scroll(driver, ele.getLocation());
        waitUntilClickable(driver, ele, 30);

        JS_Executor.highlightElement(driver,ele,highlightColour);
}
        catch (Exception e) {
            e.printStackTrace();
            System.out.println(Section+ " section is not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail(Section+ " section is not highlighted", e);
        }
    }

    public static void highlightsNameDetailsSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getNameDetailsAddRow(),
                    pageRepo.getNameDetailsShowFilters(),
                    pageRepo.getNameDetails_setPageLimit_10_btn(),
                    pageRepo.getNameDetails_setPageLimit_25_btn(),
                    pageRepo.getNameDetails_setPageLimit_50_btn(),
                    pageRepo.getNameDetails_setPageLimit_100_btn(),
                    pageRepo.getNameDetails_goBtn(),
                    pageRepo.getNameDetails_prevBtn(),
                    pageRepo.getNameDetails_nextBtn(),
                    pageRepo.getNameDetailsSortBtn_NameUsageType(),
                    pageRepo.getNameDetailsSortBtn_OrganizationName(),
                    pageRepo.getNameDetailsSortBtn_EffectiveDate(),
                    pageRepo.getNameDetailsSortBtn_CancelDate(),
                    pageRepo.getNameDetailsSortBtn_LastUpdatedDate(),
                    pageRepo.getNameDetailsSortBtn_LastUpdatedUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Name Details section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Name Details section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsAlternateNameDetailsSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getAlternateNameDetailsAddRow(),
                    pageRepo.getAlternateNameDetailsShowFilters(),
                    pageRepo.getAltNameDetailsPageLimit_10_Btn(),
                    pageRepo.getAltNameDetailsPageLimit_25_Btn(),
                    pageRepo.getAltNameDetailsPageLimit_50_Btn(),
                    pageRepo.getAltNameDetailsPageLimit_100_Btn(),
                    pageRepo.getAltNameDetails_goPageBtn(),
                    pageRepo.getAltNameDetails_prevPageBtn(),
                    pageRepo.getAltNameDetails_nextPageBtn(),
                    pageRepo.getAltNameDetailsSortBtn_NameUsageType(),
                    pageRepo.getAltNameDetailsSortBtn_OrganizationName(),
                    pageRepo.getAltNameDetailsSortBtn_EffectiveDate(),
                    pageRepo.getAltNameDetailsSortBtn_CancelDate(),
                    pageRepo.getAltNameDetailsSortBtn_LastUpdatedDate(),
                    pageRepo.getAltNameDetailsSortBtn_LastUpdatedUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Alternate Name Details section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Alternate Name Details section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsTaxonomyDetailsSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getTaxonomyDetailsLevel1ShowFilters(),
                    pageRepo.getTaxonomyDetails_hco_level1_setLimit10Btn(),
                    pageRepo.getTaxonomyDetails_hco_level1_setLimit25Btn(),
                    pageRepo.getTaxonomyDetails_hco_level1_setLimit50Btn(),
                    pageRepo.getTaxonomyDetails_hco_level1_setLimit100Btn(),
                    pageRepo.getTaxonomyDetails_hco_level1_goPageBtn(),
                    pageRepo.getTaxonomyDetails_hco_level1_previousPageBtn(),
                    pageRepo.getTaxonomyDetails_hco_level1_nextPageBtn(),
                    pageRepo.getTaxonomyDetailsSortBtn_ProviderTypeCode(),
                    pageRepo.getTaxonomyDetailsSortBtn_ProviderTypeDescription(),
                    pageRepo.getTaxonomyDetailsSortBtn_EffectiveDate(),
                    pageRepo.getTaxonomyDetailsSortBtn_CancelDate(),
                    pageRepo.getTaxonomyDetailsSortBtn_LastUpdatedDate(),
                    pageRepo.getTaxonomyDetailsSortBtn_LastUpdatedUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Taxonomy Details section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Taxonomy Details section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsTaxonomyByBusinessSegmentSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getTaxonomyByBusinessSegmentShowFiltersButton(),
                    pageRepo.getTaxonomyByBusinessSegmentPaginationButton10(),
                    pageRepo.getTaxonomyByBusinessSegmentPaginationButton25(),
                    pageRepo.getTaxonomyByBusinessSegmentPaginationButton50(),
                    pageRepo.getTaxonomyByBusinessSegmentPaginationButton100(),
                    pageRepo.getTaxonomyByBusinessSegmentPaginationButtonGo(),
                    pageRepo.getTaxonomyByBusinessSegmentPaginationButtonPrevious(),
                    pageRepo.getTaxonomyByBusinessSegmentPaginationButtonNext(),
                    pageRepo.getTaxonomyByBusinessSegmentSortBtn_BusinessSegmentCode(),
                    pageRepo.getTaxonomyByBusinessSegmentSortBtn_BusinessSegmentDescription(),
                    pageRepo.getTaxonomyByBusinessSegmentSortBtn_ProviderTypeCode(),
                    pageRepo.getTaxonomyByBusinessSegmentSortBtn_ProviderTypeDescription(),
                    pageRepo.getTaxonomyByBusinessSegmentSortBtn_EffectiveDate(),
                    pageRepo.getTaxonomyByBusinessSegmentSortBtn_CancelDate(),
                    pageRepo.getTaxonomyByBusinessSegmentSortBtn_LastUpdatedDate(),
                    pageRepo.getTaxonomyByBusinessSegmentSortBtn_LastUpdatedUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Taxonomy By Business Segment section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Taxonomy By Business Segment section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsCredentialDetailsSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getCredentialDetailsShowFiltersButton(),
                    pageRepo.getCredentialDetailsPaginationButton10(),
                    pageRepo.getCredentialDetailsPaginationButton25(),
                    pageRepo.getCredentialDetailsPaginationButton50(),
                    pageRepo.getCredentialDetailsPaginationButton100(),
                    pageRepo.getCredentialDetailsPaginationButtonGo(),
                    pageRepo.getCredentialDetailsPaginationButtonPrevious(),
                    pageRepo.getCredentialDetailsPaginationButtonNext(),
                    pageRepo.getCredentialDetailsSortButton_CredentialType(),
                    pageRepo.getCredentialDetailsSortButton_StatusEffectiveStartDate(),
                    pageRepo.getCredentialDetailsSortButton_StatusEffectiveEndDate(),
                    pageRepo.getCredentialDetailsSortButton_OriginalCredentialStartDate(),
                    pageRepo.getCredentialDetailsSortButton_RecredentialDate(),
                    pageRepo.getCredentialDetailsSortButton_LastUpdatedDate(),
                    pageRepo.getCredentialDetailsSortButton_LastUpdatedUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Credential Details section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Credential Details section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsNPIDetailsSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getNPIDetailsAddRow(),
                    pageRepo.getNPIDetailsShowFilters(),
                    pageRepo.getNPIDetails_Pagination_setLimit_10_Btn(),
                    pageRepo.getNPIDetails_Pagination_setLimit_25_Btn(),
                    pageRepo.getNPIDetails_Pagination_setLimit_50_Btn(),
                    pageRepo.getNPIDetails_Pagination_setLimit_100_Btn(),
                    pageRepo.getNPIDetails_Pagination_goBtn(),
                    pageRepo.getNPIDetails_Pagination_previousBtn(),
                    pageRepo.getNPIDetails_Pagination_nextBtn(),
                    pageRepo.getNPIDetailsSortButton_NationalProviderIdentifier(),
                    pageRepo.getNPIDetailsSortButton_NPIStatus(),
                    pageRepo.getNPIDetailsSortButton_NPISourceTypeCode(),
                    pageRepo.getNPIDetailsSortButton_NPIStartDate(),
                    pageRepo.getNPIDetailsSortButton_NPICancelDate(),
                    pageRepo.getNPIDetailsSortButton_LastUpdatedDate()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("NPI Details section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("NPI Details section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsIdentificationDetailsSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getIdentificationDetailsShowFiltersButton(),
                    pageRepo.getIdentificationDetailsPaginationButton10(),
                    pageRepo.getIdentificationDetailsPaginationButton25(),
                    pageRepo.getIdentificationDetailsPaginationButton50(),
                    pageRepo.getIdentificationDetailsPaginationButton100(),
                    pageRepo.getIdentificationDetailsPaginationButtonGo(),
                    pageRepo.getIdentificationDetailsPaginationButtonPrevious(),
                    pageRepo.getIdentificationDetailsPaginationButtonNext(),
                    pageRepo.getIdentificationDetailsSortButton_IdentificationType(),
                    pageRepo.getIdentificationDetailsSortButton_IdentificationNumber(),
                    pageRepo.getIdentificationDetailsSortButton_IdentificationStatusType(),
                    pageRepo.getIdentificationDetailsSortButton_IdentificationExpiryDate(),
                    pageRepo.getIdentificationDetailsSortButton_EffectiveDate(),
                    pageRepo.getIdentificationDetailsSortButton_CancelDate(),
                    pageRepo.getIdentificationDetailsSortButton_IdentificationIssueLocation(),
                    pageRepo.getIdentificationDetailsSortButton_SourceIdentifierValue(),
                    pageRepo.getIdentificationDetailsSortButton_LastUpdatedDate(),
                    pageRepo.getIdentificationDetailsSortButton_LastUpdatedUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Identification Details section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Identification Details section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsElectronicCommunicationsSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getElectronicCommunicationsShowFiltersButton(),
                    pageRepo.getElectronicCommunicationsPaginationButton10(),
                    pageRepo.getElectronicCommunicationsPaginationButton25(),
                    pageRepo.getElectronicCommunicationsPaginationButton50(),
                    pageRepo.getElectronicCommunicationsPaginationButton100(),
                    pageRepo.getElectronicCommunicationsPaginationButtonGo(),
                    pageRepo.getElectronicCommunicationsPaginationButtonPrevious(),
                    pageRepo.getElectronicCommunicationsPaginationButtonNext(),
                    pageRepo.getElectronicCommunicationsSortButton_CommunicationType(),
                    pageRepo.getElectronicCommunicationsSortButton_CommunicationStatus(),
                    pageRepo.getElectronicCommunicationsSortButton_EmailWebAddress(),
                    pageRepo.getElectronicCommunicationsSortButton_EffectiveDate(),
                    pageRepo.getElectronicCommunicationsSortButton_CancelDate(),
                    pageRepo.getElectronicCommunicationsSortButton_LastUpdateDate(),
                    pageRepo.getElectronicCommunicationsSortButton_LastUpdateUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Electronic Communications section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Electronic Communications section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsAlternateIdentifiersSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getAlternateIdentifiersAddRow(),
                    pageRepo.getAlternateIdentifiersShowFilters(),
                    pageRepo.getAlternateId_Pagination_setLimit_10_Btn(),
                    pageRepo.getAlternateId_Pagination_setLimit_25_Btn(),
                    pageRepo.getAlternateId_Pagination_setLimit_50_Btn(),
                    pageRepo.getAlternateId_Pagination_setLimit_100_Btn(),
                    pageRepo.getAlternateId_Pagination_goBtn(),
                    pageRepo.getAlternateId_Pagination_previousBtn(),
                    pageRepo.getAlternateId_Pagination_nextBtn(),
                    pageRepo.getAltIdHco_IdentifierType_sortBtn(),
                    pageRepo.getAltIdHco_IdentifierValue_sortBtn(),
                    pageRepo.getAltIdHco_effDate_sortBtn(),
                    pageRepo.getAltIdHco_cancelDate_sortBtn(),
                    pageRepo.getAltIdHco_cancelReason_sortBtn(),
                    pageRepo.getAltIdHco_unCollapse_sortBtn(),
                    pageRepo.getAltIdHco_lastUpdateDate_sortBtn(),
                    pageRepo.getAltIdHco_lastUpdateUser_sortBtn()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Alternate Identifiers section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Alternate Identifiers section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsNiceAlternateIdentifiersSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getNICEAlternateIdentifiersAddRow(),
                    pageRepo.getNICEAlternateIdentifierShowFilters(),
                    pageRepo.getNiceAltId_Pagination_setLimit10Btn(),
                    pageRepo.getNiceAltId_Pagination_setLimit25Btn(),
                    pageRepo.getNiceAltId_Pagination_setLimit50Btn(),
                    pageRepo.getNiceAltId_Pagination_setLimit100Btn(),
                    pageRepo.getNiceAltId_Pagination_goBtn(),
                    pageRepo.getNiceAltId_Pagination_PrevBtn(),
                    pageRepo.getNiceAltId_Pagination_nextBtn(),
                    pageRepo.getNiceAltId_HCO_sortBtn_GroupId(),
                    pageRepo.getNiceAltId_HCO_sortBtn_FacilityId(),
                    pageRepo.getNiceAltId_HCO_sortBtn_GroupType(),
                    pageRepo.getNiceAltId_HCO_sortBtn_GroupName(),
                    pageRepo.getNiceAltId_HCO_sortBtn_FacilityName(),
                    pageRepo.getNiceAltId_HCO_sortBtn_EffectiveDate(),
                    pageRepo.getNiceAltId_HCO_sortBtn_CancelDate(),
                    pageRepo.getNiceAltId_HCO_sortBtn_CancelReason(),
                    pageRepo.getNiceAltId_HCO_sortBtn_LastUpdateDate(),
                    pageRepo.getNiceAltId_HCO_sortBtn_LastUpdateUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Nice Alternate Identifiers section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Nice Alternate Identifiers section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsTinsUsedSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getTinsUsedShowFiltersButton(),
                    pageRepo.getTinsUsedPaginationButton10(),
                    pageRepo.getTinsUsedPaginationButton25(),
                    pageRepo.getTinsUsedPaginationButton50(),
                    pageRepo.getTinsUsedPaginationButton100(),
                    pageRepo.getTinsUsedPaginationButtonGo(),
                    pageRepo.getTinsUsedPaginationButtonPrevious(),
                    pageRepo.getTinsUsedPaginationButtonNext(),
                    pageRepo.getTinsUsedSortButton_TinURL(),
                    pageRepo.getTinsUsedSortButton_TinType(),
                    pageRepo.getTinsUsedSortButton_EffectiveDate(),
                    pageRepo.getTinsUsedSortButton_CancelDate(),
                    pageRepo.getTinsUsedSortButton_SPRelationShipKey()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("TINs Used section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("TINs Used section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsTinsOwnedSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getTinsOwnedShowFiltersButton(),
                    pageRepo.getTinsOwnedPaginationButton10(),
                    pageRepo.getTinsOwnedPaginationButton25(),
                    pageRepo.getTinsOwnedPaginationButton50(),
                    pageRepo.getTinsOwnedPaginationButton100(),
                    pageRepo.getTinsOwnedPaginationButtonGo(),
                    pageRepo.getTinsOwnedPaginationButtonPrevious(),
                    pageRepo.getTinsOwnedPaginationButtonNext(),
                    pageRepo.getTinsOwnedSortButton_TinURL(),
                    pageRepo.getTinsOwnedSortButton_TinType(),
                    pageRepo.getTinsOwnedSortButton_EffectiveDate(),
                    pageRepo.getTinsOwnedSortButton_CancelDate()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("TINs Owned section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("TINs Owned section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsProcessExceptionSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getProcessExceptionShowFiltersButton(),
                    pageRepo.getProcessExceptionPaginationButton10(),
                    pageRepo.getProcessExceptionPaginationButton25(),
                    pageRepo.getProcessExceptionPaginationButton50(),
                    pageRepo.getProcessExceptionPaginationButton100(),
                    pageRepo.getProcessExceptionPaginationButtonGo(),
                    pageRepo.getProcessExceptionPaginationButtonPrevious(),
                    pageRepo.getProcessExceptionPaginationButtonNext(),
                    pageRepo.getProcessExceptionSortButton_ProcessExceptionCode(),
                    pageRepo.getProcessExceptionSortButton_ProcessExceptionCodeDescription(),
                    pageRepo.getProcessExceptionSortButton_ProcessExceptionEffectiveDate(),
                    pageRepo.getProcessExceptionSortButton_ProcessExceptionCancelDate(),
                    pageRepo.getProcessExceptionSortButton_LastUpdateDate()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Process Exception section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Process Exception section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsSanctionDataSectionElements(){
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getSanctionDataShowFiltersButton(),
                    pageRepo.getSanctionDataPaginationButton10(),
                    pageRepo.getSanctionDataPaginationButton25(),
                    pageRepo.getSanctionDataPaginationButton50(),
                    pageRepo.getSanctionDataPaginationButton100(),
                    pageRepo.getSanctionDataPaginationButtonGo(),
                    pageRepo.getSanctionDataPaginationButtonPrevious(),
                    pageRepo.getSanctionDataPaginationButtonNext(),
                    pageRepo.getSanctionDataSortButton_SanctionIdentifier(),
                    pageRepo.getSanctionDataSortButton_SanctionBoardCode(),
                    pageRepo.getSanctionDataSortButton_SanctionBoardDescription(),
                    pageRepo.getSanctionDataSortButton_SanctionStatus(),
                    pageRepo.getSanctionDataSortButton_SanctionDescription(),
                    pageRepo.getSanctionDataSortButton_SanctionStateProvinceCode(),
                    pageRepo.getSanctionDataSortButton_SanctionSourceCode(),
                    pageRepo.getSanctionDataSortButton_SanctionSourceDescription(),
                    pageRepo.getSanctionDataSortButton_SanctionEffectiveDate(),
                    pageRepo.getSanctionDataSortButton_EndOfLicenseIndicator(),
                    pageRepo.getSanctionDataSortButton_SanctionEnteredDate(),
                    pageRepo.getSanctionDataSortButton_EndSanctionDate(),
                    pageRepo.getSanctionDataSortButton_SanctionFineAmount(),
                    pageRepo.getSanctionDataSortButton_SanctionReasonText(),
                    pageRepo.getSanctionDataSortButton_SanctionConditionText(),
                    pageRepo.getSanctionDataSortButton_SanctionLastUpdatedDate(),
                    pageRepo.getSanctionDataSortButton_LastUpdatedDate()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Sanction Data section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Sanction Data section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static  void sortColumn_Validate_HcoSummary_altId(String sortedColumn,String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        String sortListXpath = null;
        if (sortedColumn.equalsIgnoreCase("Identifier Type"))
            sortListXpath = pageRepo.getAltId_id_type_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Identifier Value"))
            sortListXpath = pageRepo.getAltId_id_val_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Cancel Reason"))
            sortListXpath = pageRepo.getAltId_cancelReason_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortListXpath = pageRepo.getAltId_cancelDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortListXpath = pageRepo.getAltId_effDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("unCollapse"))
            sortListXpath = pageRepo.getAltId_unCollapse_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Last Update Date"))
            sortListXpath = pageRepo.getAltId_lastUpdateDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Last Update User"))
            sortListXpath = pageRepo.getAltId_lastUpdateUser_listXpath();
        else
            Assertions.fail("Invalid Column!This column doesn't exists...");

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));


        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    public static void sortColumn_HcoSummary_altId(String clickType,String sortColumn)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement sortBtn=null;
        if(sortColumn.equalsIgnoreCase("Identifier Type"))
            sortBtn=pageRepo.getAltIdHco_IdentifierType_sortBtn();
        else if(sortColumn.equalsIgnoreCase("Identifier Value"))
            sortBtn=pageRepo.getAltIdHco_IdentifierValue_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn=pageRepo.getAltIdHco_effDate_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn=pageRepo.getAltIdHco_cancelDate_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Cancel Reason"))
            sortBtn=pageRepo.getAltIdHco_cancelReason_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Uncollapse"))
            sortBtn=pageRepo.getAltIdHco_unCollapse_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Last Update Date"))
            sortBtn=pageRepo.getAltIdHco_lastUpdateDate_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Last Update User"))
            sortBtn=pageRepo.getAltIdHco_lastUpdateUser_sortBtn() ;
        else
            Assertions.fail("No Such Column Exists");
        waitUntilClickable(driver,sortBtn,20);
        if(clickType.equalsIgnoreCase("single click")||clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if(clickType.equalsIgnoreCase("double click")||clickType.equalsIgnoreCase("double clicks"))
        {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void desc_sortColumn_HcoSummary_altId(String sortColumn)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement sortBtn=null;
        Actions a = new Actions(driver);
        if(sortColumn.equalsIgnoreCase("Identifier Type"))
            sortBtn=pageRepo.getAltIdHco_IdentifierType_sortBtn();
        else if(sortColumn.equalsIgnoreCase("Identifier Value"))
            sortBtn=pageRepo.getAltIdHco_IdentifierValue_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn=pageRepo.getAltIdHco_effDate_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn=pageRepo.getAltIdHco_cancelDate_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Cancel Reason"))
            sortBtn=pageRepo.getAltIdHco_cancelReason_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Uncollapse"))
            sortBtn=pageRepo.getAltIdHco_unCollapse_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Last Update Date"))
            sortBtn=pageRepo.getAltIdHco_lastUpdateDate_sortBtn() ;
        else if(sortColumn.equalsIgnoreCase("Last Update User"))
            sortBtn=pageRepo.getAltIdHco_lastUpdateUser_sortBtn() ;
        else
            Assertions.fail("No Such Column Exists");
        waitUntilClickable(driver,sortBtn,20);
        a.doubleClick(sortBtn).perform();
    }
    public static  void setRecordLimitHCOSummaryAltIdSection(String size)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if(size.equals("100"))
            sizeBtn=pageRepo.getAlternateId_Pagination_setLimit_100_Btn();
        else if(size.equals("50"))
            sizeBtn=pageRepo.getAlternateId_Pagination_setLimit_50_Btn();
        else if(size.equals("25"))
            sizeBtn=pageRepo.getAlternateId_Pagination_setLimit_25_Btn();
        else
            sizeBtn=pageRepo.getAlternateId_Pagination_setLimit_10_Btn();
        waitUntilClickable(driver,sizeBtn,20);
        sizeBtn.click();
    }
    public static void Alternate_Identifier_Section() {
        try{
            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            if(pageRepo.getAlternateIdentifiersShowFilters().isDisplayed()
                    && pageRepo.getAlternateIdentifiersAddRow().isDisplayed()){
                System.out.println("In Alternate Identifier section all buttons are present");
                ExtentCucumberAdapter.addTestStepLog("In Alternate Identifier section all buttons are present");
            }

        }
        catch (Exception e) {
            System.out.println("In Alternate Identifier section all buttons are not present");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Alternate Identifier section all buttons are not present");
            e.printStackTrace();
        }
    }
    public static void editRecordInAltNameDetailsforValue(String nameUsageTp,String orgName)
    {

        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> nameUsageTypeList;
        List<WebElement> orgNameList;
        WebElement setPageLimit100Btn = pageRepo.getAltNameDetailsPageLimit_100_Btn();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            nameUsageTypeList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsNameUsageType_listXpath()));
            orgNameList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsOrgName_listXpath()));
            listSize=orgNameList.size();
            for (int i = 0; i < listSize ; i++) {
                if (nameUsageTypeList.get(i).getText().equalsIgnoreCase(nameUsageTp) && orgNameList.get(i).getText().equalsIgnoreCase(orgName))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getAltNameDetails_nextPageBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getAltNameDetail_Pagination_NoNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed())
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }

            }
        }
        List<WebElement> editList = pageRepo.getAltNameDetails_Hco_editBtnList();
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }

    public static void editRecordInAlternateIdentifier_for_any_active_Value()
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> altTpList;
        List<WebElement> altIdList;
        List<String> altIds=testDataList.get("Alternate Ids");
        List<String> altIdTps=testDataList.get("Alternate Id Types");

        int randIndex=randomInt.apply(0,altIds.size()-1);

        String editAltId=altIds.get(randIndex);
        String editAltTp=switch(altIdTps.get(randIndex)){
            case "1000000"->"MPIN";
            case "1000004"->"PULSE PROV CODE";
            case "1000005"->"PULSE PROV ID";
            default->Assertions.fail("Wrong Alternate Id Type Found"+altIdTps.get(randIndex));
        };
        System.out.println(editAltId);
        System.out.println(editAltTp);
        testData.put("Edited Alternate Id Value",editAltId);
        testData.put("Edited Alternate Id Type",editAltTp);
        WebElement setPageLimit100Btn = pageRepo.getAlternateId_Pagination_setLimit_100_Btn();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            altTpList = driver.findElements(By.xpath(pageRepo.getAltId_id_type_listXpath()));
            altIdList = driver.findElements(By.xpath(pageRepo.getAltId_id_val_listXpath()));
            listSize=altTpList.size();
            for (int i = 0; i < listSize ; i++) {
                if ( altTpList.get(i).getText().equalsIgnoreCase(editAltTp) &&
                     altIdList.get(i).getText().equalsIgnoreCase(editAltId))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getAlternateId_Pagination_nextBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getAltId_Pagination_noNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    //TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getEdit_AltenateId_editBtn_List();
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();
    }

    public static void  editRecordInNameDetailsfor_OrgName_Value()
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> orgNameList;
        WebElement setPageLimit100Btn = pageRepo.getNameDetails_setPageLimit_10_btn();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            orgNameList = driver.findElements(By.xpath(pageRepo.getNameDetailsOrganizationName_listXpath()));
            listSize=orgNameList.size();
            for (int i = 0; i < listSize ; i++) {
                if ( orgNameList.get(i).getText().equalsIgnoreCase(testData.get("org_name")))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getNameDetails_nextBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getNameDetails_Pagination_noNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getNameDetails_HCO_Edit_btnList();
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }
    public static void editRecordInNameDetailsforValue(String nameUsageTp,String orgName)
    {

        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> nameUsageTypeList;
        List<WebElement> orgNameList;
        WebElement setPageLimit100Btn = pageRepo.getNameDetails_setPageLimit_10_btn();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            nameUsageTypeList = driver.findElements(By.xpath(pageRepo.getNameDetailsNameUsageType_listXpath()));
            orgNameList = driver.findElements(By.xpath(pageRepo.getNameDetailsOrganizationName_listXpath()));
            listSize=orgNameList.size();
            for (int i = 0; i < listSize ; i++) {
                if (nameUsageTypeList.get(i).getText().equalsIgnoreCase(nameUsageTp) && orgNameList.get(i).getText().equalsIgnoreCase(orgName))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getNameDetails_nextBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getNameDetails_Pagination_noNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getNameDetails_HCO_Edit_btnList();
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }
    public static void expandRecordInTaxonomyDetailsLevel1(String provTpCd,String provTpDesc)
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> provTpCdList;//declare list of records according to flow
        List<WebElement> provTPDesc;
        WebElement setPageLimit100Btn = pageRepo.getTaxonomyDetails_hco_level1_setLimit100Btn() ;//get page limit 100 button
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            provTpCdList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_provTypeCodeList() ));
            provTPDesc = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_provTypeDescList()));
            listSize=provTpCdList.size();
            for (int i = 0; i < listSize ; i++) {
                System.out.println(provTpCd+" : "+provTpCdList.get(i).getText());
                System.out.println(provTpDesc+" : "+provTPDesc.get(i).getText());
                if (provTpCdList.get(i).getText().equalsIgnoreCase(provTpCd) && provTPDesc.get(i).getText().equalsIgnoreCase(provTpDesc))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getTaxonomyDetails_hco_level1_nextPageBtn() ;//get next page button
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level1_noNextPageErrorMsg(); //get no next page error
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> expandList = pageRepo.getTaxonomyDetails_hco_level1_expandBtnList() ;//get edit button list
        WebElement e= expandList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }
    public static void expandRecordInTaxonomyDetailsLevel2(String classificationTpCd,String classificationDesc,String sourceName)
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> classTpCdList;//declare list of records according to flow
        List<WebElement> classDescList;
        List<WebElement> sorceNameList;
        WebElement setPageLimit100Btn = pageRepo.getTaxonomyDetails_hco_level2_setPageLimit_100Btn() ;//get page limit 100 button
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            classTpCdList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level2_classificationTypeCodeList() ));
            classDescList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level2_classificationDescList()));
            sorceNameList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level2_sourceNameList()));
            listSize=classTpCdList.size();
            for (int i = 0; i < listSize ; i++) {
                if (classTpCdList.get(i).getText().equalsIgnoreCase(classificationTpCd)
                        && classDescList.get(i).getText().equalsIgnoreCase(classificationDesc)
                        && sorceNameList.get(i).getText().equalsIgnoreCase(sourceName))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getTaxonomyDetails_hco_level2_nextPageBtn() ;//get next page button
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level2_noNextPage_errorMsg(); //get no next page error
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getTaxonomyDetails_hco_level2_expandBtnList() ;//get edit button list
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }


    public static void editRecordInTaxonomyDetailsLevel2(String classificationTpCd,String classificationDesc,String sourceName)
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> classTpCdList;//declare list of records according to flow
        List<WebElement> classDescList;
        List<WebElement> sorceNameList;
        WebElement setPageLimit100Btn = pageRepo.getTaxonomyDetails_hco_level2_setPageLimit_100Btn() ;//get page limit 100 button
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            classTpCdList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level2_classificationTypeCodeList() ));
            classDescList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level2_classificationDescList()));
            sorceNameList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level2_sourceNameList()));
            listSize=classTpCdList.size();
            for (int i = 0; i < listSize ; i++) {
                if (classTpCdList.get(i).getText().equalsIgnoreCase(classificationTpCd)
                        && classDescList.get(i).getText().equalsIgnoreCase(classificationDesc)
                        && sorceNameList.get(i).getText().equalsIgnoreCase(sourceName))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getTaxonomyDetails_hco_level2_nextPageBtn() ;//get next page button
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level2_noNextPage_errorMsg(); //get no next page error
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getTaxonomyDetails_hco_level2EditBtnList() ;//get edit button list
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }

    public static void editRecordInTaxonomyDetailsLevel3(String specialityTpCd,String specialityDesc,String sourceName)
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> specTpCdList;//declare list of records according to flow
        List<WebElement> specDescList;
        List<WebElement> sorceNameList;
        WebElement setPageLimit100Btn = pageRepo.getTaxonomyDetails_hco_level3_setPageLimit_100Btn() ;//get page limit 100 button
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            specTpCdList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level3_specialityTypeCodeList() ));
            specDescList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level3_specialityDescList()));
            sorceNameList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level3_sourceNameList()));
            listSize=specTpCdList.size();
            for (int i = 0; i < listSize ; i++) {
                if (specTpCdList.get(i).getText().equalsIgnoreCase(specialityTpCd)
                        && specDescList.get(i).getText().equalsIgnoreCase(specialityDesc)
                        && sorceNameList.get(i).getText().equalsIgnoreCase(sourceName))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getTaxonomyDetails_hco_level3_nextPageBtn() ;//get next page button
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level3_noNextPage_errorMsg(); //get no next page error
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getTaxonomyDetails_hco_level3EditBtnList() ;//get edit button list
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }

    public static void editRecordInTaxonomyDetailsLevel1(String provTpCd,String provTpDesc)
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> provTpCdList;//declare list of records according to flow
        List<WebElement> provTPDesc;
        WebElement setPageLimit100Btn = pageRepo.getTaxonomyDetails_hco_level1_setLimit100Btn() ;//get page limit 100 button
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            provTpCdList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_provTypeCodeList() ));
            provTPDesc = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_provTypeDescList()));
            listSize=provTpCdList.size();
            for (int i = 0; i < listSize ; i++) {
                System.out.println(provTpCd+" : "+provTpCdList.get(i).getText());
                System.out.println(provTpDesc+" : "+provTPDesc.get(i).getText());
                if (provTpCdList.get(i).getText().equalsIgnoreCase(provTpCd) && provTPDesc.get(i).getText().equalsIgnoreCase(provTpDesc))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getTaxonomyDetails_hco_level1_nextPageBtn() ;//get next page button
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level1_noNextPageErrorMsg(); //get no next page error
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getTaxonomyDetails_hco_level1EditBtnList() ;//get edit button list
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }

    public static void editRecordInNiceAlternateIdentifier(String grpId,String facId)
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> grpIdList;//declare list of records according to flow
        List<WebElement> facIdList;
        WebElement setPageLimit100Btn = pageRepo.getNiceAltId_Pagination_setLimit100Btn();//get page limit 100 button
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            grpIdList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_GrpId_List_Xpath()));
            facIdList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_FacId_List_Xpath()));
            listSize=grpIdList.size();
            for (int i = 0; i < listSize ; i++) {
                if (grpIdList.get(i).getText().equalsIgnoreCase(grpId) && facIdList.get(i).getText().equalsIgnoreCase(facId))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getNiceAltId_Pagination_nextBtn() ;//get next page button
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getNiceAltId_noNextPage_errorMsg(); //get no next page error
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e)
                {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getNiceAltId_HCO_editBtnList() ;//get edit button list
        WebElement e= editList.get(index);
        waitUntilClickable(driver,e,20);
        e.click();

    }


    public static void editRecordInAlternateIdentifier(String identifier_type, String identifier_value)
    {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> altidTypeList;
        List<WebElement> altIdValueList;
        //WebElement setPageLimit100Btn = pageRepo.getAlternateId_Pagination_setLimit_100_Btn();
        //waitUntilClickable(driver,setPageLimit100Btn,20);
        //setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            altidTypeList = driver.findElements(By.xpath(pageRepo.getAltId_id_type_listXpath()));
            altIdValueList = driver.findElements(By.xpath(pageRepo.getAltId_id_val_listXpath()));
            listSize=altIdValueList.size();
            for (int i = 0; i < listSize ; i++) {
                if (altidTypeList.get(i).getText().equalsIgnoreCase(identifier_type) && altIdValueList.get(i).getText().equalsIgnoreCase(identifier_value))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getAlternateId_Pagination_nextBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getAltId_Pagination_noNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {TakeUIScreenshot.capture(driver);}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getEdit_AltenateId_editBtn_List();
        for(int i=0;i<listSize;i++)
        {
            if(i==index)
            {
                WebElement e= editList.get(i);
                waitUntilClickable(driver,e,20);
                e.click();
            }
        }
    }
    public static void enterOrgName_HCO_altnameDetails_editSection(String orgName)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement orgNameText = pageRepo.getAltNameDetailsHCO_Edit_orgNameInput();
        orgNameText.clear();
        orgNameText.sendKeys(orgName);
    }
    public static void selectCancelDate_HCO_altnameDetails_editSection(String effDt)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement datePickerBtn = pageRepo.getAltNameDetailsHCO_Edit_datePickerBtn_cancDate();
        waitUntilClickable(driver,datePickerBtn,20);
        datePickerBtn.click();
        DatePicker.setDateByWidget(effDt);
    }
    public static void selectsEffDate_HCO_altnameDetails_editSection(String effDt)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement datePickerBtn = pageRepo.getAltNameDetailsHCO_Edit_datePickerBtn_effDate();
        waitUntilClickable(driver,datePickerBtn,20);
        datePickerBtn.click();
        DatePicker.setDateByWidget(effDt);
    }
    public static void enterEffDate_HCO_altnameDetails_editSection(String effDate)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement orgNameText = pageRepo.getAltNameDetailsHCO_Edit_effDateInput();
        orgNameText.clear();
        orgNameText.sendKeys(effDate);
    }
    public static void enterCancelDate_HCO_altnameDetails_editSection(String canDate)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement orgNameText = pageRepo.getAltNameDetailsHCO_Edit_cancDateInput();
        orgNameText.clear();
        orgNameText.sendKeys(canDate);
    }
    public  static void  enterOrgName_HCO_nameDetails_editSection(String orgName)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement orgNameText = pageRepo.getEditNameDetails_OrgName_InputText();
        //waitUntilClickable(driver,effdateInp,10);
        orgNameText.clear();
        orgNameText.sendKeys(orgName);
    }

    public static  void enterEffDate_altId_editSection(String effDate)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement effdateInp = pageRepo.getEdit_AltenateId_effDateInput();
        //waitUntilClickable(driver,effdateInp,10);
        effdateInp.clear();
        effdateInp.sendKeys(effDate);
    }

    public static void  click_Save_in_NameDetails_Edit_Section()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getEdit_hco_nameDetails_saveBtn();
        waitUntilClickable(driver,saveBtn,20);
        saveBtn.click();
    }

    public static void click_Save_in_altNameDetails_Edit_Section()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getAltNameDetailsHco_Edit_saveBtn();
        waitUntilClickable(driver,saveBtn,20);
        saveBtn.click();
    }

    public static void click_Save_in_Alternate_Identifier_Edit_Section()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getEdit_AltenateId_saveBtn();
        waitUntilClickable(driver,saveBtn,20);
        saveBtn.click();
    }

    public static void click_button_in_HCO_Summary_UnCollapseY_popUp(String button)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement btn=null;
        if(button.equalsIgnoreCase("yes"))
            btn= pageRepo.getAltIdUpdate_Uncollapse_Y_Confirm_yesBtn();
        else if(button.equalsIgnoreCase("no"))
            btn= pageRepo.getAltIdUpdate_Uncollapse_Y_Confirm_noBtn();
        else if(button.equalsIgnoreCase("close"))
            btn= pageRepo.getAltIdUpdate_Uncollapse_Y_Confirm_closeBtn();
        else
            Assertions.fail("Invalid Button! This button doesn't exist's..");
        waitUntilClickable(driver,btn,20);
        btn.click();
    }
    public static void click_Save_in_Nice_Alternate_Identifier_Edit_Section()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getNiceAltId_HCO_editSaveBtn();
        waitUntilClickable(driver,saveBtn,20);
        saveBtn.click();
    }
    public static void click_Save_in_TaxonomyDetails_Edit_Section_Level2()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getTaxonomyDetails_hco_level2Edit_saveBtn();
        waitUntilClickable(driver,saveBtn,20);
        saveBtn.click();
    }
    public static void click_Save_in_TaxonomyDetails_Edit_Section_Level3()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getTaxonomyDetails_hco_level3Edit_saveBtn();
        waitUntilClickable(driver,saveBtn,20);
        saveBtn.click();
    }
    public static void click_Save_in_TaxonomyDetails_Edit_Section_LevelN(int n)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement saveBtn =null;
        try{
            if(n==1) saveBtn = pageRepo.getTaxonomyDetails_hco_level1Edit_saveBtn();
            else if(n==2) saveBtn = pageRepo.getTaxonomyDetails_hco_level2Edit_saveBtn();
            else if(n==3) saveBtn = pageRepo.getTaxonomyDetails_hco_level3Edit_saveBtn();
            else Assertions.fail("Invalid Level Selected!...this level doesnt exist choose from 1,2 & 3");

            waitUntilClickable(driver,saveBtn,20);
            saveBtn.click();}
        catch(Exception e)
        {
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Unable to click save button in taxonomy details ,level "+n);
            e.printStackTrace();
        }
    }
    public static void click_Save_in_TaxonomyDetails_Edit_Section_Level1()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getTaxonomyDetails_hco_level1Edit_saveBtn();
        waitUntilClickable(driver,saveBtn,20);
        saveBtn.click();
    }

    public static void click_Submit_in_HCO_Summary()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement subBtn=pageRepo.getSubmit();
        waitUntilClickable(driver,subBtn,20);
        subBtn.click();
    }

    public static void selectUnCollapse_altId_unCollapseSection(String unCollapse)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement unCollapsBtn = pageRepo.getEdit_AltenateId_Uncolapse_dropDownBtn();
        waitUntilClickable(driver,unCollapsBtn,20);
        unCollapsBtn.click();
        List<WebElement> unCollapseOptions = pageRepo.getEdit_AlternateId_UnColapse_optionList();
        for(WebElement w:unCollapseOptions)
        {
            System.out.println(w.getText());
            if(w.getText().equalsIgnoreCase(unCollapse))
            { w.click();
                break;}
        }
    }
    public static  void enterCancelDate_altId_editSection(String cancelDate)
    {
        System.out.println(cancelDate);
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = pageRepo.getEdit_AltenateId_cancleDateInput();
        //waitUntilClickable(driver,canceldateInp,10);
        canceldateInp.clear();
        canceldateInp.sendKeys(cancelDate);
    }

    public static  void enterEffDate_TaxonomyDetails_editSectionLevel1(String effDate)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = pageRepo.getTaxonomyDetails_hco_level1Edit_effDateInput();
        canceldateInp.clear();
        canceldateInp.sendKeys(effDate);
    }
    public static  void enterEffDate_TaxonomyDetails_editSectionLevel2(String effDate)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = pageRepo.getTaxonomyDetails_hco_level2Edit_effDateInput();
        canceldateInp.clear();
        canceldateInp.sendKeys(effDate);
    }
    public static  void enterEffDate_TaxonomyDetails_editSectionLevel3(String effDate)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = pageRepo.getTaxonomyDetails_hco_level3Edit_effDateInput();
        canceldateInp.clear();
        canceldateInp.sendKeys(effDate);
    }

    public static  void enterEffDate_TaxonomyDetails_editSectionLevelN(String effDate,int n)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement effdateInp=null;
        if(n==1) effdateInp = pageRepo.getTaxonomyDetails_hco_level1Edit_effDateInput();
        else if(n==2) effdateInp = pageRepo.getTaxonomyDetails_hco_level2Edit_effDateInput();
        else if(n==3) effdateInp = pageRepo.getTaxonomyDetails_hco_level3Edit_effDateInput();
        else Assertions.fail("This Level doesn't exist!...Existing Levels 1,2 and 3");
        effdateInp.clear();
        effdateInp.sendKeys(effDate);
    }
    public static  void enterCancelDate_TaxonomyDetails_editSectionLevelN(String cancDt,int n)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = null;
        if(n==1) canceldateInp = pageRepo.getTaxonomyDetails_hco_level1Edit_cancleDateInput();
        else if(n==2) canceldateInp = pageRepo.getTaxonomyDetails_hco_level2Edit_cancleDateInput();
        else if(n==3) canceldateInp = pageRepo.getTaxonomyDetails_hco_level3Edit_cancleDateInput();
        else Assertions.fail("This Level doesn't exist!...Existing Levels 1,2 and 3");
        canceldateInp.clear();
        canceldateInp.sendKeys(cancDt);
    }


    public static  void enterCancelDate_TaxonomyDetails_editSectionLevel1(String cancDt)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = pageRepo.getTaxonomyDetails_hco_level1Edit_cancleDateInput();
        canceldateInp.clear();
        canceldateInp.sendKeys(cancDt);
    }
    public static  void enterCancelDate_TaxonomyDetails_editSectionLevel2(String cancDt)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = pageRepo.getTaxonomyDetails_hco_level2Edit_cancleDateInput();
        canceldateInp.clear();
        canceldateInp.sendKeys(cancDt);
    }
    public static  void enterCancelDate_TaxonomyDetails_editSectionLevel3(String cancDt)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = pageRepo.getTaxonomyDetails_hco_level3Edit_cancleDateInput();
        canceldateInp.clear();
        canceldateInp.sendKeys(cancDt);
    }

    public static void enterCancelDate_niceAltId_editSection(String cancelDate)
    {
        //System.out.println(cancelDate);
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement canceldateInp = pageRepo.getNiceAltId_HCO_editCancleDtInput();
        canceldateInp.clear();
        canceldateInp.sendKeys(cancelDate);
    }

    public static void AddRecordInAlternateIdentifier(String identifier_type, String identifier_value, String effective_date) {
        try{
            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            if(pageRepo.getAlternateIdentifiersAddRow().isDisplayed()){
                //clicking on add row
                pageRepo.getAlternateIdentifiersAddRow().click();
                Thread.sleep(5000);

                //Adding records
                pageRepo.getAlternateIdentifiersIdentifierType().click();
                List<WebElement> IdentifierTypeList = pageRepo.getAlternateIdentifiersIdentifierTypeList();
                for (WebElement webElement : IdentifierTypeList) {
                    if (webElement.getText().equalsIgnoreCase(identifier_type)) {
                        waitUntilClickable(driver,webElement,30);
                        jsClick(driver,webElement);
                        break;
                    }
                }

                pageRepo.getAlternateIdentifiersIdentifierValue().sendKeys(identifier_value);
                pageRepo.getAlternateIdentifiersEffectiveDate().sendKeys(effective_date);
                pageRepo.getAlternateIdentifiersSave().click();
            }

        }
        catch (Exception e) {
            System.out.println("In Alternate Identifier section Creation went wrong");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Alternate Identifier section Creation went wrong");
            e.printStackTrace();
        }
    }
    public static void  selectCancReason_altId_cancelReasonSection(String cancelReason)
    {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement cancReasonBtn = pageRepo.getEdit_AltenateId_CancelReason_dropDownBtn();
        waitUntilClickable(driver, cancReasonBtn, 20);
        cancReasonBtn.click();
        List<WebElement> cancReasonOptions = pageRepo.getEdit_AlternateId_CancelReason_optionList();
        for (WebElement w : cancReasonOptions) {
            System.out.println(w.getText());
            if (w.getText().equalsIgnoreCase(cancelReason)) {
                w.click();
                break;
            }
        }
    }

    public static void Name_Details_Section() {

        try{
            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            if(pageRepo.getNameDetailsShowFilters().isDisplayed() && pageRepo.getNameDetailsAddRow().isDisplayed())
            {
                System.out.println("In Name Details section all buttons are present");
                ExtentCucumberAdapter.addTestStepLog("In Name Details section all buttons are present");
            }

        }
        catch (Exception e) {
            System.out.println("In Name Details section all buttons are not present");
            e.printStackTrace();
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Name Details section all buttons are not present");

        }
    }

//    public static void AddRecordInNameDetails(String name_usage_Type, String organization_name, String effective_date) {
//        try {
//            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
//            if (pageRepo.getNameDetailsAddRow().isDisplayed()) {
//                // Click on add row
//                pageRepo.getNameDetailsAddRow().click();
//
//                // Wait until the Name Usage dropdown is visible
//                WebElement NameUsage = pageRepo.getNameUsageType();
//                waitUntilVisible(driver, NameUsage, 20);
//
//                Select NameUsageType = new Select(NameUsage);
//                NameUsageType.selectByVisibleText(name_usage_Type);
//
//                pageRepo.getNameDetailsOrganizationName().sendKeys(organization_name);
//                pageRepo.getNameDetailsEffectiveDate().sendKeys(effective_date);
//                pageRepo.getNameDetailsSave().click();
//            }
//        } catch (Exception e) {
//            System.out.println("In Name Details section Creation went wrong");
//            TakeUIScreenshot.capture(driver);
//            Assertions.fail("In Name Details section Creation went wrong");
//            e.printStackTrace();
//        }
//    }
    public static void AddRecordInNameDetails(String name_usage_Type, String organization_name, String effective_date)
    {
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            if (pageRepo.getNameDetailsAddRow().isDisplayed()) {
                //clicking on add row
                pageRepo.getNameDetailsAddRow().click();
                Thread.sleep(5000);
                //Adding records
                WebElement NameUsage = pageRepo.getNameUsageType();

                Select NameUsageType=new Select(NameUsage);
                NameUsageType.selectByVisibleText(name_usage_Type);

//                if (name_usage_Type.equalsIgnoreCase("Legal"))
//                    pageRepo.getLegalOption().click();

                pageRepo.getNameDetailsOrganizationName().sendKeys(organization_name);
                pageRepo.getNameDetailsEffectiveDate().sendKeys(effective_date);
                pageRepo.getNameDetailsSave().click();

            }

        } catch (Exception e) {
            System.out.println("In Name Details section Creation went wrong");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Name Details section Creation went wrong");
            e.printStackTrace();
        }
    }

    public static void Alternate_Name_Details_Section() {

        try{
            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            if(pageRepo.getAlternateNameDetailsShowFilters().isDisplayed() && pageRepo.getAlternateNameDetailsAddRow().isDisplayed()){
                System.out.println("In Alternate Name Details section all buttons are present");
                ExtentCucumberAdapter.addTestStepLog("In Alternate Name Details section all buttons are present");
            }

        }
        catch (Exception e) {
            System.out.println("In Alternate Name Details section all buttons are not present");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Alternate Name Details section all buttons are not present");
            e.printStackTrace();
        }
    }

    public static void NPI_Details_Section() {

        try{
            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            if(!isProd)
            {
                Assertions.assertTrue(pageRepo.getNPIDetailsAddRow().isDisplayed(),"Add Row Button Didn't appeared");
            }
            if(pageRepo.getNPIDetailsShowFilters().isDisplayed() ){
                System.out.println("In NPI Details section all buttons are present");
                ExtentCucumberAdapter.addTestStepLog("In NPI Details section all buttons are present");
            }

        }
        catch (Exception e) {
            System.out.println("In NPI Details section all buttons are not present");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In NPI Details section all buttons are not present");
            e.printStackTrace();
        }
    }

    public static void NICE_Alternate_Identifiers_Section() {

        try{
            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            if(!isProd)
            {
                Assertions.assertTrue(pageRepo.getNICEAlternateIdentifiersAddRow().isDisplayed(),"Add Row Button Didn't appeared");
            }

            if(pageRepo.getNICEAlternateIdentifierShowFilters().isDisplayed() ){
                System.out.println("In NICE Alternate Identifiers section all buttons are present");
                ExtentCucumberAdapter.addTestStepLog("In NICE Alternate Identifiers section all buttons are present");
            }

        }
        catch (Exception e) {
            System.out.println("In NICE Alternate Identifiers section all buttons are not present");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In NICE Alternate Identifiers section all buttons are not present");
            e.printStackTrace();
        }
    }

    public static void AddRecordInAlternateNameDetails(String name_usage_Type, String organization_name, String effective_date)
    {
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            if (pageRepo.getAlternateNameDetailsAddRow().isDisplayed()) {
                //clicking on add row
                Thread.sleep(5000);
                WebElement addBtn=pageRepo.getAlternateNameDetailsAddRow();
                waitUntilClickable(driver,addBtn,20);


                addBtn.click();
                //Adding records
                WebElement NameUsage = pageRepo.getNameUsageType();

                Select NameUsageType=new Select(NameUsage);
                NameUsageType.selectByVisibleText(name_usage_Type);


                pageRepo.getAlternateNameDetailsOrganizationName().sendKeys(organization_name);
                pageRepo.getAlternateNameDetailsEffectiveDate().sendKeys(effective_date);
                pageRepo.getAlternateNameDetailsSave().click();

            }

        } catch (Exception e) {
            System.out.println("In Alternate Name Details section Creation went wrong");
            e.printStackTrace();
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Alternate Name Details section Creation went wrong");

        }
    }

    public static void AddRecordInNPIDetails(String NPI, String effective_date)
    {
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            if (pageRepo.getNPIDetailsAddRow().isDisplayed()) {
                //clicking on add row
                pageRepo.getNPIDetailsAddRow().click();
                Thread.sleep(2000);

                //Adding records
                pageRepo.getNPIDetailsOrganizationName().sendKeys(NPI);

                pageRepo.getNPIDetailsEffectiveDate().sendKeys(effective_date);
                pageRepo.getNPIDetailsSave().click();

            }

        } catch (Exception e) {
            System.out.println("In NPI Details section Creation went wrong");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In NPI Details section Creation went wrong");
            e.printStackTrace();
        }
    }

    public static void AddRecordInNICEAlternateIdentifiers(String group_id, String facility_id,String group_type, String group_name, String facility_name,String effective_date)
    {
        try {
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            if (pageRepo.getNICEAlternateIdentifiersAddRow().isDisplayed()) {
                //clicking on add row
                pageRepo.getNICEAlternateIdentifiersAddRow().click();
                Thread.sleep(2000);

                //Adding records
                pageRepo.getNICEGroupID().sendKeys(group_id);
                pageRepo.getNICEFacilityID().sendKeys(facility_id);

                WebElement niceGroupTypeDropdown = pageRepo.getNICEGroupType();
                Assertions.assertNotNull(niceGroupTypeDropdown, "Nice Group type dropdown should not be null");
                niceGroupTypeDropdown.click();

                List<WebElement> niceGroupTypeList = pageRepo.getNICEGroupTypeList();
                Assertions.assertNotNull(niceGroupTypeList, "Nice Group type list should not be null");
                for (WebElement webElement : niceGroupTypeList) {
                    if (webElement.getText().equalsIgnoreCase(group_type)) {
                        waitUntilClickable(driver, webElement, 30);
                        JS_Executor.jsClick(driver, webElement);
                        break;
                    }
                }

                pageRepo.getNICEGroupName().sendKeys(group_name);
                pageRepo.getNICEFacilityName().sendKeys(facility_name);


                pageRepo.getNICEEffectiveDate().sendKeys(effective_date);
                pageRepo.getNICESave().click();

            }

        } catch (Exception e) {
            System.out.println("In NICE Alternate Identifier section Creation went wrong");
            e.printStackTrace();
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In NICE Alternate Identifier section Creation went wrong");

        }
    }
    public static void popUp_Text_and_Heading_Validation_HCO_Summary_UnCollapseY_popUp(String popUpText)
    {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        try {
            WebElement actualPopUpHeading = pageRepo.getAltIdUpdate_Uncollapse_Y_Confirm_Warning_popupHeading();
            WebElement actualPopUpText = pageRepo.getAltIdUpdate_Uncollapse_Y_Confirm_Warning_popupMsg();
            waitUntilVisible(driver, actualPopUpText, 20);
            waitUntilVisible(driver, actualPopUpHeading, 20);
            String actualPopUpTextMsg;

            if(actualPopUpText.isDisplayed()){
                actualPopUpTextMsg = actualPopUpText.getText();
                Assertions.assertEquals(popUpText, actualPopUpTextMsg);
            }

        } catch (Exception e) {
            System.out.println("Pop-Up is not appeared or pop-up message not matched");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Pop-Up is not appeared or pop-up message not matched");
            e.printStackTrace();
        }
    }
    public static void successPopUpTextValidation_HCO_Summary(String popUpText)
    {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        try {
            WebElement actualPopUpText = pageRepo.getPopupText();
            waitUntilVisible(driver, actualPopUpText, 20);
            String actualPopUpTextMsg;

            if(actualPopUpText.isDisplayed()){
                actualPopUpTextMsg = actualPopUpText.getText();
                Assertions.assertEquals(popUpText, actualPopUpTextMsg);
            }

        } catch (Exception e) {
            System.out.println("Pop-Up is not appeared or text also not matched");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Pop-Up is not appeared or text also not matched");
            e.printStackTrace();
        }
    }

    public static void BeforeDeletePopUpInHcoPage(String header){
        try{
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            if(Objects.equals(pageRepo.getDeletePopUpHeader().getText(), header)){
                System.out.println("Delete pop up header is matching");;
            }
            pageRepo.getDeletePopUpHeader().isDisplayed();
            pageRepo.getDeletePopUpDesc().isDisplayed();
            pageRepo.getDeletePopUpClose().isDisplayed();
            pageRepo.getDeletePopUpDelete().isDisplayed();
            pageRepo.getDeletePopUpCancel().isDisplayed();
            System.out.println("Delete pop up is showing with all the buttons");
        }
        catch(Exception e){
            System.out.println("Delete pop up is not showing with all the buttons");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Delete pop up is not showing with all the buttons");
            e.printStackTrace();
        }
    }

    public static void AfterDeletePopUpInHcoPage(String header){
        try{
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            if(Objects.equals(pageRepo.getAfterDeletePopUpHeader().getText(), header)){
                System.out.println("Delete pop up header is matching");
            }
            System.out.println("Delete pop up is showing");
        }
        catch(Exception e){
            System.out.println("Delete pop up is not showing");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Delete pop up is not showing");
            e.printStackTrace();
        }
    }

    public static void clicksOnDeleteButtonFromPopUp(){
        try{
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            pageRepo.getDeletePopUpDelete().isEnabled();
            pageRepo.getDeletePopUpDelete().click();
        }
        catch(Exception e){
            System.out.println("Delete button is not enabled");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Delete button is not enabled");
            e.printStackTrace();
        }
    }

    public static void ClicksOnDeleteButtonFromRecord(String Section){
        try{
            hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
            WebElement ele = getWebElement(Section, pageRepo);
            assert ele != null;
            JS_Executor.scroll(driver,ele.getLocation());
            waitUntilClickable(driver,ele,30);
            ele.click();
        }
        catch(Exception e){
            System.out.println("Delete button is not showing");
            e.printStackTrace();
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Delete button is not showing");

        }
    }

    private static WebElement getWebElement(String Section, hcoSummary_webElements pageRepo) {
        WebElement ele=null;
        if(Section.equalsIgnoreCase("Name Details")) {
            ele = pageRepo.getNameDetailsDeleteButton();
        }
        if(Section.equalsIgnoreCase("Alternate Name Details")) {
            ele = pageRepo.getAlternateNameDetailsDeleteButton();
        }
        if(Section.equalsIgnoreCase("NPI Details")) {
            ele = pageRepo.getNPIDetailsDetailsDeleteButton();
        }
        if(Section.equalsIgnoreCase("Alternate Identifiers")) {
            ele = pageRepo.getAlternateIdentifiersDeleteButton();
        }
        if(Section.equalsIgnoreCase("NICE Alternate Identifiers")){
            ele = pageRepo.getNICEAlternateIdentifiersDeleteButton();
        }
        return ele;
    }

    public static void editRecordInAlternateNameDetails(String Name_Usage_Type, String Organization_Name) {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> altNameDetailsNameUsageTypeList;
        List<WebElement> altNameDetailsOrganizationNameList;
        WebElement setPageLimit100Btn = pageRepo.getAltNameDetailsPageLimit_100_Btn();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            altNameDetailsNameUsageTypeList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsNameUsageType_listXpath()));
            altNameDetailsOrganizationNameList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsOrgName_listXpath()));
            listSize=altNameDetailsOrganizationNameList.size();
            for (int i = 0; i < listSize ; i++) {
                if (altNameDetailsNameUsageTypeList.get(i).getText().equalsIgnoreCase(Name_Usage_Type) && altNameDetailsOrganizationNameList.get(i).getText().equalsIgnoreCase(Organization_Name))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getAltNameDetails_nextPageBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getAltNameDetail_Pagination_NoNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getAltNameDetails_Hco_editBtnList();
        for(int i=0;i<listSize;i++)
        {
            if(i==index)
            {
                WebElement e= editList.get(i);
                waitUntilClickable(driver,e,20);
                e.click();
            }
        }
    }


    public static void clickButtonInHCOSummaryAlternateId(String btn)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement button = switch(btn) {
            case "Show Filters" -> pageRepo.getAltIdHco_showFilterBtn();
            case "Apply Filters" -> pageRepo.getAltIdHco_applyFilterBtn();
            case "Clear Filters" ->pageRepo.getAltIdHco_clearFilterBtn();
            default -> Assertions.fail("Invalid Button Chosen!...there's no such operation as "+btn);
        };
        waitUntilClickable(driver,button,20);
        button.click();
    }

    public static void clickButtonInHCOSummaryNameDetails(String btn)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement button = switch(btn) {
            case "Show Filters" -> pageRepo.getNameDetailsShowFilters();
            case "Apply Filters" -> pageRepo.getNameDetailsApplyFilters();
            case "Clear Filters" ->pageRepo.getNameDetailsClearFilters();
            default -> Assertions.fail("Invalid Button Chosen!...there's no such operation as "+btn);
        };
        waitUntilClickable(driver,button,20);
        button.click();
    }

    public static void clickButtonInHCOSummaryAlternateNameDetails(String btn)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement button = switch(btn) {
            case "Show Filters" -> pageRepo.getAlternateNameDetailsShowFilters();
            case "Apply Filters" -> pageRepo.getAlternateNameDetailsApplyFilters();
            case "Clear Filters" ->pageRepo.getAlternateNameDetailsClearFilters();
            default -> Assertions.fail("Invalid Button Chosen!...there's no such operation as "+btn);
        };
        waitUntilClickable(driver,button,20);
        button.click();
    }

    public static void clickButtonInHCOSummaryNPIDetails(String btn)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement button = switch(btn) {
            case "Show Filters" -> pageRepo.getNPIDetailsShowFilters();
            case "Apply Filters" -> pageRepo.getNPIDetailsApplyFilters();
            case "Clear Filters" ->pageRepo.getNPIDetailsClearFilters();
            default -> Assertions.fail("Invalid Button Chosen!...there's no such operation as "+btn);
        };
        waitUntilClickable(driver,button,20);
        button.click();
    }

    public static void clickButtonInHCOSummaryNICEAlternateIdentifiersDetails(String btn)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement button = switch(btn) {
            case "Show Filters" -> pageRepo.getNICEAlternateIdentifierShowFilters();
            case "Apply Filters" -> pageRepo.getNICEAlternateIdentifierApplyFilters();
            case "Clear Filters" ->pageRepo.getNICEAlternateIdentifierClearFilters();
            default -> Assertions.fail("Invalid Button Chosen!...there's no such operation as "+btn);
        };
        waitUntilClickable(driver,button,20);
        button.click();
    }

    public static void clickButtonInHCOSummaryTaxonomyNameDetailsLevel1(String btn)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement button = switch(btn) {
            case "Show Filters" -> pageRepo.getTaxonomyDetailsLevel1ShowFilters();
            case "Apply Filters" -> pageRepo.getTaxonomyDetailsLevel1ApplyFilters();
            case "Clear Filters" ->pageRepo.getTaxonomyDetailsLevel1ClearFilters();
            case "Hide Filters" ->pageRepo.getTaxonomyDetailsLevel1HideFilters();
            default -> Assertions.fail("Invalid Button Chosen!...there's no such operation as "+btn);
        };
        waitUntilClickable(driver,button,20);
        button.click();
    }

    public static void collectExpectedResultValues_HCOSummary_AltId(String idTp,String idVal,String cancReason,String lastUpdateUser)
    {
        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            List<WebElement> idTpList;//declare list of records according to flow
            List<WebElement> idValList;
            List <WebElement> cancReasonList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getAlternateId_Pagination_setLimit_100_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                idTpList = driver.findElements(By.xpath(pageRepo.getAltId_id_type_listXpath() ));
                idValList = driver.findElements(By.xpath(pageRepo.getAltId_id_val_listXpath()));
                cancReasonList = driver.findElements(By.xpath(pageRepo.getAltId_cancelReason_listXpath() ));
                lastUpdateUserList = driver.findElements(By.xpath(pageRepo.getAltId_lastUpdateUser_listXpath()));
                listSize=idTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtContainsExpectedOrBlank.test(idTpList,i,idTp) &&
                                    isListElementTxtContainsExpectedOrBlank.test(idValList,i,idVal) &&
                                    isListElementTxtContainsExpectedOrBlank.test(cancReasonList,i,cancReason) &&
                                    isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                    )
                    {
                        String s[]={idTpList.get(i).getText(),idValList.get(i).getText(),cancReasonList.get(i).getText(),lastUpdateUserList.get(i).getText()};
                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getAlternateId_Pagination_nextBtn();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getAltId_Pagination_noNextPage_ErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }

    public static void collectExpectedResultValues_HCOSummary_NameDetails(String nameUsageType,String orgName,String lastUpdateDate,String lastUpdateUser)
    {
        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            List<WebElement> nameUsageTypeList;//declare list of records according to flow
            List<WebElement> orgNameList;
            List <WebElement> lastUpdateDateList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getNameDetails_setPageLimit_100_btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                nameUsageTypeList = driver.findElements(By.xpath(pageRepo.getNameDetailsNameUsageType_listXpath()));
                orgNameList = driver.findElements(By.xpath(pageRepo.getNameDetailsOrganizationName_listXpath()));
                lastUpdateDateList = driver.findElements(By.xpath(pageRepo.getNameDetails_lastUpdateDate_listXpath()));
                lastUpdateUserList = driver.findElements(By.xpath(pageRepo.getNameDetails_lastUpdateUser_listXpath()));
                listSize=nameUsageTypeList.size();
                System.out.print(orgNameList.size());
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtContainsExpectedOrBlank.test(nameUsageTypeList,i,nameUsageType) &&
                                    isListElementTxtContainsExpectedOrBlank.test(orgNameList,i,orgName) &&
                                    isListElementTxtContainsExpectedOrBlank.test(lastUpdateDateList,i,lastUpdateDate)&&
                                    isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                    )
                    {
                        String s[]={nameUsageTypeList.get(i).getText(),
                                orgNameList.get(i).getText(),
                                lastUpdateDateList.get(i).getText(),
                                lastUpdateUserList.get(i).getText()};
                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getNameDetails_nextBtn();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getNameDetails_Pagination_noNextPage_ErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }

    public static void collectExpectedResultValues_HCOSummary_AlternateNameDetails(String nameUsageType,String orgName,String lastUpdateDate,String lastUpdateUser)
    {
        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            List<WebElement> nameUsageTypeList;//declare list of records according to flow
            List<WebElement> orgNameList;
            List <WebElement> lastUpdateDateList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getAltNameDetailsPageLimit_100_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                nameUsageTypeList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsNameUsageType_listXpath()));
                orgNameList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsOrgName_listXpath()));
                lastUpdateDateList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsLastUpdateDate_listXpath()));
                lastUpdateUserList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsLastUpdateUser_listXpath()));
                listSize=nameUsageTypeList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtContainsExpectedOrBlank.test(nameUsageTypeList,i,nameUsageType) &&
                                    isListElementTxtContainsExpectedOrBlank.test(orgNameList,i,orgName) &&
                                    isListElementTxtContainsExpectedOrBlank.test(lastUpdateDateList,i,lastUpdateDate)&&
                                    isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                    )
                    {
                        String s[]={nameUsageTypeList.get(i).getText(),orgNameList.get(i).getText(),lastUpdateDateList.get(i).getText(),lastUpdateUserList.get(i).getText()};
                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getAltNameDetails_nextPageBtn();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getAltNameDetail_Pagination_NoNextPage_ErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }

    public static void collectExpectedResultValues_HCOSummary_NPIDetails(String npi,String npiStatus,String npiSourceTypeCode,String lastUpdateUser)
    {
        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            List<WebElement> npiList;//declare list of records according to flow
            List<WebElement>npiStatusList;
            List <WebElement> npiSourceTypeCodeList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getNPIDetails_Pagination_setLimit_100_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                npiList = driver.findElements(By.xpath(pageRepo.getNPIDetailsNpi_listXpath()));
                npiStatusList = driver.findElements(By.xpath(pageRepo.getNPIDetailsNpiStatus_listXpath()));
                npiSourceTypeCodeList = driver.findElements(By.xpath(pageRepo.getNPIDetailsNpiSourceCodeType_listXpath()));
                lastUpdateUserList = driver.findElements(By.xpath(pageRepo.getNPIDetailsLastUpdateUser_listXpath()));
                listSize=npiList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtContainsExpectedOrBlank.test(npiList,i,npi) &&
                                    isListElementTxtContainsExpectedOrBlank.test(npiStatusList,i,npiStatus) &&
                                    isListElementTxtContainsExpectedOrBlank.test(npiSourceTypeCodeList,i,npiSourceTypeCode) &&
                                    isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                    )
                    {
                        String s[]={npiList.get(i).getText(),npiStatusList.get(i).getText(),npiSourceTypeCodeList.get(i).getText(),lastUpdateUserList.get(i).getText()};
                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getNPIDetails_Pagination_nextBtn();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getNPIDetails_Pagination_noNextPage_ErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }

    public static void collectExpectedResultValues_HCOSummary_TaxonomyDetails_Level1(String providerTypeCode,String providerTypeDescription,String lastUpdateUser)
    {

        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            List<WebElement> providerTypeCodeList;//declare list of records according to flow
            List<WebElement> providerTypeDescriptionList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getTaxonomyDetails_hco_level1_setLimit100Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                providerTypeCodeList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_provTypeCodeList()));
                providerTypeDescriptionList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_provTypeDescList()));
                lastUpdateUserList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_lastUpdateUserList()));
                listSize=providerTypeCodeList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtContainsExpectedOrBlank.test(providerTypeCodeList,i,providerTypeCode) &&
                                    isListElementTxtContainsExpectedOrBlank.test(providerTypeDescriptionList,i,providerTypeDescription) &&
                                    isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser))

                    {
                        String s[]={providerTypeCodeList.get(i).getText(),providerTypeDescriptionList.get(i).getText(),lastUpdateUserList.get(i).getText()};
                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getTaxonomyDetails_hco_level1_nextPageBtn();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level1_noNextPageErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }

    public static void collectExpectedResultValues_HCOSummary_NICEAlternateIdentifiers(String groupId,String facilityId,String groupType,String groupName,String cancelReason,String lastUpdateUser)
    {

        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
            List<WebElement> groupIdList;//declare list of records according to flow
            List<WebElement> facilityIdList;
            List<WebElement> groupTypeList;
            List<WebElement> groupNameList;
            List<WebElement> cancelReasonList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getNiceAltId_Pagination_setLimit100Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                groupIdList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_GrpId_List_Xpath()));
                facilityIdList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_FacId_List_Xpath()));
                groupTypeList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_GroupType_List_Xpath()));
                groupNameList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_GroupName_List_Xpath()));
                cancelReasonList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_CancelReason_List_Xpath()));
                lastUpdateUserList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_LastUpdateUser_List_Xpath()));
                listSize=groupIdList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtContainsExpectedOrBlank.test(groupIdList,i,groupId) &&
                                    isListElementTxtContainsExpectedOrBlank.test(facilityIdList,i,facilityId) &&
                                    isListElementTxtContainsExpectedOrBlank.test(groupTypeList,i,groupType) &&
                                    isListElementTxtContainsExpectedOrBlank.test(groupNameList,i,groupName) &&
                                    isListElementTxtContainsExpectedOrBlank.test(cancelReasonList,i,cancelReason) &&
                                    isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                    )
                    {
                        String s[]={groupIdList.get(i).getText(),facilityIdList.get(i).getText(),groupTypeList.get(i).getText(),groupNameList.get(i).getText(),cancelReasonList.get(i).getText(),lastUpdateUserList.get(i).getText()};
                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getNiceAltId_Pagination_nextBtn();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getNiceAltId_noNextPage_errorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }

    public static void userEntersFilterValues_HCO_Summary_alId(String idTp,String idVal,String cancReason,String lastUpdateUser)
    {

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement idTpinputFilter=pageRepo.getAltIdHco_filter_idTypeInput() ;
        WebElement idValinputFilter=pageRepo.getAltIdHco_filter_idValueInput() ;
        WebElement cancReasoninputFilter=pageRepo.getAltIdHco_filter_cancelReasonInput() ;
        WebElement lUpdtUserinputFilter=pageRepo.getAltIdHco_filter_lastUpdateUserInput() ;

        idTpinputFilter.sendKeys(idTp);
        idValinputFilter.sendKeys(idVal);
        cancReasoninputFilter.sendKeys(cancReason);
        lUpdtUserinputFilter.sendKeys(lastUpdateUser);

    }

    public static void userEntersFilterValues_HCO_Summary_NameDetails(String nameUsageType,String orgName,String lastUpdatedDate,String lastUpdateUser)
    {

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement nameUsageTypeFilter=pageRepo.getNameDetailsNameUsageTypeInput() ;
        WebElement orgNameFilter=pageRepo.getNameDetailsOrganizationNameInput() ;
        WebElement lastUpdatedDateFilter=pageRepo.getNameDetailsLastUpdatedDateInput() ;
        WebElement lastUpdtUserInputFilter=pageRepo.getNameDetailsLastUpdatedUserInput() ;

        nameUsageTypeFilter.sendKeys(nameUsageType);
        orgNameFilter.sendKeys(orgName);
        lastUpdatedDateFilter.sendKeys(lastUpdatedDate);
        lastUpdtUserInputFilter.sendKeys(lastUpdateUser);

    }

    public static void userEntersFilterValues_HCO_Summary_AlternateNameDetails(String nameUsageType,String orgName,String lastUpdatedDate,String lastUpdateUser)
    {

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement nameUsageTypeFilter=pageRepo.getAltNameDetailsNameUsageTypeFilterInput();
        WebElement orgNameFilter=pageRepo.getAltNameDetailsOrgNameFilterInput();
        WebElement lastUpdatedDateFilter=pageRepo.getAltNameDetailsLastUpdateDateFilterInput();
        WebElement lastUpdateUserInputFilter=pageRepo.getAltNameDetailsLastUpdateUserFilterInput();

        nameUsageTypeFilter.sendKeys(nameUsageType);
        orgNameFilter.sendKeys(orgName);
        lastUpdatedDateFilter.sendKeys(lastUpdatedDate);
        lastUpdateUserInputFilter.sendKeys(lastUpdateUser);

    }

    public static void userEntersFilterValues_HCO_Summary_NPIDetails(String npi,String npiStatus,String npiSourceTypeCode,String lastUpdateUser)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement nameUsageTypeFilter=pageRepo.getNPIDetailsNameUsageTypeFilterInput();
        WebElement orgNameFilter=pageRepo.getNPIDetailsOrgNameFilterInput();
        WebElement lastUpdatedDateFilter=pageRepo.getNPIDetailsLastUpdateDateFilterInput();
        WebElement lastUpdateUserInputFilter=pageRepo.getNPIDetailsLastUpdateUserFilterInput();

        nameUsageTypeFilter.sendKeys(npi);
        orgNameFilter.sendKeys(npiStatus);
        lastUpdatedDateFilter.sendKeys(npiSourceTypeCode);
        lastUpdateUserInputFilter.sendKeys(lastUpdateUser);

    }

    public static void userEntersFilterValues_HCO_Summary_NICEAltIdentifiers(String groupId,String facilityId,String groupType,String groupName,String cancelReason,String lastUpdateUser)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement groupIdFilter=pageRepo.getNICEAltIdGroupIdFilterInput();
        WebElement facilityIdFilter=pageRepo.getNICEAltIdFacilityIdFilterInput();
        WebElement groupTypeFilter=pageRepo.getNICEAltIdGroupTypeFilterInput();
        WebElement groupNameFilter=pageRepo.getNICEAltIdGroupNameFilterInput();
        WebElement lastUpdateUserFilter=pageRepo.getNICEAltIdLastUpdateUserFilterInput();
        WebElement cancelReasonFilter=pageRepo.getNICEAltIdCancelReasonFilterInput();

        groupIdFilter.sendKeys(groupId);
        facilityIdFilter.sendKeys(facilityId);
        groupTypeFilter.sendKeys(groupType);
        groupNameFilter.sendKeys(groupName);
        lastUpdateUserFilter.sendKeys(lastUpdateUser);
        cancelReasonFilter.sendKeys(cancelReason);

    }

    public static void userEntersFilterValues_HCO_Summary_TaxonomyDetailsLevel1(String providerTypeCode,String providerTypeDescription,String lastUpdateUser)
    {

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement providerTypeCodeFilter=pageRepo.getTaxonomyDetailsProviderTypeCodeFilterLevel1Input();
        WebElement providerTypeDescriptionFilter=pageRepo.getTaxonomyDetailsProviderTypeDescriptionFilterLevel1Input();
        WebElement lastUpdateUserInputFilter=pageRepo.getTaxonomyDetailsLastUpdateUserFilterLevel1Input();

        providerTypeCodeFilter.sendKeys(providerTypeCode);
        providerTypeDescriptionFilter.sendKeys(providerTypeDescription);
        lastUpdateUserInputFilter.sendKeys(lastUpdateUser);

    }

    public static void userVerifyFilterValues_HCO_Summary_alId()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getAlternateIdentifiers_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
            String expectedIdTp=ar[0],expectedIdVal=ar[1],
                    expectedCanReason=ar[2],expectedLastUpdateUser=ar[3];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> idTpList;//declare list of records according to flow
            List<WebElement> idValList;
            List<WebElement> cancReasonList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getAlternateId_Pagination_setLimit_100_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                idTpList = getWebElementsByXpath.apply(pageRepo.getAltId_id_type_listXpath());
                idValList = getWebElementsByXpath.apply(pageRepo.getAltId_id_val_listXpath());
                cancReasonList = getWebElementsByXpath.apply(pageRepo.getAltId_cancelReason_listXpath());
                lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getAltId_lastUpdateUser_listXpath());
                listSize=idTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(idTpList, i, expectedIdTp) &&
                            isListElementTxtEqualExpected.test(idValList, i, expectedIdVal) &&
                            isListElementTxtEqualExpected.test(cancReasonList, i, expectedCanReason) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, expectedLastUpdateUser))
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getAlternateId_Pagination_nextBtn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getAltId_Pagination_noNextPage_ErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement> idTpList = getWebElementsByXpath.apply(pageRepo.getAltId_id_type_listXpath());
            List<WebElement> idValList = getWebElementsByXpath.apply(pageRepo.getAltId_id_val_listXpath());
            List<WebElement> cancReasonList = getWebElementsByXpath.apply(pageRepo.getAltId_cancelReason_listXpath());
            List<WebElement> lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getAltId_lastUpdateUser_listXpath());

            int listSize=idTpList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actIdTp=getNthWebElementText.apply(idTpList, i),
                        actIdVal=getNthWebElementText.apply(idValList, i),
                        actCancReason=getNthWebElementText.apply(cancReasonList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String ar[]:expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actIdTp) && ar[1].equals(actIdVal) &&
                            ar[2].equals(actCancReason) && ar[3].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getAlternateId_Pagination_nextBtn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAltId_Pagination_noNextPage_ErrorMsg(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void userVerifyFilterValues_HCO_Summary_NameDetails()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);

        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getNameDetails_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
            String expectedNameUsageType=ar[0],expectedOrganizationName=ar[1],
                    expectedLastUpdateDate=ar[2],expectedLastUpdateUser=ar[3];

            int listSize=0;
            boolean searchRec=true;


            List<WebElement> nameUsageTypeList;//declare list of records according to flow
            List<WebElement> orgNameList;
            List <WebElement> lastUpdateDateList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getNameDetails_setPageLimit_100_btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                nameUsageTypeList = getWebElementsByXpath.apply(pageRepo.getNameDetailsNameUsageType_listXpath());
                orgNameList = getWebElementsByXpath.apply(pageRepo.getNameDetailsOrganizationName_listXpath());
                lastUpdateDateList = getWebElementsByXpath.apply(pageRepo.getNameDetails_lastUpdateDate_listXpath());
                lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getNameDetails_lastUpdateUser_listXpath());

                listSize=nameUsageTypeList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtEqualExpected.test(nameUsageTypeList, i, expectedNameUsageType) &&
                                    isListElementTxtEqualExpected.test(orgNameList, i, expectedOrganizationName) &&
                                    isListElementTxtEqualExpected.test(lastUpdateDateList, i, expectedLastUpdateDate) &&
                                    isListElementTxtEqualExpected.test(lastUpdateUserList, i, expectedLastUpdateUser)
                    )
                    {
                        System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getNameDetails_nextBtn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getNameDetails_Pagination_noNextPage_ErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement> nameUsageTypeList = getWebElementsByXpath.apply(pageRepo.getNameDetailsNameUsageType_listXpath());
            List<WebElement> orgNameList = getWebElementsByXpath.apply(pageRepo.getNameDetailsOrganizationName_listXpath());
            List<WebElement> lastUpdateDateList = getWebElementsByXpath.apply(pageRepo.getNameDetails_lastUpdateDate_listXpath());
            List<WebElement> lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getNameDetails_lastUpdateUser_listXpath());

            int listSize=nameUsageTypeList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actNameUsageType = getNthWebElementText.apply(nameUsageTypeList, i),
                        actOrganizationName = getNthWebElementText.apply(orgNameList, i),
                        actLastUpdateDate = getNthWebElementText.apply(lastUpdateDateList, i),
                        actLastUpdateUser = getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String ar[]:expectedRows)
                {
                    System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    System.out.println(actNameUsageType+" "+actOrganizationName+" "+actLastUpdateDate+
                            " "+actLastUpdateUser);
                    if(ar[0].equals(actNameUsageType) && ar[1].equals(actOrganizationName) &&
                            ar[2].equals(actLastUpdateDate) && ar[3].equals(actLastUpdateUser))
                    {
                        System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getNameDetails_nextBtn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getNameDetails_Pagination_noNextPage_ErrorMsg(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void userVerifyFilterValues_HCO_Summary_AlternateNameDetails()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getAlternateNameDetails_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
            String expectedNameUsageType=ar[0],expectedOrganizationName=ar[1],
                    expectedLastUpdateDate=ar[2],expectedLastUpdateUser=ar[3];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> nameUsageTypeList;//declare list of records according to flow
            List<WebElement> orgNameList;
            List <WebElement> lastUpdateDateList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getAltNameDetailsPageLimit_100_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                nameUsageTypeList = getWebElementsByXpath.apply(pageRepo.getAltNameDetailsNameUsageType_listXpath());
                orgNameList = getWebElementsByXpath.apply(pageRepo.getAltNameDetailsOrgName_listXpath());
                lastUpdateDateList = getWebElementsByXpath.apply(pageRepo.getAltNameDetailsLastUpdateDate_listXpath());
                lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getAltNameDetailsLastUpdateUser_listXpath());
                listSize=nameUsageTypeList.size();

                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtEqualExpected.test(nameUsageTypeList, i, expectedNameUsageType) &&
                                    isListElementTxtEqualExpected.test(orgNameList, i, expectedOrganizationName) &&
                                    isListElementTxtEqualExpected.test(lastUpdateDateList, i, expectedLastUpdateDate) &&
                                    isListElementTxtEqualExpected.test(lastUpdateUserList, i, expectedLastUpdateUser)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getAltNameDetails_nextPageBtn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getAltNameDetail_Pagination_NoNextPage_ErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){
            List<WebElement> nameUsageTypeList = getWebElementsByXpath.apply(pageRepo.getAltNameDetailsNameUsageType_listXpath());
            List<WebElement> orgNameList = getWebElementsByXpath.apply(pageRepo.getAltNameDetailsOrgName_listXpath());
            List<WebElement> lastUpdateDateList = getWebElementsByXpath.apply(pageRepo.getAltNameDetailsLastUpdateDate_listXpath());
            List<WebElement> lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getAltNameDetailsLastUpdateUser_listXpath());

            int listSize=nameUsageTypeList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actNameUsageType = getNthWebElementText.apply(nameUsageTypeList, i),
                        actOrganizationName=getNthWebElementText.apply(orgNameList, i),
                        actLastUpdateDate=getNthWebElementText.apply(lastUpdateDateList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String ar[]:expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actNameUsageType) && ar[1].equals(actOrganizationName) &&
                            ar[2].equals(actLastUpdateDate) && ar[3].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getAltNameDetails_nextPageBtn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAltNameDetail_Pagination_NoNextPage_ErrorMsg(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void userVerifyFilterValues_HCO_Summary_NPIDetails()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getNpiDetails_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
            String expectedNpi=ar[0],expectedNpiStatus=ar[1],
                    expectedNPISourceTypeCode=ar[2],expectedLastUpdateUser=ar[3];

            int index=-1,listSize=0;
            boolean searchRec=true;

            List<WebElement> npiList;//declare list of records according to flow
            List<WebElement> npiStatusList;
            List <WebElement> npiSourceCodeTypeList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getNPIDetails_Pagination_setLimit_100_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                npiList = getWebElementsByXpath.apply(pageRepo.getNPIDetailsNpi_listXpath());
                npiStatusList = getWebElementsByXpath.apply(pageRepo.getNPIDetailsNpiStatus_listXpath());
                npiSourceCodeTypeList = getWebElementsByXpath.apply(pageRepo.getNPIDetailsNpiSourceCodeType_listXpath());
                lastUpdateUserList =getWebElementsByXpath.apply(pageRepo.getNPIDetailsLastUpdateUser_listXpath());
                listSize=npiList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(npiList, i, expectedNpi) &&
                            isListElementTxtEqualExpected.test(npiStatusList, i, expectedNpiStatus) &&
                            isListElementTxtEqualExpected.test(npiSourceCodeTypeList, i, expectedNPISourceTypeCode) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, expectedLastUpdateUser)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getNPIDetails_Pagination_nextBtn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getNPIDetails_Pagination_noNextPage_ErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){
            List<WebElement> npiList = getWebElementsByXpath.apply(pageRepo.getNPIDetailsNpi_listXpath());
            List<WebElement> npiStatusList = getWebElementsByXpath.apply(pageRepo.getNPIDetailsNpiStatus_listXpath());
            List<WebElement> npiSourceCodeTypeList = getWebElementsByXpath.apply(pageRepo.getNPIDetailsNpiSourceCodeType_listXpath());
            List<WebElement> lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getNPIDetailsLastUpdateUser_listXpath());


            int listSize=npiList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actNpi=getNthWebElementText.apply(npiList, i),
                        actNpiStatus=getNthWebElementText.apply(npiStatusList, i),
                        actNpiSourceCode=getNthWebElementText.apply(npiSourceCodeTypeList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String ar[]:expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actNpi) && ar[1].equals(actNpiStatus) &&
                            ar[2].equals(actNpiSourceCode) && ar[3].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getNPIDetails_Pagination_nextBtn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getNPIDetails_Pagination_noNextPage_ErrorMsg(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }


    public static void userVerifyFilterValues_HCO_Summary_TaxonomyDetailsLevel1()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getTaxonomyDetails_hco_level1_noNextPageErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String expectedProviderTypeCode=ar[0],expectedProviderTypeDescription=ar[1],
                    expectedLastUpdateUser=ar[2];

            int listSize=0;
            boolean searchRec=true;


            List<WebElement> providerTypeCodeList;//declare list of records according to flow
            List<WebElement> providerTypeDescriptionList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getTaxonomyDetails_hco_level1_setLimit100Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                providerTypeCodeList = getWebElementsByXpath.apply(pageRepo.getTaxonomyDetails_hco_level1_provTypeCodeList());
                providerTypeDescriptionList = getWebElementsByXpath.apply(pageRepo.getTaxonomyDetails_hco_level1_provTypeDescList());
                lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getTaxonomyDetails_hco_level1_lastUpdateUserList());
                listSize=providerTypeCodeList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtEqualExpected.test(providerTypeCodeList, i, expectedProviderTypeCode) &&
                                    isListElementTxtEqualExpected.test(providerTypeDescriptionList, i, expectedProviderTypeDescription) &&
                                    isListElementTxtEqualExpected.test(lastUpdateUserList, i, expectedLastUpdateUser) )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getTaxonomyDetails_hco_level1_nextPageBtn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level1_noNextPageErrorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){
            List<WebElement> providerTypeCodeList = getWebElementsByXpath.apply(pageRepo.getTaxonomyDetails_hco_level1_provTypeCodeList());
            List<WebElement> providerTypeDescriptionList = getWebElementsByXpath.apply(pageRepo.getTaxonomyDetails_hco_level1_provTypeDescList());
            List<WebElement> lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getTaxonomyDetails_hco_level1_lastUpdateUserList());

            int listSize=providerTypeCodeList.size();

            for (int i = 0; i < listSize ; i++)
            {

                String providerTypeCode=getNthWebElementText.apply(providerTypeCodeList, i),
                        providerTypeDescription=getNthWebElementText.apply(providerTypeDescriptionList, i),
                        lastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String ar[]:expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(providerTypeCode) && ar[1].equals(providerTypeDescription) && ar[2].equals(lastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getTaxonomyDetails_hco_level1_nextPageBtn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level1_noNextPageErrorMsg(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void userVerifyFilterValues_HCO_Summary_NiceAlternateIdentifier()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getNiceAlternateIdentifiers_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String expectedGroupId=ar[0],expectedFacilityId=ar[1],
                    expectedGroupType=ar[2], expectedGroupName=ar[3], expectedCancelReason=ar[4],
                    expectedLastUpdateUser=ar[5];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> groupIdList;//declare list of records according to flow
            List<WebElement> facilityIdList;
            List<WebElement> groupTypeList;
            List<WebElement> groupNameList;
            List<WebElement> cancelReasonList;
            List<WebElement> lastUpdateUserList;
            WebElement setPageLimit100Btn = pageRepo.getNiceAltId_Pagination_setLimit100Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                groupIdList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_GrpId_List_Xpath());
                facilityIdList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_FacId_List_Xpath());
                groupTypeList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_GroupType_List_Xpath());
                groupNameList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_GroupName_List_Xpath());
                cancelReasonList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_CancelReason_List_Xpath());
                lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_LastUpdateUser_List_Xpath());
                listSize=groupIdList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(groupIdList, i, expectedGroupId) &&
                            isListElementTxtEqualExpected.test(facilityIdList, i, expectedFacilityId) &&
                            isListElementTxtEqualExpected.test(groupTypeList, i, expectedGroupType) &&
                            isListElementTxtEqualExpected.test(groupNameList, i, expectedGroupName) &&
                            isListElementTxtEqualExpected.test(cancelReasonList, i, expectedCancelReason) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, expectedLastUpdateUser))
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getNiceAltId_Pagination_nextBtn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getNiceAltId_noNextPage_errorMsg(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){
            List<WebElement> groupIdList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_GrpId_List_Xpath());
            List<WebElement> facilityIdList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_FacId_List_Xpath());
            List<WebElement> groupTypeList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_GroupType_List_Xpath());
            List<WebElement> groupNameList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_GroupName_List_Xpath());
            List<WebElement> cancelReasonList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_CancelReason_List_Xpath());
            List<WebElement> lastUpdateUserList = getWebElementsByXpath.apply(pageRepo.getNiceAltId_HCO_LastUpdateUser_List_Xpath());

            int listSize=groupIdList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String groupId=getNthWebElementText.apply(groupIdList, i),
                        facilityId=getNthWebElementText.apply(facilityIdList, i),
                        groupType=getNthWebElementText.apply(groupTypeList, i),
                        groupName=getNthWebElementText.apply(groupNameList, i),
                        cancelReason=getNthWebElementText.apply(cancelReasonList, i),
                        lastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String ar[]:expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(groupId) && ar[1].equals(facilityId) && ar[2].equals(groupType) && ar[3].equals(groupName) && ar[4].equals(cancelReason) && ar[5].equals(lastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getNiceAltId_Pagination_nextBtn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getNiceAltId_noNextPage_errorMsg(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void editRecordInTaxonomyDetails(String Provider_Type_Code, String Provider_Type_Description) {
        int index=-1,listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        List<WebElement> TaxonomyDetailsProviderTypeCodeList;
        List<WebElement> TaxonomyDetailsProviderTypeDescription;
        WebElement setPageLimit100Btn = pageRepo.getTaxonomyDetails_hco_level1_setLimit100Btn();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        setPageLimit100Btn.click();
        WebElement nextPageBtn;
        while(searchRec)
        {
            TaxonomyDetailsProviderTypeCodeList = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_provTypeCodeList()));
            TaxonomyDetailsProviderTypeDescription = driver.findElements(By.xpath(pageRepo.getTaxonomyDetails_hco_level1_provTypeDescList()));
            listSize=TaxonomyDetailsProviderTypeDescription.size();
            for (int i = 0; i < listSize ; i++) {
                if (TaxonomyDetailsProviderTypeCodeList.get(i).getText().equalsIgnoreCase(Provider_Type_Code) && TaxonomyDetailsProviderTypeDescription.get(i).getText().equalsIgnoreCase(Provider_Type_Description))
                {
                    index = i;
                    searchRec=false;
                    break;
                }
            }
            if(searchRec) {

                nextPageBtn = pageRepo.getTaxonomyDetails_hco_level1_nextPageBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getTaxonomyDetails_hco_level1_noNextPageErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        Assertions.fail("No Matching Record Found");
                }
                catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }//handeling NoSuchElement Exception if error msg doesnt appear
            }
        }
        List<WebElement> editList = pageRepo.getTaxonomyDetails_hco_level1EditBtnList();
        for(int i=0;i<listSize;i++)
        {
            if(i==index)
            {
                WebElement e= editList.get(i);
                waitUntilClickable(driver,e,20);
                e.click();
            }
        }
    }

    //filter
//credentialDetails
    public static void collectFilterData_credentialDetails(String credType)
    {
        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);

            List<WebElement> credTpList;//declare list of records according to flow

            WebElement setPageLimit100Btn = pageRepo.getCredentialDetailsPaginationButton100() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                credTpList = pageRepo.getCredentialDetails_dataList_CredentialType();

                listSize=credTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                    isListElementTxtContainsExpectedOrBlank.test(credTpList,i,credType))
                    {
                        String s[]={
                                credTpList.get(i).getText()
                        };

                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getCredentialDetailsPaginationButtonNext();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getCredentialDetailsErrorMsgNoNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }


    public static void enterFilterDate_credentialDetails(String a1)
    {

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        pageRepo.getCredentialDetailsFilterInput_CredentialType().sendKeys(a1);
    }

    public static void clickBtn_credentialDetails(String btnName)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement btn=switch (btnName.toLowerCase())
        {
            case "apply filters"->pageRepo.getCredentialDetailsApplyFiltersButton();
            case "show filters"->pageRepo.getCredentialDetailsShowFiltersButton();
            case "clear filters"->pageRepo.getCredentialDetailsClearFiltersButton();
            case "hide filters"->pageRepo.getCredentialDetailsHideFiltersButton();
            default -> Assertions.fail("No Such Button Exist's  : "+btnName);
        };
        waitUntilClickable(driver,btn,20);
        btn.click();
    }


    public static void verifyFilter_credentialDetails()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getCredentialDetails_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }

        if(expectedRows.size()==0)
        {
            try {
                WebElement noRecFoundMsg = pageRepo.getCredentialDetailsFilterErrorMsg();
                if (!noRecFoundMsg.isDisplayed())
                    Assertions.fail("No Proper Message Appear for Empty Search");
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
            String expected1=ar[0];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> credTpList;//declare list of records according to flow

            WebElement setPageLimit100Btn = pageRepo.getCredentialDetailsPaginationButton100() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                credTpList = getWebElementsByXpath.apply(pageRepo.getCredentialDetails_dataList_CredentialType().toString());

                listSize=credTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(credTpList, i, expected1)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getCredentialDetailsPaginationButtonNext() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getCredentialDetailsErrorMsgNoNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){
            List<WebElement>  credTpList = getWebElementsByXpath.apply(pageRepo.getCredentialDetails_dataList_CredentialType().toString());

            int listSize=credTpList.size();
            System.out.println(listSize);
            for (int i = 0; i < listSize ; i++)
            {
                String act1=getNthWebElementText.apply(credTpList, i);

                boolean matchFound=false;


                for(String ar[]:expectedRows)
                {
//                    System.out.println("exp:"+ar[0]+"|"+ar[1]+"|"+ar[2]+"|"+ar[3]+ar[4]+"|"+ar[5]+"|");
//                    System.out.println("act:"+act1+"|"+act2+"|"+act3+"|"+act4+"|"+act5+"|"+act6+"|");
                    if(ar[0].equals(act1) )
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter! "+act1+"|");
            }


            WebElement nextPageBtn = pageRepo.getCredentialDetailsPaginationButtonNext() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getCredentialDetailsErrorMsgNoNextPage(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    //identificationDetails
    public static void collectFilterData_identificationDetails(String a1,String a2,String a3,String a4,String a5)
    {
        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);

            List<WebElement> idTpList;//declare list of records according to flow
            List<WebElement>  idNumList;
            List<WebElement> idStatusTpList;
            List<WebElement> idIssueLocList;
            List<WebElement> lasUpdateUserList;

            WebElement setPageLimit100Btn = pageRepo.getIdentificationDetailsPaginationButton100() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            //setPageLimit100Btn.click();
            jsClick(driver,setPageLimit100Btn);


            WebElement nextPageBtn;
            while(searchRec)
            {
                idTpList= pageRepo.getIdentificationDetails_dataList_IdentificationType();
                idNumList= pageRepo.getIdentificationDetails_dataList_IdentificationNumber();
                idStatusTpList= pageRepo.getIdentificationDetails_dataList_IdentificationStatusType();
                idIssueLocList= pageRepo.getIdentificationDetails_dataList_IdentificationIssueLocation();
                lasUpdateUserList= pageRepo.getIdentificationDetails_dataList_LastUpdatedUser();
                listSize=idTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtContainsExpectedOrBlank.test(idTpList,i,a1) &&
                                    isListElementTxtContainsExpectedOrBlank.test(idNumList,i,a2) &&
                                    isListElementTxtContainsExpectedOrBlank.test(idStatusTpList,i,a3) &&
                                    isListElementTxtContainsExpectedOrBlank.test(idTpList,i,a4) &&
                                    isListElementTxtContainsExpectedOrBlank.test(lasUpdateUserList,i,a5))

                    {
                        String s[]={
                                idTpList.get(i).getText(),
                                idNumList.get(i).getText(),
                                idStatusTpList.get(i).getText(),
                                idIssueLocList.get(i).getText(),
                                lasUpdateUserList.get(i).getText()
                        };

                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getIdentificationDetailsPaginationButtonNext();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getIdentificationDetailsErrorMsgNoNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }


    public static void enterFilterDate_identificationDetails(String a1,String a2,String a3,String a4,String a5)
    {

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        pageRepo.getIdentificationDetailsFilterInput_IdentificationType().sendKeys(a1);
        pageRepo.getIdentificationDetailsFilterInput_IdentificationNumber().sendKeys(a2);
        pageRepo.getIdentificationDetailsFilterInput_IdentificationStatusType().sendKeys(a3);
        pageRepo.getIdentificationDetailsFilterInput_IdentificationIssueLocation().sendKeys(a4);
        pageRepo.getIdentificationDetailsFilterInput_LastUpdateUser().sendKeys(a5);
    }

    public static void clickBtn_identificationDetails(String btnName)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement btn=switch (btnName.toLowerCase())
        {
            case "apply filters"->pageRepo.getIdentificationDetailsApplyFiltersButton();
            case "show filters"->pageRepo.getIdentificationDetailsShowFiltersButton();
            case "clear filters"->pageRepo.getIdentificationDetailsClearFiltersButton();
            case "hide filters"->pageRepo.getIdentificationDetailsHideFiltersButton();
            default -> Assertions.fail("No Such Button Exist's  : "+btnName);
        };
        waitUntilClickable(driver,btn,20);
        btn.click();
    }


    public static void verifyFilter_identificationDetails()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getIdentificationDetails_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }

        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
            String expected1=ar[0],expected2=ar[1],
                    expected3=ar[2],expected4=ar[3],
                    expected5=ar[4];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> idTpList;//declare list of records according to flow
            List<WebElement> idNumList;
            List<WebElement> idStatusTpList;
            List<WebElement> idIssueLocList;
            List<WebElement> lasUpdateUserList;

            WebElement setPageLimit100Btn = pageRepo.getIdentificationDetailsPaginationButton100() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                idTpList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_IdentificationType().toString());
                idNumList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_IdentificationNumber().toString());
                idStatusTpList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_IdentificationStatusType().toString());
                idIssueLocList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_IdentificationIssueLocation().toString());
                lasUpdateUserList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_LastUpdatedUser().toString());
                listSize=idTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtEqualExpected.test(idTpList, i, expected1) &&
                                    isListElementTxtEqualExpected.test(idNumList, i, expected2) &&
                                    isListElementTxtEqualExpected.test(idStatusTpList, i, expected3) &&
                                    isListElementTxtEqualExpected.test(idIssueLocList, i, expected4) &&
                                    isListElementTxtEqualExpected.test(lasUpdateUserList, i, expected5)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getIdentificationDetailsPaginationButtonNext() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getIdentificationDetailsErrorMsgNoNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement> idTpList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_IdentificationType().toString());
            List<WebElement> idNumList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_IdentificationNumber().toString());
            List<WebElement> idStatusTpList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_IdentificationStatusType().toString());
            List<WebElement> idIssueLocList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_IdentificationIssueLocation().toString());
            List<WebElement> lasUpdateUserList= getWebElementsByXpath.apply(pageRepo.getIdentificationDetails_dataList_LastUpdatedUser().toString());
            int listSize=idTpList.size();
            System.out.println(listSize);
            for (int i = 0; i < listSize ; i++)
            {
                String act1=getNthWebElementText.apply(idTpList, i),
                        act2=getNthWebElementText.apply(idNumList, i),
                        act3=getNthWebElementText.apply(idStatusTpList, i),
                        act4=getNthWebElementText.apply(idIssueLocList, i),
                        act5=getNthWebElementText.apply(lasUpdateUserList, i);

                boolean matchFound=false;


                for(String ar[]:expectedRows)
                {
//                    System.out.println("exp:"+ar[0]+"|"+ar[1]+"|"+ar[2]+"|"+ar[3]+ar[4]+"|"+ar[5]+"|");
//                    System.out.println("act:"+act1+"|"+act2+"|"+act3+"|"+act4+"|"+act5+"|"+act6+"|");
                    if(ar[0].equals(act1) && ar[1].equals(act2)
                            && ar[2].equals(act3) && ar[3].equals(act4)
                            && ar[4].equals(act5))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter! "+act1+"|");
            }


            WebElement nextPageBtn = pageRepo.getIdentificationDetailsPaginationButtonNext() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getIdentificationDetailsErrorMsgNoNextPage(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    //electronicCommunications
    public static void collectFilterData_electronicCommunications(String a1,String a2,String a3)
    {
        {
            int index=-1,listSize=0;
            boolean searchRec=true;

            hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);

            List<WebElement> comTpList;//declare list of records according to flow
            List<WebElement>  comStsList;
            List<WebElement> emailWebAddList;

            WebElement setPageLimit100Btn = pageRepo.getElectronicCommunicationsPaginationButton100() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            //setPageLimit100Btn.click();
            jsClick(driver,setPageLimit100Btn);


            WebElement nextPageBtn;
            while(searchRec)
            {
                comTpList= pageRepo.getElectronicCommunications_dataList_CommunicationType();
                comStsList= pageRepo.getElectronicCommunications_dataList_CommunicationStatus();
                emailWebAddList= pageRepo.getElectronicCommunications_dataList_EmailWebAddress();
                listSize=comTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtContainsExpectedOrBlank.test(comTpList,i,a1) &&
                                    isListElementTxtContainsExpectedOrBlank.test(comStsList,i,a2) &&
                                    isListElementTxtContainsExpectedOrBlank.test(emailWebAddList,i,a3)
                    )
                    {
                        String s[]={
                                comTpList.get(i).getText(),
                                comStsList.get(i).getText(),
                                emailWebAddList.get(i).getText()
                        };

                        expectedRows.add(s);
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getElectronicCommunicationsPaginationButtonNext();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getElectronicCommunicationsErrorMsgNoNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            searchRec=false;
                    }
                    catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }


        }
    }


    public static void enterFilterDate_electronicCommunications(String a1,String a2,String a3)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        pageRepo.getElectronicCommunicationsFilterInput_ContactMethodValue().sendKeys(a1);
        pageRepo.getElectronicCommunicationsFilterInput_CommunicationStatus().sendKeys(a2);
        pageRepo.getElectronicCommunicationsFilterInput_EmailWebAddress().sendKeys(a3);
    }

    public static void clickBtn_electronicCommunications(String btnName)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement btn=switch (btnName.toLowerCase())
        {
            case "apply filters"->pageRepo.getElectronicCommunicationsApplyFiltersButton();
            case "show filters"->pageRepo.getElectronicCommunicationsShowFiltersButton();
            case "clear filters"->pageRepo.getElectronicCommunicationsClearFiltersButton();
            case "hide filters"->pageRepo.getElectronicCommunicationsHideFiltersButton();
            default -> Assertions.fail("No Such Button Exist's  : "+btnName);
        };
        waitUntilClickable(driver,btn,20);
        btn.click();
    }


    public static void verifyFilter_electronicCommunications()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getElectronicCommunications_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
            String expected1=ar[0],expected2=ar[1],
                    expected3=ar[2];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> comTpList;//declare list of records according to flow
            List<WebElement> comStsList;
            List<WebElement> emailWebAddList;


            WebElement setPageLimit100Btn = pageRepo.getElectronicCommunicationsPaginationButton100() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                comTpList= getWebElementsByXpath.apply(pageRepo.getElectronicCommunications_dataList_CommunicationType().toString());
                comStsList= getWebElementsByXpath.apply(pageRepo.getElectronicCommunications_dataList_CommunicationStatus().toString());
                emailWebAddList= getWebElementsByXpath.apply(pageRepo.getElectronicCommunications_dataList_EmailWebAddress().toString());

                listSize=comTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (
                            isListElementTxtEqualExpected.test(comTpList, i, expected1) &&
                                    isListElementTxtEqualExpected.test(comStsList, i, expected2) &&
                                    isListElementTxtEqualExpected.test(emailWebAddList, i, expected3)

                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getElectronicCommunicationsPaginationButtonNext() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getElectronicCommunicationsErrorMsgNoNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement>  comTpList= getWebElementsByXpath.apply(pageRepo.getElectronicCommunications_dataList_CommunicationType().toString());
            List<WebElement> comStsList= getWebElementsByXpath.apply(pageRepo.getElectronicCommunications_dataList_CommunicationStatus().toString());
            List<WebElement> emailWebAddList= getWebElementsByXpath.apply(pageRepo.getElectronicCommunications_dataList_EmailWebAddress().toString());
            int listSize=comTpList.size();
            System.out.println(listSize);
            for (int i = 0; i < listSize ; i++)
            {
                String act1=getNthWebElementText.apply(comTpList, i),
                        act2=getNthWebElementText.apply(comStsList, i),
                        act3=getNthWebElementText.apply(emailWebAddList, i);

                boolean matchFound=false;


                for(String ar[]:expectedRows)
                {
//                    System.out.println("exp:"+ar[0]+"|"+ar[1]+"|"+ar[2]+"|"+ar[3]+ar[4]+"|"+ar[5]+"|");
//                    System.out.println("act:"+act1+"|"+act2+"|"+act3+"|"+act4+"|"+act5+"|"+act6+"|");
                    if(ar[0].equals(act1) && ar[1].equals(act2)
                            && ar[2].equals(act3) )
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter! "+act1+"|");
            }


            WebElement nextPageBtn = pageRepo.getElectronicCommunicationsPaginationButtonNext() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getElectronicCommunicationsErrorMsgNoNextPage(); //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {}//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    //tinsUsed
    public static void collectFilterData_tinsUsed(String a1,String a2,String a3)
    {
        int index=-1, listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);

        List<WebElement> tinList;
        List<WebElement> tinTpList;
        List<WebElement> spRelKeyList;

        WebElement setPageLimit100Btn = pageRepo.getTinsUsedPaginationButton100();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        jsClick(driver,setPageLimit100Btn);

        WebElement nextPageBtn;
        while(searchRec)
        {
            tinList= pageRepo.getHcoTinsUsed_TinURL_Lists();
            tinTpList= pageRepo.getHcoTinsUsed_TinTypeLists();
            spRelKeyList= pageRepo.getHcoTinsUsed_dataLists_SPRelationShipKey();
            listSize=tinList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(tinList,i,a1) &&
                                isListElementTxtContainsExpectedOrBlank.test(tinTpList,i,a2) &&
                                isListElementTxtContainsExpectedOrBlank.test(spRelKeyList,i,a3)
                )
                {
                    String s[]={
                            tinList.get(i).getText(),
                            tinTpList.get(i).getText(),
                            spRelKeyList.get(i).getText()
                    };

                    expectedRows.add(s);
                }
            }
            if(searchRec) {
                nextPageBtn = pageRepo.getTinsUsedPaginationButtonNext();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getTinsUsedErrorMsgNoNextPage();
                    if(noNextPageErrorMsg.isDisplayed())
                        searchRec=false;
                }
                catch (NoSuchElementException e) {}
            }
        }
    }

    public static void enterFilterDate_tinsUsed(String a1,String a2,String a3)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        pageRepo.getTinsUsedFilterInput_TaxId().sendKeys(a1);
        pageRepo.getTinsUsedFilterInput_TaxIdType().sendKeys(a2);
        pageRepo.getTinsUsedFilterInput_SPRelationShipKey().sendKeys(a3);
    }

    public static void clickBtn_tinsUsed(String btnName)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement btn=switch (btnName.toLowerCase())
        {
            case "apply filters"->pageRepo.getTinsUsedApplyFiltersButton();
            case "show filters"->pageRepo.getTinsUsedShowFiltersButton();
            case "clear filters"->pageRepo.getTinsUsedClearFiltersButton();
            case "hide filters"->pageRepo.getTinsUsedHideFiltersButton();
            default -> Assertions.fail("No Such Button Exist's  : "+btnName);
        };
        waitUntilClickable(driver,btn,20);
        btn.click();
    }

    public static void verifyFilter_tinsUsed()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getTinsUsed_errMsg_noResultFound();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            String expected1=ar[0],expected2=ar[1],expected3=ar[2];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> tinList;
            List<WebElement> tinTpList;
            List<WebElement> spRelKeyList;

            WebElement setPageLimit100Btn = pageRepo.getTinsUsedPaginationButton100();
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                tinList= getWebElementsByXpath.apply(pageRepo.getHcoTinsUsed_TinURL_Lists().toString());
                tinTpList= getWebElementsByXpath.apply(pageRepo.getHcoTinsUsed_TinTypeLists().toString());
                spRelKeyList= getWebElementsByXpath.apply(pageRepo.getHcoTinsUsed_dataLists_SPRelationShipKey().toString());

                listSize=tinList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(tinList, i, expected1) &&
                            isListElementTxtEqualExpected.test(tinTpList, i, expected2) &&
                            isListElementTxtEqualExpected.test(spRelKeyList, i, expected3)
                    )
                    {
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {
                    nextPageBtn = pageRepo.getTinsUsedPaginationButtonNext();
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getTinsUsedErrorMsgNoNextPage();
                        if(noNextPageErrorMsg.isDisplayed())
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {}
                }
            }
        }
        boolean search=true;
        while(search){

            List<WebElement> tinList= getWebElementsByXpath.apply(pageRepo.getHcoTinsUsed_TinURL_Lists().toString());
            List<WebElement> tinTpList= getWebElementsByXpath.apply(pageRepo.getHcoTinsUsed_TinTypeLists().toString());
            List<WebElement> spRelKeyList= getWebElementsByXpath.apply(pageRepo.getHcoTinsUsed_dataLists_SPRelationShipKey().toString());

            int listSize=tinList.size();
            System.out.println(listSize);
            for (int i = 0; i < listSize ; i++)
            {
                String act1=getNthWebElementText.apply(tinList, i),
                        act2=getNthWebElementText.apply(tinTpList, i),
                        act3=getNthWebElementText.apply(spRelKeyList, i);

                boolean matchFound=false;

                for(String ar[]:expectedRows)
                {
                    if(ar[0].equals(act1) && ar[1].equals(act2) && ar[2].equals(act3) )
                    {
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter! "+act1+"|");
            }

            WebElement nextPageBtn = pageRepo.getTinsUsedPaginationButtonNext();
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getTinsUsedErrorMsgNoNextPage();
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed())
                    search=false;
            }
            catch (NoSuchElementException e) {}
        }
    }

    //tinsOwned
    public static void collectFilterData_tinsOwned(String a1,String a2)
    {
        int index=-1, listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);

        List<WebElement> tinList;
        List<WebElement> tinTpList;


        WebElement setPageLimit100Btn = pageRepo.getTinsOwnedPaginationButton100();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        jsClick(driver,setPageLimit100Btn);

        WebElement nextPageBtn;
        while(searchRec)
        {
            tinList= pageRepo.getHcoTinsOwned_TinURL_Lists();
            tinTpList= pageRepo.getHcoTinsOwned_TinTypeLists();
            listSize=tinList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(tinList,i,a1) &&
                                isListElementTxtContainsExpectedOrBlank.test(tinTpList,i,a2)
                )
                {
                    String s[]={
                            tinList.get(i).getText(),
                            tinTpList.get(i).getText()
                    };

                    expectedRows.add(s);
                }
            }
            if(searchRec) {
                nextPageBtn = pageRepo.getTinsOwnedPaginationButtonNext();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getTinsOwnedErrorMsgNoNextPage();
                    if(noNextPageErrorMsg.isDisplayed())
                        searchRec=false;
                }
                catch (NoSuchElementException e) {}
            }
        }
    }

    public static void enterFilterDate_tinsOwned(String a1,String a2)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        pageRepo.getTinsOwnedFilterInput_TaxId().sendKeys(a1);
        pageRepo.getTinsOwnedFilterInput_TaxIdType().sendKeys(a2);
    }

    public static void clickBtn_tinsOwned(String btnName)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement btn=switch (btnName.toLowerCase())
        {
            case "apply filters"->pageRepo.getTinsOwnedApplyFiltersButton();
            case "show filters"->pageRepo.getTinsOwnedShowFiltersButton();
            case "clear filters"->pageRepo.getTinsOwnedClearFiltersButton();
            case "hide filters"->pageRepo.getTinsOwnedHideFiltersButton();
            default -> Assertions.fail("No Such Button Exist's  : "+btnName);
        };
        waitUntilClickable(driver,btn,20);
        btn.click();
    }

    public static void verifyFilter_tinsOwned()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if(expectedRows.isEmpty())
        {

            try {
                WebElement noRecFoundMsg = pageRepo.getTinsOwned_errMsg_noResultFound();
                if (!noRecFoundMsg.isDisplayed())
                    Assertions.fail("No Proper Message Appear for Empty Search");
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            String expected1=ar[0],expected2=ar[1];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> tinList;
            List<WebElement> tinTpList;

            WebElement setPageLimit100Btn = pageRepo.getTinsOwnedPaginationButton100();
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                tinList= getWebElementsByXpath.apply(pageRepo.getHcoTinsOwned_TinURL_Lists().toString());
                tinTpList= getWebElementsByXpath.apply(pageRepo.getHcoTinsOwned_TinTypeLists().toString());


                listSize=tinList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(tinList, i, expected1) &&
                            isListElementTxtEqualExpected.test(tinTpList, i, expected2)
                    )
                    {
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {
                    nextPageBtn = pageRepo.getTinsOwnedPaginationButtonNext();
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getTinsOwnedErrorMsgNoNextPage();
                        if(noNextPageErrorMsg.isDisplayed())
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {}
                }
            }
        }
        boolean search=true;
        while(search){

            List<WebElement> tinList= getWebElementsByXpath.apply(pageRepo.getHcoTinsOwned_TinURL_Lists().toString());
            List<WebElement> tinTpList= getWebElementsByXpath.apply(pageRepo.getHcoTinsOwned_TinTypeLists().toString());

            int listSize=tinList.size();
            System.out.println(listSize);
            for (int i = 0; i < listSize ; i++)
            {
                String act1=getNthWebElementText.apply(tinList, i),
                        act2=getNthWebElementText.apply(tinTpList, i);

                boolean matchFound=false;

                for(String ar[]:expectedRows)
                {
                    if(ar[0].equals(act1) && ar[1].equals(act2) )
                    {
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter! "+act1+"|");
            }

            WebElement nextPageBtn = pageRepo.getTinsOwnedPaginationButtonNext();
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getTinsOwnedErrorMsgNoNextPage();
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed())
                    search=false;
            }
            catch (NoSuchElementException e) {}
        }
    }

    //processException
    public static void collectFilterData_processException(String a1,String a2)
    {
        int index=-1, listSize=0;
        boolean searchRec=true;

        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);

        List<WebElement> pecList;
        List<WebElement> pecdTpList;

        WebElement setPageLimit100Btn = pageRepo.getProcessExceptionPaginationButton100();
        waitUntilClickable(driver,setPageLimit100Btn,20);
        jsClick(driver,setPageLimit100Btn);

        WebElement nextPageBtn;
        while(searchRec)
        {
            pecList= pageRepo.getProcessException_dataList_ProcessExceptionCode() ;
            pecdTpList= pageRepo.getProcessException_dataList_ProcessExceptionCodeDescription();
            listSize=pecList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(pecList,i,a1) &&
                                isListElementTxtContainsExpectedOrBlank.test(pecdTpList,i,a2)
                )
                {
                    String s[]={
                            pecList.get(i).getText(),
                            pecdTpList.get(i).getText()
                    };

                    expectedRows.add(s);
                }
            }
            if(searchRec) {
                nextPageBtn = pageRepo.getProcessExceptionPaginationButtonNext();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getProcessExceptionErrorMsgNoNextPage();
                    if(noNextPageErrorMsg.isDisplayed())
                        searchRec=false;
                }
                catch (NoSuchElementException e) {}
            }
        }
    }

    public static void enterFilterDate_processException(String a1,String a2)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        pageRepo.getProcessExceptionFilterInput_ProcessExceptionCode().sendKeys(a1);
        pageRepo.getProcessExceptionFilterInput_ProcessExceptionCodeDescription().sendKeys(a2);
    }

    public static void clickBtn_processException(String btnName)
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        WebElement btn=switch (btnName.toLowerCase())
        {
            case "apply filters"->pageRepo.getProcessExceptionApplyFiltersButton();
            case "show filters"->pageRepo.getProcessExceptionShowFiltersButton();
            case "clear filters"->pageRepo.getProcessExceptionClearFiltersButton();
            case "hide filters"->pageRepo.getProcessExceptionHideFiltersButton();
            default -> Assertions.fail("No Such Button Exist's  : "+btnName);
        };
        waitUntilClickable(driver,btn,20);
        btn.click();
    }

    public static void verifyFilter_processException()
    {
        hcoSummary_webElements pageRepo=new hcoSummary_webElements(driver);
        if(expectedRows.isEmpty())
        {

            try {
                WebElement noRecFoundMsg = pageRepo.getProcessException_errMsg_noResultFound();
                if (!noRecFoundMsg.isDisplayed())
                    Assertions.fail("No Proper Message Appear for Empty Search");
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
            return;
        }
        for(String ar[]:expectedRows)
        {
            String expected1=ar[0],expected2=ar[1];

            int listSize=0;
            boolean searchRec=true;

            List<WebElement> pecList;
            List<WebElement> pecdTpList;

            WebElement setPageLimit100Btn = pageRepo.getProcessExceptionPaginationButton100();
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                pecList= getWebElementsByXpath.apply(pageRepo.getProcessException_dataList_ProcessExceptionCode().toString()) ;
                pecdTpList= getWebElementsByXpath.apply(pageRepo.getProcessException_dataList_ProcessExceptionCodeDescription().toString());

                listSize=pecList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(pecList, i, expected1) &&
                            isListElementTxtEqualExpected.test(pecdTpList, i, expected2)
                    )
                    {
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {
                    nextPageBtn = pageRepo.getProcessExceptionPaginationButtonNext();
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getProcessExceptionErrorMsgNoNextPage();
                        if(noNextPageErrorMsg.isDisplayed())
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {}
                }
            }
        }
        boolean search=true;
        while(search){

            List<WebElement> pecList= getWebElementsByXpath.apply(pageRepo.getProcessException_dataList_ProcessExceptionCode().toString());
            List<WebElement> pecdTpList= getWebElementsByXpath.apply(pageRepo.getProcessException_dataList_ProcessExceptionCodeDescription().toString());


            int listSize=pecList.size();
            System.out.println(listSize);
            for (int i = 0; i < listSize ; i++)
            {
                String act1=getNthWebElementText.apply(pecList, i),
                        act2=getNthWebElementText.apply(pecdTpList, i);

                boolean matchFound=false;

                for(String ar[]:expectedRows)
                {
                    if(ar[0].equals(act1) && ar[1].equals(act2) )
                    {
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter! "+act1+"|"+act2+"|");
            }

            WebElement nextPageBtn = pageRepo.getProcessExceptionPaginationButtonNext();
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getProcessExceptionErrorMsgNoNextPage();
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed())
                    search=false;
            }
            catch (NoSuchElementException e) {}
        }
    }

    //sanctionData
    public static void collectFilterData_sanctionData(String a1, String a2, String a3, String a4, String a5, String a6, String a7, String a8, String a9, String a10, String a11, String a12, String a13, String a14, String a15, String a16, String a17)
    {
        int index = -1, listSize = 0;
        boolean searchRec = true;

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> a1List;
        List<WebElement> a2List;
        List<WebElement> a3List;
        List<WebElement> a4List;
        List<WebElement> a5List;
        List<WebElement> a6List;
        List<WebElement> a7List;
        List<WebElement> a8List;
        List<WebElement> a9List;
        List<WebElement> a10List;
        List<WebElement> a11List;
        List<WebElement> a12List;
        List<WebElement> a13List;
        List<WebElement> a14List;
        List<WebElement> a15List;
        List<WebElement> a16List;
        List<WebElement> a17List;

        List<WebElement> a14TTList;
        List<WebElement> a15TTList;

        WebElement setPageLimit100Btn = pageRepo.getSanctionDataPaginationButton100();
        waitUntilClickable(driver, setPageLimit100Btn, 20);
        jsClick(driver, setPageLimit100Btn);

        WebElement nextPageBtn;
        while (searchRec)
        {
            a1List = pageRepo.getSanctionData_dataList_SanctionIdentifier();
            a2List = pageRepo.getSanctionData_dataList_SanctionBoardCode();
            a3List = pageRepo.getSanctionData_dataList_SanctionBoardDescription();
            a4List = pageRepo.getSanctionData_dataList_SanctionStatus();
            a5List = pageRepo.getSanctionData_dataList_SanctionDescription();
            a6List = pageRepo.getSanctionData_dataList_SanctionStateProvinceCode();
            a7List = pageRepo.getSanctionData_dataList_SanctionSourceCode();
            a8List = pageRepo.getSanctionData_dataList_SanctionSourceDescription();
            a9List = pageRepo.getSanctionData_dataList_SanctionEffectiveDate();
            a10List = pageRepo.getSanctionData_dataList_EndOfLicenseIndicator();
            a11List = pageRepo.getSanctionData_dataList_SanctionEnteredDate();
            a12List = pageRepo.getSanctionData_dataList_EndSanctionDate();
            a13List = pageRepo.getSanctionData_dataList_SanctionFineAmount();
            a14List = pageRepo.getSanctionData_dataList_SanctionReasonText();
            a15List = pageRepo.getSanctionData_dataList_SanctionConditionText();
            a16List = pageRepo.getSanctionData_dataList_SanctionLastUpdatedDate();
            a17List = pageRepo.getSanctionData_dataList_LastUpdatedDate();

//            a14TTList = pageRepo.getSanctionData_dataList_SanctionReasonText_ToolTip();
//            a15TTList = pageRepo.getSanctionData_dataList_SanctionConditionText_ToolTip();
            listSize = a1List.size();
            for (int i = 0; i < listSize; i++)
            {
             /*   MouseActions.userMoveCursonTo(a14List.get(i));
                waitUntilVisible(driver,a14TTList.get(i),20);
                String txt14=a14TTList.get(i).getText();
                MouseActions.userMoveCursonTo(a15List.get(i));
                waitUntilVisible(driver,a15TTList.get(i),20);
                String txt15=a15TTList.get(i).getText();
                System.out.println(txt14+"\n"+txt15);*/
                if (
                        isListElementTxtContainsExpectedOrBlank.test(a1List,i,a1) &&
                                isListElementTxtContainsExpectedOrBlank.test(a2List,i,a2) &&
                                isListElementTxtContainsExpectedOrBlank.test(a3List,i,a3) &&
                                isListElementTxtContainsExpectedOrBlank.test(a4List,i,a4) &&
                                isListElementTxtContainsExpectedOrBlank.test(a5List,i,a5) &&
                                isListElementTxtContainsExpectedOrBlank.test(a6List,i,a6) &&
                                isListElementTxtContainsExpectedOrBlank.test(a7List,i,a7) &&
                                isListElementTxtContainsExpectedOrBlank.test(a8List,i,a8) &&
                                isListElementTxtContainsExpectedOrBlank.test(a9List,i,a9) &&
                                isListElementTxtContainsExpectedOrBlank.test(a10List,i,a10) &&
                                isListElementTxtContainsExpectedOrBlank.test(a11List,i,a11) &&
                                isListElementTxtContainsExpectedOrBlank.test(a12List,i,a12) &&
                                isListElementTxtContainsExpectedOrBlank.test(a13List,i,a13) &&
                                isListElementTxtContainsExpectedOrBlank.test(a14List,i,a14) &&
                                isListElementTxtContainsExpectedOrBlank.test(a15List,i,a15) &&
                                isListElementTxtContainsExpectedOrBlank.test(a16List,i,a16) &&
                                isListElementTxtContainsExpectedOrBlank.test(a17List,i,a17)
                )
                {
                    String s[] = {
                            a1List.get(i).getText(),
                            a2List.get(i).getText(),
                            a3List.get(i).getText(),
                            a4List.get(i).getText(),
                            a5List.get(i).getText(),
                            a6List.get(i).getText(),
                            a7List.get(i).getText(),
                            a8List.get(i).getText(),
                            a9List.get(i).getText(),
                            a10List.get(i).getText(),
                            a11List.get(i).getText(),
                            a12List.get(i).getText(),
                            a13List.get(i).getText(),
                            a14List.get(i).getText(),
                            a15List.get(i).getText(),
                            a16List.get(i).getText(),
                            a17List.get(i).getText()
                    };

                    expectedRows.add(s);
                }
            }
            if (searchRec) {
                nextPageBtn = pageRepo.getSanctionDataPaginationButtonNext();
                waitUntilClickable(driver, nextPageBtn, 20);
                nextPageBtn.click();
                try
                {
                    WebElement noNextPageErrorMsg = pageRepo.getSanctionDataErrorMsgNoNextPage();
                    if (noNextPageErrorMsg.isDisplayed())
                        searchRec = false;
                }
                catch (NoSuchElementException e) {}
            }
        }
    }

    public static void enterFilterDate_sanctionData(String a1, String a2, String a3, String a4, String a5, String a6, String a7, String a8, String a9, String a10, String a11, String a12, String a13, String a14, String a15, String a16, String a17)
    {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        pageRepo.getSanctionDataFilterInput_SanctionIdentifier().sendKeys(a1);
        pageRepo.getSanctionDataFilterInput_SanctionBoardCode().sendKeys(a2);
        pageRepo.getSanctionDataFilterInput_SanctionBoardDescription().sendKeys(a3);
        pageRepo.getSanctionDataFilterInput_SanctionStatus().sendKeys(a4);
        pageRepo.getSanctionDataFilterInput_SanctionDescription().sendKeys(a5);
        pageRepo.getSanctionDataFilterInput_SanctionStateProvinceCode().sendKeys(a6);
        pageRepo.getSanctionDataFilterInput_SanctionSourceCode().sendKeys(a7);
        pageRepo.getSanctionDataFilterInput_SanctionSourceDescription().sendKeys(a8);
        pageRepo.getSanctionDataFilterInput_SanctionEffectiveDate().sendKeys(a9);
        pageRepo.getSanctionDataFilterInput_EndOfLicenseIndicator().sendKeys(a10);
        pageRepo.getSanctionDataFilterInput_SanctionEnteredDate().sendKeys(a11);
        pageRepo.getSanctionDataFilterInput_EndSanctionDate().sendKeys(a12);
        pageRepo.getSanctionDataFilterInput_SanctionFineAmount().sendKeys(a13);
        pageRepo.getSanctionDataFilterInput_SanctionReasonText().sendKeys(a14);
        pageRepo.getSanctionDataFilterInput_SanctionConditionText().sendKeys(a15);
        pageRepo.getSanctionDataFilterInput_SanctionLastUpdatedDate().sendKeys(a16);
        pageRepo.getSanctionDataFilterInput_LastUpdatedDate().sendKeys(a17);
    }

    public static void clickBtn_sanctionData(String btnName)
    {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement btn = switch (btnName.toLowerCase())
        {
            case "apply filters" -> pageRepo.getSanctionDataApplyFiltersButton();
            case "show filters" -> pageRepo.getSanctionDataShowFiltersButton();
            case "clear filters" -> pageRepo.getSanctionDataClearFiltersButton();
            case "hide filters" -> pageRepo.getSanctionDataHideFiltersButton();
            default -> Assertions.fail("No Such Button Exist's  : " + btnName);
        };
        waitUntilClickable(driver, btn, 20);
        btn.click();
    }

    public static void verifyFilter_sanctionData()
    {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        if (expectedRows.isEmpty())
        {

            try {
                WebElement noRecFoundMsg = pageRepo.getSanctionData_errMsg_noResultFound();
                if (!noRecFoundMsg.isDisplayed())
                    Assertions.fail("No Proper Message Appear for Empty Search");
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
            return;
        }
        for (String ar[] : expectedRows)
        {
            String expected1 = ar[0], expected2 = ar[1], expected3 = ar[2],
                    expected4 = ar[3], expected5 = ar[4], expected6 = ar[5],
                    expected7 = ar[6], expected8 = ar[7], expected9 = ar[8],
                    expected10 = ar[9], expected11 = ar[10], expected12 = ar[11],
                    expected13 = ar[12], expected14 = ar[13], expected15 = ar[14],
                    expected16 = ar[15], expected17 = ar[16];;

            int listSize = 0;
            boolean searchRec = true;

            List<WebElement> a1List;
            List<WebElement> a2List;
            List<WebElement> a3List;
            List<WebElement> a4List;
            List<WebElement> a5List;
            List<WebElement> a6List;
            List<WebElement> a7List;
            List<WebElement> a8List;
            List<WebElement> a9List;
            List<WebElement> a10List;
            List<WebElement> a11List;
            List<WebElement> a12List;
            List<WebElement> a13List;
            List<WebElement> a14List;
            List<WebElement> a15List;
            List<WebElement> a16List;
            List<WebElement> a17List;

            WebElement setPageLimit100Btn = pageRepo.getSanctionDataPaginationButton100();
            waitUntilClickable(driver, setPageLimit100Btn, 20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while (searchRec)
            {
                a1List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionIdentifier().toString());
                a2List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionBoardCode().toString());
                a3List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionBoardDescription().toString());
                a4List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionStatus().toString());
                a5List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionDescription().toString());
                a6List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionStateProvinceCode().toString());
                a7List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionSourceCode().toString());
                a8List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionSourceDescription().toString());
                a9List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionEffectiveDate().toString());
                a10List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_EndOfLicenseIndicator().toString());
                a11List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionEnteredDate().toString());
                a12List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_EndSanctionDate().toString());
                a13List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionFineAmount().toString());
                a14List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionReasonText().toString());
                a15List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionConditionText().toString());
                a16List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionLastUpdatedDate().toString());
                a17List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_LastUpdatedDate().toString());
                listSize = a1List.size();
                for (int i = 0; i < listSize; i++)
                {
                    System.out.println(a14List.get(i).getText().equals(expected14));
                    System.out.println(a15List.get(i).getText().equals(expected15));
                    System.out.println(a14List.get(i).getText());
                    System.out.println(expected14);
                    System.out.println(a15List.get(i).getText());
                    System.out.println(expected15);
                    if (isListElementTxtEqualExpected.test(a1List, i, expected1) &&
                            isListElementTxtEqualExpected.test(a2List, i, expected2) &&
                            isListElementTxtEqualExpected.test(a3List, i, expected3) &&
                            isListElementTxtEqualExpected.test(a4List, i, expected4) &&
                            isListElementTxtEqualExpected.test(a5List, i, expected5) &&
                            isListElementTxtEqualExpected.test(a6List, i, expected6) &&
                            isListElementTxtEqualExpected.test(a7List, i, expected7) &&
                            isListElementTxtEqualExpected.test(a8List, i, expected8) &&
                            isListElementTxtEqualExpected.test(a9List, i, expected9) &&
                            isListElementTxtEqualExpected.test(a10List, i, expected10) &&
                            isListElementTxtEqualExpected.test(a11List, i, expected11) &&
                            isListElementTxtEqualExpected.test(a12List, i, expected12) &&
                            isListElementTxtEqualExpected.test(a13List, i, expected13) &&
                            isListElementTxtEqualExpected.test(a14List, i, expected14) &&
                            isListElementTxtEqualExpected.test(a15List, i, expected15) &&
                            isListElementTxtEqualExpected.test(a16List, i, expected16) &&
                            isListElementTxtEqualExpected.test(a17List, i, expected17)
                    )
                    {
                        searchRec = false;
                        break;
                    }
                }
                if (searchRec) {
                    nextPageBtn = pageRepo.getSanctionDataPaginationButtonNext();
                    waitUntilClickable(driver, nextPageBtn, 20);
                    nextPageBtn.click();
                    try
                    {
                        WebElement noNextPageErrorMsg = pageRepo.getSanctionDataErrorMsgNoNextPage();
                        if (noNextPageErrorMsg.isDisplayed())
                            Assertions.fail("Expected Filter Record Not Found");
                    }
                    catch (NoSuchElementException e) {}
                }
            }
        }
        boolean search = true;
        while (search) {

            List<WebElement> a1List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionIdentifier().toString());
            List<WebElement> a2List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionBoardCode().toString());
            List<WebElement> a3List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionBoardDescription().toString());
            List<WebElement> a4List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionStatus().toString());
            List<WebElement>  a5List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionDescription().toString());
            List<WebElement> a6List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionStateProvinceCode().toString());
            List<WebElement> a7List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionSourceCode().toString());
            List<WebElement> a8List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionSourceDescription().toString());
            List<WebElement> a9List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionEffectiveDate().toString());
            List<WebElement> a10List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_EndOfLicenseIndicator().toString());
            List<WebElement> a11List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionEnteredDate().toString());
            List<WebElement> a12List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_EndSanctionDate().toString());
            List<WebElement> a13List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionFineAmount().toString());
            List<WebElement> a14List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionReasonText().toString());
            List<WebElement> a15List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionConditionText().toString());
            List<WebElement> a16List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_SanctionLastUpdatedDate().toString());
            List<WebElement> a17List = getWebElementsByXpath.apply(pageRepo.getSanctionData_dataList_LastUpdatedDate().toString());
            int listSize = a1List.size();
            System.out.println(listSize);
            for (int i = 0; i < listSize; i++)
            {
                String act1 = getNthWebElementText.apply(a1List, i),
                        act2 = getNthWebElementText.apply(a2List, i),
                        act3 = getNthWebElementText.apply(a3List, i),
                        act4 = getNthWebElementText.apply(a4List, i),
                        act5 = getNthWebElementText.apply(a5List, i),
                        act6 = getNthWebElementText.apply(a6List, i),
                        act7 = getNthWebElementText.apply(a7List, i),
                        act8 = getNthWebElementText.apply(a8List, i),
                        act9 = getNthWebElementText.apply(a9List, i),
                        act10 = getNthWebElementText.apply(a10List, i),
                        act11 = getNthWebElementText.apply(a11List, i),
                        act12 = getNthWebElementText.apply(a12List, i),
                        act13 = getNthWebElementText.apply(a13List, i),
                        act14 = getNthWebElementText.apply(a14List, i),
                        act15 = getNthWebElementText.apply(a15List, i),
                        act16 = getNthWebElementText.apply(a16List, i),
                        act17 = getNthWebElementText.apply(a17List, i);

                boolean matchFound = false;

                for (String ar[] : expectedRows)
                {
                    if (ar[0].equals(act1) && ar[1].equals(act2) && ar[2].equals(act3)
                            && ar[3].equals(act4) && ar[4].equals(act5)
                            && ar[5].equals(act6) && ar[6].equals(act7)
                            && ar[7].equals(act8) && ar[8].equals(act9)
                            && ar[9].equals(act10) && ar[10].equals(act11)
                            && ar[11].equals(act12) && ar[12].equals(act13)
                            && ar[13].equals(act14) && ar[14].equals(act15)
                            && ar[15].equals(act16) && ar[16].equals(act17))
                    {
                        matchFound = true;
                        break;
                    }
                }
                if (!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter! " + act1 + "|" + act2 + "|" + act3 + "|" + act4 + "|" + act5 + "|" + act6 + "|" + act7 + "|" + act8 + "|" + act9 + "|" + act10 + "|" + act11 + "|" + act12 + "|" + act13 + "|" + act14 + "|" + act15 + "|" + act16 + "|" + act17 + "|");
            }

            WebElement nextPageBtn = pageRepo.getSanctionDataPaginationButtonNext();
            waitUntilClickable(driver, nextPageBtn, 20);
            nextPageBtn.click();
            try
            {
                WebElement noNextPageErrorMsg = pageRepo.getSanctionDataErrorMsgNoNextPage();
                waitUntilVisible(driver, noNextPageErrorMsg, 20);
                if (noNextPageErrorMsg.isDisplayed())
                    search = false;
            }
            catch (NoSuchElementException e) {}
        }
    }

    //Sorting
    // Name Details Section
    public static void setRecordLimitHCOSummaryNameDetailsSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getNameDetails_setPageLimit_100_btn();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getNameDetails_setPageLimit_50_btn();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getNameDetails_setPageLimit_25_btn();
        else
            sizeBtn = pageRepo.getNameDetails_setPageLimit_10_btn();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_nameDetails(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Name Usage Type"))
            sortBtn = pageRepo.getNameDetailsSortBtn_NameUsageType();
        else if (sortColumn.equalsIgnoreCase("Organization Name"))
            sortBtn = pageRepo.getNameDetailsSortBtn_OrganizationName();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getNameDetailsSortBtn_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getNameDetailsSortBtn_CancelDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated Date"))
            sortBtn = pageRepo.getNameDetailsSortBtn_LastUpdatedDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated User"))
            sortBtn = pageRepo.getNameDetailsSortBtn_LastUpdatedUser();
        else
            Assertions.fail("No Such Column Exists");
        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_nameDetails(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        String sortListXpath = null;
        if (sortedColumn.equalsIgnoreCase("Name Usage Type"))
            sortListXpath = pageRepo.getNameDetailsNameUsageType_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Organization Name"))
            sortListXpath = pageRepo.getNameDetailsOrganizationName_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortListXpath = pageRepo.getNameDetails_effDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortListXpath = pageRepo.getNameDetails_cancelDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Last Updated Date"))
            sortListXpath = pageRepo.getNameDetails_lastUpdateDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Last Updated User"))
            sortListXpath = pageRepo.getNameDetails_lastUpdateUser_listXpath();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }

    // Alternate Name Details Section
    public static void setRecordLimitHCOSummaryAltNameDetailsSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getAltNameDetailsPageLimit_100_Btn();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getAltNameDetailsPageLimit_50_Btn();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getAltNameDetailsPageLimit_25_Btn();
        else
            sizeBtn = pageRepo.getAltNameDetailsPageLimit_10_Btn();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_altNameDetails(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Name Usage Type"))
            sortBtn = pageRepo.getAltNameDetailsSortBtn_NameUsageType();
        else if (sortColumn.equalsIgnoreCase("Organization Name"))
            sortBtn = pageRepo.getAltNameDetailsSortBtn_OrganizationName();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getAltNameDetailsSortBtn_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getAltNameDetailsSortBtn_CancelDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated Date"))
            sortBtn = pageRepo.getAltNameDetailsSortBtn_LastUpdatedDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated User"))
            sortBtn = pageRepo.getAltNameDetailsSortBtn_LastUpdatedUser();
        else
            Assertions.fail("No Such Column Exists");


        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_altNameDetails(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        String sortListXpath = null;
        if (sortedColumn.equalsIgnoreCase("Name Usage Type"))
            sortListXpath = pageRepo.getAltNameDetailsNameUsageType_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Organization Name"))
            sortListXpath = pageRepo.getAltNameDetailsOrgName_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortListXpath = pageRepo.getAltNameDetailsEffectiveDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortListXpath = pageRepo.getAltNameDetailsCancelDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Last Updated Date"))
            sortListXpath = pageRepo.getAltNameDetailsLastUpdateDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Last Updated User"))
            sortListXpath = pageRepo.getAltNameDetailsLastUpdateUser_listXpath();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    // NPI Details Section
    public static void setRecordLimitHCOSummaryNpiDetailsSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getNPIDetails_Pagination_setLimit_100_Btn();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getNPIDetails_Pagination_setLimit_50_Btn();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getNPIDetails_Pagination_setLimit_25_Btn();
        else
            sizeBtn = pageRepo.getNPIDetails_Pagination_setLimit_10_Btn();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_npiDetails(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("National Provider Identifier"))
            sortBtn = pageRepo.getNPIDetailsSortButton_NationalProviderIdentifier();
        else if (sortColumn.equalsIgnoreCase("NPI Status"))
            sortBtn = pageRepo.getNPIDetailsSortButton_NPIStatus();
        else if (sortColumn.equalsIgnoreCase("NPI Source Type Code"))
            sortBtn = pageRepo.getNPIDetailsSortButton_NPISourceTypeCode();
        else if (sortColumn.equalsIgnoreCase("NPI Start Date"))
            sortBtn = pageRepo.getNPIDetailsSortButton_NPIStartDate();
        else if (sortColumn.equalsIgnoreCase("NPI Cancel Date"))
            sortBtn = pageRepo.getNPIDetailsSortButton_NPICancelDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated Date"))
            sortBtn = pageRepo.getNPIDetailsSortButton_LastUpdatedDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated User"))
            sortBtn = pageRepo.getNPIDetailsSortButton_LastUpdatedUser();
        else
            Assertions.fail("No Such Column Exists");
        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_npiDetails(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        String sortListXpath = null;
        if (sortedColumn.equalsIgnoreCase("National Provider Identifier"))
            sortListXpath = pageRepo.getNPIDetailsNpi_listXpath();
        else if (sortedColumn.equalsIgnoreCase("NPI Status"))
            sortListXpath = pageRepo.getNPIDetailsNpiStatus_listXpath();
        else if (sortedColumn.equalsIgnoreCase("NPI Source Type Code"))
            sortListXpath = pageRepo.getNPIDetailsNpiSourceCodeType_listXpath();
        else if (sortedColumn.equalsIgnoreCase("NPI Start Date"))
            sortListXpath = pageRepo.getNPIDetailsNpiStartDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("NPI Cancel Date"))
            sortListXpath = pageRepo.getNPIDetailsNpiCancelDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Last Updated Date"))
            sortListXpath = pageRepo.getNPIDetailsLastUpdatedDate_listXpath();
        else if (sortedColumn.equalsIgnoreCase("Last Updated User"))
            sortListXpath = pageRepo.getNPIDetailsLastUpdateUser_listXpath();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    // NICE Alternate Identifiers Section
    public static void setRecordLimitHCOSummaryNiceAlternateIdentifiersSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getNiceAltId_Pagination_setLimit100Btn();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getNiceAltId_Pagination_setLimit50Btn();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getNiceAltId_Pagination_setLimit25Btn();
        else
            sizeBtn = pageRepo.getNiceAltId_Pagination_setLimit10Btn();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_niceAlternateIdentifiers(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Group Id"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_GroupId();
        else if (sortColumn.equalsIgnoreCase("Facility Id"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_FacilityId();
        else if (sortColumn.equalsIgnoreCase("Group Type"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_GroupType();
        else if (sortColumn.equalsIgnoreCase("Group Name"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_GroupName();
        else if (sortColumn.equalsIgnoreCase("Facility Name"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_FacilityName();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_CancelDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Reason"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_CancelReason();
        else if (sortColumn.equalsIgnoreCase("Last Update Date"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_LastUpdateDate();
        else if (sortColumn.equalsIgnoreCase("Last Update User"))
            sortBtn = pageRepo.getNiceAltId_HCO_sortBtn_LastUpdateUser();
        else
            Assertions.fail("No Such Column Exists");

        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_niceAlternateIdentifiers(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        String sortListXpath = null;
        if (sortedColumn.equalsIgnoreCase("Group Id"))
            sortListXpath = pageRepo.getNiceAltId_HCO_GrpId_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Facility Id"))
            sortListXpath = pageRepo.getNiceAltId_HCO_FacId_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Group Type"))
            sortListXpath = pageRepo.getNiceAltId_HCO_GroupType_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Group Name"))
            sortListXpath = pageRepo.getNiceAltId_HCO_GroupName_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Facility Name"))
            sortListXpath = pageRepo.getNiceAltId_HCO_FacName_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortListXpath = pageRepo.getNiceAltId_HCO_EffDate_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortListXpath = pageRepo.getNiceAltId_HCO_CancelDate_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Cancel Reason"))
            sortListXpath = pageRepo.getNiceAltId_HCO_CancelReason_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Last Update Date"))
            sortListXpath = pageRepo.getNiceAltId_HCO_LastUpdateDate_List_Xpath();
        else if (sortedColumn.equalsIgnoreCase("Last Update User"))
            sortListXpath = pageRepo.getNiceAltId_HCO_LastUpdateUser_List_Xpath();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    //Credential Details Section
    public static void setRecordLimitHCOSummaryCredentialDetailsSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getCredentialDetailsPaginationButton100();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getCredentialDetailsPaginationButton50();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getCredentialDetailsPaginationButton25();
        else
            sizeBtn = pageRepo.getCredentialDetailsPaginationButton10();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }


    public static void sortColumn_HcoSummary_credentialDetails(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Credential Type"))
            sortBtn = pageRepo.getCredentialDetailsSortButton_CredentialType();
        else if (sortColumn.equalsIgnoreCase("Status Effective Start Date"))
            sortBtn = pageRepo.getCredentialDetailsSortButton_StatusEffectiveStartDate();
        else if (sortColumn.equalsIgnoreCase("Status Effective End Date"))
            sortBtn = pageRepo.getCredentialDetailsSortButton_StatusEffectiveEndDate();
        else if (sortColumn.equalsIgnoreCase("Original Credential Start Date"))
            sortBtn = pageRepo.getCredentialDetailsSortButton_OriginalCredentialStartDate();
        else if (sortColumn.equalsIgnoreCase("Recredential Date"))
            sortBtn = pageRepo.getCredentialDetailsSortButton_RecredentialDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated Date"))
            sortBtn = pageRepo.getCredentialDetailsSortButton_LastUpdatedDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated User"))
            sortBtn = pageRepo.getCredentialDetailsSortButton_LastUpdatedUser();
        else
            Assertions.fail("No Such Column Exists");

        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_credentialDetails(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> sortedList=null;
        if (sortedColumn.equalsIgnoreCase("Credential Type"))
            sortedList = pageRepo.getCredentialDetails_dataList_CredentialType();
        else if (sortedColumn.equalsIgnoreCase("Status Effective Start Date"))
            sortedList = pageRepo.getCredentialDetails_dataList_StatusEffectiveStartDate();
        else if (sortedColumn.equalsIgnoreCase("Status Effective End Date"))
            sortedList = pageRepo.getCredentialDetails_dataList_StatusEffectiveEndDate();
        else if (sortedColumn.equalsIgnoreCase("Original Credential Start Date"))
            sortedList = pageRepo.getCredentialDetails_dataList_OriginalCredentialStartDate();
        else if (sortedColumn.equalsIgnoreCase("Recredential Date"))
            sortedList = pageRepo.getCredentialDetails_dataList_RecredentialDate();
        else if (sortedColumn.equalsIgnoreCase("Last Updated Date"))
            sortedList = pageRepo.getCredentialDetails_dataList_LastUpdatedDate();
        else if (sortedColumn.equalsIgnoreCase("Last Updated User"))
            sortedList = pageRepo.getCredentialDetails_dataList_LastUpdatedUser();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }

    // Identification Details Section
    public static void setRecordLimitHCOSummaryIdentificationDetailsSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getIdentificationDetailsPaginationButton100();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getIdentificationDetailsPaginationButton50();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getIdentificationDetailsPaginationButton25();
        else
            sizeBtn = pageRepo.getIdentificationDetailsPaginationButton10();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_identificationDetails(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Identification Type"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_IdentificationType();
        else if (sortColumn.equalsIgnoreCase("Identification Number"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_IdentificationNumber();
        else if (sortColumn.equalsIgnoreCase("Identification Status Type"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_IdentificationStatusType();
        else if (sortColumn.equalsIgnoreCase("Identification Expiry Date"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_IdentificationExpiryDate();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_CancelDate();
        else if (sortColumn.equalsIgnoreCase("Identification Issue Location"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_IdentificationIssueLocation();
        else if (sortColumn.equalsIgnoreCase("Source Identifier Value"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_SourceIdentifierValue();
        else if (sortColumn.equalsIgnoreCase("Last Updated Date"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_LastUpdatedDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated User"))
            sortBtn = pageRepo.getIdentificationDetailsSortButton_LastUpdatedUser();
        else
            Assertions.fail("No Such Column Exists");

        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_identificationDetails(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> sortedList = null;

        if (sortedColumn.equalsIgnoreCase("Identification Type"))
            sortedList = pageRepo.getIdentificationDetails_dataList_IdentificationType();
        else if (sortedColumn.equalsIgnoreCase("Identification Number"))
            sortedList = pageRepo.getIdentificationDetails_dataList_IdentificationNumber();
        else if (sortedColumn.equalsIgnoreCase("Identification Status Type"))
            sortedList = pageRepo.getIdentificationDetails_dataList_IdentificationStatusType();
        else if (sortedColumn.equalsIgnoreCase("Identification Expiry Date"))
            sortedList = pageRepo.getIdentificationDetails_dataList_IdentificationExpiryDate();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortedList = pageRepo.getIdentificationDetails_dataList_EffectiveDate();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortedList = pageRepo.getIdentificationDetails_dataList_CancelDate();
        else if (sortedColumn.equalsIgnoreCase("Identification Issue Location"))
            sortedList = pageRepo.getIdentificationDetails_dataList_IdentificationIssueLocation();
        else if (sortedColumn.equalsIgnoreCase("Source Identifier Value"))
            sortedList = pageRepo.getIdentificationDetails_dataList_SourceIdentifierValue();
        else if (sortedColumn.equalsIgnoreCase("Last Updated Date"))
            sortedList = pageRepo.getIdentificationDetails_dataList_LastUpdatedDate();
        else if (sortedColumn.equalsIgnoreCase("Last Updated User"))
            sortedList = pageRepo.getIdentificationDetails_dataList_LastUpdatedUser();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");
        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }

    // Electronic Communications Section
    public static void setRecordLimitHCOSummaryElectronicCommunicationsSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getElectronicCommunicationsPaginationButton100();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getElectronicCommunicationsPaginationButton50();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getElectronicCommunicationsPaginationButton25();
        else
            sizeBtn = pageRepo.getElectronicCommunicationsPaginationButton10();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_electronicCommunications(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Communication Type"))
            sortBtn = pageRepo.getElectronicCommunicationsSortButton_CommunicationType();
        else if (sortColumn.equalsIgnoreCase("Communication Status"))
            sortBtn = pageRepo.getElectronicCommunicationsSortButton_CommunicationStatus();
        else if (sortColumn.equalsIgnoreCase("Email/Web Address"))
            sortBtn = pageRepo.getElectronicCommunicationsSortButton_EmailWebAddress();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getElectronicCommunicationsSortButton_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getElectronicCommunicationsSortButton_CancelDate();
        else if (sortColumn.equalsIgnoreCase("Last Update Date"))
            sortBtn = pageRepo.getElectronicCommunicationsSortButton_LastUpdateDate();
        else if (sortColumn.equalsIgnoreCase("Last Update User"))
            sortBtn = pageRepo.getElectronicCommunicationsSortButton_LastUpdateUser();
        else
            Assertions.fail("No Such Column Exists");


        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_electronicCommunications(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> sortedList = null;

        if (sortedColumn.equalsIgnoreCase("Communication Type"))
            sortedList = pageRepo.getElectronicCommunications_dataList_CommunicationType();
        else if (sortedColumn.equalsIgnoreCase("Communication Status"))
            sortedList = pageRepo.getElectronicCommunications_dataList_CommunicationStatus();
        else if (sortedColumn.equalsIgnoreCase("Email/Web Address"))
            sortedList = pageRepo.getElectronicCommunications_dataList_EmailWebAddress();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortedList = pageRepo.getElectronicCommunications_dataList_EffectiveDate();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortedList = pageRepo.getElectronicCommunications_dataList_CancelDate();
        else if (sortedColumn.equalsIgnoreCase("Last Update Date"))
            sortedList = pageRepo.getElectronicCommunications_dataList_LastUpdateDate();
        else if (sortedColumn.equalsIgnoreCase("Last Update User"))
            sortedList = pageRepo.getElectronicCommunications_dataList_LastUpdateUser();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");
        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    // TINs Used Section
    public static void setRecordLimitHCOSummaryTinsUsedSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getTinsUsedPaginationButton100();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getTinsUsedPaginationButton50();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getTinsUsedPaginationButton25();
        else
            sizeBtn = pageRepo.getTinsUsedPaginationButton10();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_tinsUsed(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Tax Id"))
            sortBtn = pageRepo.getTinsUsedSortButton_TinURL();
        else if (sortColumn.equalsIgnoreCase("Tax Id Type"))
            sortBtn = pageRepo.getTinsUsedSortButton_TinType();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getTinsUsedSortButton_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getTinsUsedSortButton_CancelDate();
        else if (sortColumn.equalsIgnoreCase("SP RelationShip Key"))
            sortBtn = pageRepo.getTinsUsedSortButton_SPRelationShipKey();

        else
            Assertions.fail("No Such Column Exists");

        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_tinsUsed(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> sortedList = null;

        if (sortedColumn.equalsIgnoreCase("Tax Id"))
            sortedList = pageRepo.getHcoTinsUsed_TinURL_Lists();
        else if (sortedColumn.equalsIgnoreCase("Tax Id Type"))
            sortedList = pageRepo.getHcoTinsUsed_TinTypeLists();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortedList = pageRepo.getHcoTinsUsed_dataLists_effDt();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortedList = pageRepo.getHcoTinsUsed_dataLists_canDt();
        else if (sortedColumn.equalsIgnoreCase("SP RelationShip Key"))
            sortedList = pageRepo.getHcoTinsUsed_dataLists_SPRelationShipKey();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    // TINs Owned Section
    public static void setRecordLimitHCOSummaryTinsOwnedSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getTinsOwnedPaginationButton100();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getTinsOwnedPaginationButton50();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getTinsOwnedPaginationButton25();
        else
            sizeBtn = pageRepo.getTinsOwnedPaginationButton10();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_tinsOwned(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Tax Id"))
            sortBtn = pageRepo.getTinsOwnedSortButton_TinURL();
        else if (sortColumn.equalsIgnoreCase("Tax Id Type"))
            sortBtn = pageRepo.getTinsOwnedSortButton_TinType();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getTinsOwnedSortButton_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getTinsOwnedSortButton_CancelDate();
        else
            Assertions.fail("No Such Column Exists");

        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_tinsOwned(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> sortedList = null;

        if (sortedColumn.equalsIgnoreCase("Tax Id"))
            sortedList = pageRepo.getHcoTinsOwned_TinURL_Lists();
        else if (sortedColumn.equalsIgnoreCase("Tax Id Type"))
            sortedList = pageRepo.getHcoTinsOwned_TinTypeLists();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortedList = pageRepo.getHcoTinsOwned_dataLists_effDt();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortedList = pageRepo.getHcoTinsOwned_dataLists_canDt();

        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    // Process Exception Section
    public static void setRecordLimitHCOSummaryProcessExceptionSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getProcessExceptionPaginationButton100();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getProcessExceptionPaginationButton50();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getProcessExceptionPaginationButton25();
        else
            sizeBtn = pageRepo.getProcessExceptionPaginationButton10();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_processException(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Process Exception Code"))
            sortBtn = pageRepo.getProcessExceptionSortButton_ProcessExceptionCode();
        else if (sortColumn.equalsIgnoreCase("Process Exception Code Description"))
            sortBtn = pageRepo.getProcessExceptionSortButton_ProcessExceptionCodeDescription();
        else if (sortColumn.equalsIgnoreCase("Process Exception Effective Date"))
            sortBtn = pageRepo.getProcessExceptionSortButton_ProcessExceptionEffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Process Exception Cancel Date"))
            sortBtn = pageRepo.getProcessExceptionSortButton_ProcessExceptionCancelDate();
        else if (sortColumn.equalsIgnoreCase("Last Update Date"))
            sortBtn = pageRepo.getProcessExceptionSortButton_LastUpdateDate();
        else
            Assertions.fail("No Such Column Exists");

        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_processException(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> sortedList = null;

        if (sortedColumn.equalsIgnoreCase("Process Exception Code"))
            sortedList = pageRepo.getProcessException_dataList_ProcessExceptionCode();
        else if (sortedColumn.equalsIgnoreCase("Process Exception Code Description"))
            sortedList = pageRepo.getProcessException_dataList_ProcessExceptionCodeDescription();
        else if (sortedColumn.equalsIgnoreCase("Process Exception Effective Date"))
            sortedList = pageRepo.getProcessException_dataList_ProcessExceptionEffectiveDate();
        else if (sortedColumn.equalsIgnoreCase("Process Exception Cancel Date"))
            sortedList = pageRepo.getProcessException_dataList_ProcessExceptionCancelDate();
        else if (sortedColumn.equalsIgnoreCase("Last Update Date"))
            sortedList = pageRepo.getProcessException_dataList_LastUpdateDate();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");
        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    // Sanction Data Section
    public static void setRecordLimitHCOSummarySanctionDataSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn=null;
        if (size.equals("100"))
            sizeBtn = pageRepo.getSanctionDataPaginationButton100();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getSanctionDataPaginationButton50();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getSanctionDataPaginationButton25();
        else
            sizeBtn = pageRepo.getSanctionDataPaginationButton10();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_sanctionData(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Sanction Identifier"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionIdentifier();
        else if (sortColumn.equalsIgnoreCase("Sanction Board Code"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionBoardCode();
        else if (sortColumn.equalsIgnoreCase("Sanction Board Description"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionBoardDescription();
        else if (sortColumn.equalsIgnoreCase("Sanction Status"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionStatus();
        else if (sortColumn.equalsIgnoreCase("Sanction Description"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionDescription();
        else if (sortColumn.equalsIgnoreCase("Sanction State Province Code"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionStateProvinceCode();
        else if (sortColumn.equalsIgnoreCase("Sanction Source Code"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionSourceCode();
        else if (sortColumn.equalsIgnoreCase("Sanction Source Description"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionSourceDescription();
        else if (sortColumn.equalsIgnoreCase("Sanction Effective Date"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionEffectiveDate();
        else if (sortColumn.equalsIgnoreCase("End Of License Indicator"))
            sortBtn = pageRepo.getSanctionDataSortButton_EndOfLicenseIndicator();
        else if (sortColumn.equalsIgnoreCase("Sanction Entered Date"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionEnteredDate();
        else if (sortColumn.equalsIgnoreCase("End Sanction Date"))
            sortBtn = pageRepo.getSanctionDataSortButton_EndSanctionDate();
        else if (sortColumn.equalsIgnoreCase("Sanction Fine Amount"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionFineAmount();
        else if (sortColumn.equalsIgnoreCase("Sanction Reason Text"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionReasonText();
        else if (sortColumn.equalsIgnoreCase("Sanction Condition Text"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionConditionText();
        else if (sortColumn.equalsIgnoreCase("Sanction Last Updated Date"))
            sortBtn = pageRepo.getSanctionDataSortButton_SanctionLastUpdatedDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated Date"))
            sortBtn = pageRepo.getSanctionDataSortButton_LastUpdatedDate();
        else
            Assertions.fail("No Such Column Exists");

        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_sanctionData(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> sortedList = null;

        if (sortedColumn.equalsIgnoreCase("Sanction Identifier"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionIdentifier();
        else if (sortedColumn.equalsIgnoreCase("Sanction Board Code"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionBoardCode();
        else if (sortedColumn.equalsIgnoreCase("Sanction Board Description"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionBoardDescription();
        else if (sortedColumn.equalsIgnoreCase("Sanction Status"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionStatus();
        else if (sortedColumn.equalsIgnoreCase("Sanction Description"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionDescription();
        else if (sortedColumn.equalsIgnoreCase("Sanction State Province Code"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionStateProvinceCode();
        else if (sortedColumn.equalsIgnoreCase("Sanction Source Code"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionSourceCode();
        else if (sortedColumn.equalsIgnoreCase("Sanction Source Description"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionSourceDescription();
        else if (sortedColumn.equalsIgnoreCase("Sanction Effective Date"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionEffectiveDate();
        else if (sortedColumn.equalsIgnoreCase("End Of License Indicator"))
            sortedList = pageRepo.getSanctionData_dataList_EndOfLicenseIndicator();
        else if (sortedColumn.equalsIgnoreCase("Sanction Entered Date"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionEnteredDate();
        else if (sortedColumn.equalsIgnoreCase("End Sanction Date"))
            sortedList = pageRepo.getSanctionData_dataList_EndSanctionDate();
        else if (sortedColumn.equalsIgnoreCase("Sanction Fine Amount"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionFineAmount();
        else if (sortedColumn.equalsIgnoreCase("Sanction Reason Text"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionReasonText();
        else if (sortedColumn.equalsIgnoreCase("Sanction Condition Text"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionConditionText();
        else if (sortedColumn.equalsIgnoreCase("Sanction Last Updated Date"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionLastUpdatedDate();
        else if (sortedColumn.equalsIgnoreCase("Last Updated Date"))
            sortedList = pageRepo.getSanctionData_dataList_SanctionLastUpdatedDate();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else{
            if(!SortingUtilities.isSortedDates(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }

    }

    //Taxonomy Details
    public static void setRecordLimitHCOSummaryTaxonomyDetailsSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getTaxonomyDetails_hco_level1_setLimit100Btn();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getTaxonomyDetails_hco_level1_setLimit50Btn();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getTaxonomyDetails_hco_level1_setLimit25Btn();
        else
            sizeBtn = pageRepo.getTaxonomyDetails_hco_level1_setLimit10Btn();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_taxonomyDetails(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Provider Type Code"))
            sortBtn = pageRepo.getTaxonomyDetailsSortBtn_ProviderTypeCode();
        else if (sortColumn.equalsIgnoreCase("Provider Type Description"))
            sortBtn = pageRepo.getTaxonomyDetailsSortBtn_ProviderTypeDescription();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getTaxonomyDetailsSortBtn_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getTaxonomyDetailsSortBtn_CancelDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated Date"))
            sortBtn = pageRepo.getTaxonomyDetailsSortBtn_LastUpdatedDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated User"))
            sortBtn = pageRepo.getTaxonomyDetailsSortBtn_LastUpdatedUser();
        else
            Assertions.fail("No Such Column Exists");
        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_taxonomyDetails(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        String sortListXpath = null;
        if (sortedColumn.equalsIgnoreCase("Provider Type Code"))
            sortListXpath = pageRepo.getTaxonomyDetails_hco_level1_provTypeCodeList();
        else if (sortedColumn.equalsIgnoreCase("Provider Type Description"))
            sortListXpath = pageRepo.getTaxonomyDetails_hco_level1_provTypeDescList();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortListXpath = pageRepo.getTaxonomyDetails_hco_level1_effDateList();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortListXpath = pageRepo.getTaxonomyDetails_hco_level1_cancelDateList();
        else if (sortedColumn.equalsIgnoreCase("Last Updated Date"))
            sortListXpath = pageRepo.getTaxonomyDetails_hco_level1_lastUpdateDateList();
        else if (sortedColumn.equalsIgnoreCase("Last Updated User"))
            sortListXpath = pageRepo.getTaxonomyDetails_hco_level1_lastUpdateUserList();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

        if (!sortedColumn.toLowerCase().contains(" date")) {
            if (!SortingUtilities.isSortedStrings(sortedList, order))
                Assertions.fail("Something went wrong! Sorting didn't happen properly for column: " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }

    }
    //Taxonomy By Business Segment
    public static void setRecordLimitHCOSummaryTaxonomyByBusinessSegmentSection(String size) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sizeBtn;
        if (size.equals("100"))
            sizeBtn = pageRepo.getTaxonomyByBusinessSegmentPaginationButton100();
        else if (size.equals("50"))
            sizeBtn = pageRepo.getTaxonomyByBusinessSegmentPaginationButton50();
        else if (size.equals("25"))
            sizeBtn = pageRepo.getTaxonomyByBusinessSegmentPaginationButton25();
        else
            sizeBtn = pageRepo.getTaxonomyByBusinessSegmentPaginationButton10();
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void sortColumn_HcoSummary_taxonomyByBusinessSegment(String clickType, String sortColumn) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        WebElement sortBtn = null;
        if (sortColumn.equalsIgnoreCase("Business Segment Code"))
            sortBtn = pageRepo.getTaxonomyByBusinessSegmentSortBtn_BusinessSegmentCode();
        else if (sortColumn.equalsIgnoreCase("Business Segment Description"))
            sortBtn = pageRepo.getTaxonomyByBusinessSegmentSortBtn_BusinessSegmentDescription();
        else if (sortColumn.equalsIgnoreCase("Provider Type Code"))
            sortBtn = pageRepo.getTaxonomyByBusinessSegmentSortBtn_ProviderTypeCode();
        else if (sortColumn.equalsIgnoreCase("Provider Type Description"))
            sortBtn = pageRepo.getTaxonomyByBusinessSegmentSortBtn_ProviderTypeDescription();
        else if (sortColumn.equalsIgnoreCase("Effective Date"))
            sortBtn = pageRepo.getTaxonomyByBusinessSegmentSortBtn_EffectiveDate();
        else if (sortColumn.equalsIgnoreCase("Cancel Date"))
            sortBtn = pageRepo.getTaxonomyByBusinessSegmentSortBtn_CancelDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated Date"))
            sortBtn = pageRepo.getTaxonomyByBusinessSegmentSortBtn_LastUpdatedDate();
        else if (sortColumn.equalsIgnoreCase("Last Updated User"))
            sortBtn = pageRepo.getTaxonomyByBusinessSegmentSortBtn_LastUpdatedUser();
        else
            Assertions.fail("No Such Column Exists");

        waitUntilClickable(driver, sortBtn, 20);
        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("single clicks"))
            sortBtn.click();
        if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        }
    }

    public static void sortColumn_Validate_HcoSummary_taxonomyByBusinessSegment(String sortedColumn, String order)
    {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> sortedList = null;
        if (sortedColumn.equalsIgnoreCase("Business Segment Code"))
            sortedList = pageRepo.getTaxonomyByBusinessSegment_dataList_BusinessSegmentCode();
        else if (sortedColumn.equalsIgnoreCase("Business Segment Description"))
            sortedList = pageRepo.getTaxonomyByBusinessSegment_dataList_BusinessSegmentDescription();
        else if (sortedColumn.equalsIgnoreCase("Provider Type Code"))
            sortedList = pageRepo.getTaxonomyByBusinessSegment_dataList_ProviderTypeCode();
        else if (sortedColumn.equalsIgnoreCase("Provider Type Description"))
            sortedList = pageRepo.getTaxonomyByBusinessSegment_dataList_ProviderTypeDescription();
        else if (sortedColumn.equalsIgnoreCase("Effective Date"))
            sortedList = pageRepo.getTaxonomyByBusinessSegment_dataList_EffectiveDate();
        else if (sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortedList = pageRepo.getTaxonomyByBusinessSegment_dataList_CancelDate();
        else if (sortedColumn.equalsIgnoreCase("Last Updated Date"))
            sortedList = pageRepo.getTaxonomyByBusinessSegment_dataList_LastUpdatedDate();
        else if (sortedColumn.equalsIgnoreCase("Last Updated User"))
            sortedList = pageRepo.getTaxonomyByBusinessSegment_dataList_LastUpdatedUser();
        else
            Assertions.fail("Invalid Column! This column doesn't exist...");

        if (!sortedColumn.toLowerCase().contains(" date")) {
            if (!SortingUtilities.isSortedStrings(sortedList, order))
                Assertions.fail("Something went wrong! Sorting didn't happen properly for column: " + sortedColumn);
        }
        else
        {
            if(!SortingUtilities.isSortedDateTime(sortedList,order))
                Assertions.fail("Something went wrong!...Sorting didn't happened properly for column : " + sortedColumn);
        }
    }
    public static void ValidateRecordInAlternateIdentifier(String effDt,String canDt,String canRes) {
        int index = -1;
        boolean search = true;
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        List<WebElement> idTpList;
        List<WebElement> idValList;
        List<WebElement> effDtList;
        List<WebElement> canDtList;
        List<WebElement> canResList;
        do {
            idTpList = driver.findElements(By.xpath(pageRepo.getAltId_id_type_listXpath()));
            idValList = driver.findElements(By.xpath(pageRepo.getAltId_id_val_listXpath()));

            effDtList = driver.findElements(By.xpath(pageRepo.getAltId_effDate_listXpath()));
            canDtList = driver.findElements(By.xpath(pageRepo.getAltId_cancelDate_listXpath()));
            canResList = driver.findElements(By.xpath(pageRepo.getAltId_cancelReason_listXpath()));

           // System.out.println("Edited Alternate Id Value");
           // System.out.println("Edited Alternate Id Type");
            for (int i = 0; i < idTpList.size(); i++) {
                if (idValList.get(i).getText().equals(testData.get("Edited Alternate Id Value"))
                        && idTpList.get(i).getText().equals(testData.get("Edited Alternate Id Type"))
                ) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                WebElement nextBtn = pageRepo.getAlternateId_Pagination_nextBtn();
                waitUntilClickable(driver, nextBtn, 10);
                nextBtn.click();
                try {
                    Assertions.assertFalse(pageRepo.getAltId_Pagination_noNextPage_ErrorMsg().isDisplayed(), "edited record not found");
                    break;
                } catch (NoSuchElementException e) {
                }
            }
        } while (search);

        if (!effDt.isBlank())
            Assertions.assertEquals(effDtList.get(index).getText(), effDt,
                    "Actual Record Didn't matched with expected |Expected="+effDt+"|Actual="+effDtList.get(index).getText()+"|");

        if(!canDt.isBlank())
            Assertions.assertEquals(canDtList.get(index).getText(), canDt,
                    "Actual Record Didn't matched with expected |Expected="+canDt+"|Actual="+canDtList.get(index).getText()+"|");
        if(!canRes.isBlank())
            Assertions.assertEquals(canResList.get(index).getText(), canRes,
                    "Actual Record Didn't matched with expected |Expected="+canRes+"|Actual="+canResList.get(index).getText()+"|");

    }

    public static boolean isRecordPresentInAlternateIdentifierSection(String identifierType, String identifierValue, String effectiveDate) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        boolean recordFound = false;

        do {
            List<WebElement> idTypeList = driver.findElements(By.xpath(pageRepo.getAltId_id_type_listXpath()));
            List<WebElement> idValueList = driver.findElements(By.xpath(pageRepo.getAltId_id_val_listXpath()));
            List<WebElement> effDateList = driver.findElements(By.xpath(pageRepo.getAltId_effDate_listXpath()));

            for (int i = 0; i < idTypeList.size(); i++) {
                if (idTypeList.get(i).getText().equals(identifierType) &&
                        idValueList.get(i).getText().equals(identifierValue) &&
                         equalsDt(effDateList.get(i).getText(),effectiveDate)) {
                    recordFound = true;
                    break;
                }
            }

            if (!recordFound) {
                WebElement nextPageBtn = pageRepo.getAlternateId_Pagination_nextBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getAltId_Pagination_noNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        break;
                }
                catch (NoSuchElementException ignored) {}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        } while (!recordFound);

        return recordFound;
    }

    public static boolean isRecordPresentInNameDetailsSection(String nameUsageType, String organizationName, String effectiveDate) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        boolean recordFound = false;

        do {
            List<WebElement> nameUsageTypeList = driver.findElements(By.xpath(pageRepo.getNameDetailsNameUsageType_listXpath()));
            List<WebElement> organizationNameList = driver.findElements(By.xpath(pageRepo.getNameDetailsOrganizationName_listXpath()));
            List<WebElement> effDateList = driver.findElements(By.xpath(pageRepo.getNameDetails_effDate_listXpath()));

            for (int i = 0; i < nameUsageTypeList.size(); i++) {
                if (nameUsageTypeList.get(i).getText().equals(nameUsageType) &&
                        organizationNameList.get(i).getText().equalsIgnoreCase(organizationName) &&
                        equalsDt(effDateList.get(i).getText(),effectiveDate)) {
                    recordFound = true;
                    break;
                }
            }

            if (!recordFound) {
                WebElement nextPageBtn = pageRepo.getNameDetails_nextBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getNameDetails_Pagination_noNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        break;
                }
                catch (NoSuchElementException ignored) {}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        } while (!recordFound);

        return recordFound;
    }


    public static boolean isRecordPresentInAlternateNameDetailsSection(String nameUsageType, String organizationName, String effectiveDate) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        boolean recordFound = false;

        do {
            List<WebElement> nameUsageTypeList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsNameUsageType_listXpath()));
            List<WebElement> organizationNameList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsOrgName_listXpath()));
            List<WebElement> effDateList = driver.findElements(By.xpath(pageRepo.getAltNameDetailsEffectiveDate_listXpath()));

            for (int i = 0; i < nameUsageTypeList.size(); i++) {
                if (nameUsageTypeList.get(i).getText().equals(nameUsageType) &&
                        organizationNameList.get(i).getText().equalsIgnoreCase(organizationName) &&
                        equalsDt(effDateList.get(i).getText(),effectiveDate)) {
                    recordFound = true;
                    break;
                }
            }

            if (!recordFound) {
                WebElement nextPageBtn = pageRepo.getAltNameDetails_nextPageBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getAltNameDetail_Pagination_NoNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        break;
                }
                catch (NoSuchElementException e) {TakeUIScreenshot.capture(driver);}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        } while (!recordFound);

        return recordFound;
    }

    public static boolean isRecordPresentInNPIDetailsSection(String npi, String startDate) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        boolean recordFound = false;

        do {
            List<WebElement> npiList = driver.findElements(By.xpath(pageRepo.getNPIDetailsNpi_listXpath()));
            List<WebElement> npiStartDateList = driver.findElements(By.xpath(pageRepo.getNPIDetailsNpiStartDate_listXpath()));

            for (int i = 0; i < npiList.size(); i++) {
                if (npiList.get(i).getText().equals(npi) &&
                        equalsDt(npiStartDateList.get(i).getText(),startDate)) {
                    recordFound = true;
                    break;
                }
            }

            if (!recordFound) {
                WebElement nextPageBtn = pageRepo.getNPIDetails_Pagination_nextBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getNPIDetails_Pagination_noNextPage_ErrorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        break;
                }
                catch (NoSuchElementException e) {TakeUIScreenshot.capture(driver);}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        } while (!recordFound);

        return recordFound;
    }

    public static boolean isRecordPresentInNICEAlternateIdentifiersSection(String groupId, String facilityId, String groupType, String groupName, String facilityName, String effectiveDate ) {
        hcoSummary_webElements pageRepo = new hcoSummary_webElements(driver);
        boolean recordFound = false;

        do {
            List<WebElement> groupIdList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_GrpId_List_Xpath()));
            List<WebElement> facilityIdList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_FacId_List_Xpath()));
            List<WebElement> groupTypeList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_GroupType_List_Xpath()));
            List<WebElement> groupNameList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_GroupName_List_Xpath()));
            List<WebElement> facilityNameList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_FacName_List_Xpath()));
            List<WebElement> effectiveDateList = driver.findElements(By.xpath(pageRepo.getNiceAltId_HCO_EffDate_List_Xpath()));

            for (int i = 0; i < groupIdList.size(); i++) {
                if (groupIdList.get(i).getText().equals(groupId) &&
                        facilityIdList.get(i).getText().equals(facilityId) &&
                        groupTypeList.get(i).getText().equals(groupType) &&
                        groupNameList.get(i).getText().equals(groupName) &&
                        facilityNameList.get(i).getText().equals(facilityName) &&
                        effectiveDateList.get(i).getText().equals(effectiveDate)) {
                    recordFound = true;
                    break;
                }
            }

            if (!recordFound) {
                WebElement nextPageBtn = pageRepo.getNiceAltId_Pagination_nextBtn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getNiceAltId_noNextPage_errorMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        break;
                }
                catch (NoSuchElementException e) {TakeUIScreenshot.capture(driver);}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        } while (!recordFound);

        return recordFound;
    }

}
