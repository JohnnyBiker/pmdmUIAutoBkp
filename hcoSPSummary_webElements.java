package Pages.PageRepository;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static UISteps.UI_Hooks.pivotIndex;

@Getter
public class hcoSPSummary_webElements {
    public hcoSPSummary_webElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // SP Summary page button for all sections
    @FindBy(xpath = "//div[@class='header']/p")
    private WebElement hcoSPSummaryHeader;
    @FindBy(xpath = "//button[text()='Submit']")
    private WebElement hcoSPSummarySubmit;
    @FindBy(xpath = "//button[text()='Refresh']")
    private WebElement hcoSPSummaryRefresh;
    @FindBy(xpath ="//button[text()=' Close ']")
    private WebElement hcoSPSummaryClosePopUp;

    //After add record pop up
    @FindBy(xpath ="//div[@id='save_msg_content']/h1")
    private WebElement hcoSPSummaryPopupText;

    //Before Delete Pop Up
    @FindBy(xpath = ".//div[@id='spdeleteRecordPrompt_header']/h1")
    private WebElement DeletePopUpHeader;
    @FindBy(xpath = ".//div[@id='spdeleteRecordPrompt_content']//p")
    private WebElement DeletePopUpDesc;
    @FindBy(xpath = ".//button[@id='spdeleteRecordPrompt_closeBtn']")
    private WebElement DeletePopUpClose;
    @FindBy(xpath = ".//button[text()=' Delete ']")
    private WebElement DeletePopUpDelete;
    @FindBy(xpath = ".//button[text()=' Cancel ']")
    private WebElement DeletePopUpCancel;
    //After delete pop up
    @FindBy(xpath = ".//div[@id='save_msg_content']/h1")
    private WebElement AfterDeletePopUpHeader;


    //HCO-HCP Affiliations Section
    @FindBy(xpath = "//*[text()=' HCO-HCP Affiliations ']")
    private WebElement HCO_HCP_Affiliations;
    @FindBy(xpath = "//*[text()=' HCO-HCP Affiliations ']/preceding::button[1]")
    private WebElement HCO_HCP_AffiliationsSection;

    //add row
    @FindBy(xpath = "(//td[contains(.,'HCO-HCP Affiliations')]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement spHcoHcpAffil_addRowButton;

    //record list
    //edit elements
    @FindBy(xpath = "//table[contains(.,'HCO-HCP Affiliations')]//table//td[1]//a")
    private List<WebElement> spHcoHcpAffileditBtnList;
    @FindBy(xpath = "//table[contains(.,'HCO-HCP Affiliations')]//table//td//a[.='save']")
    private WebElement spHcoHcpAffil_saveEditBtnList;
    @FindBy(xpath = "//table[contains(.,'HCO-HCP Affiliations')]//table//td//a[.='close']")
    private WebElement spHcoHcpAffil_closeEditBtnList;
    @FindBy(xpath = "(//td[contains(.,'HCO-HCP Affiliations')]/../following-sibling::tr)[1]//td[1]//a[contains(.,' delete row ')]")
    private WebElement HCO_HCPAffiliationsDelete;
    @FindBy(xpath = "//table[contains(.,'HCO-HCP Affiliations')]//table//td//input")
    private WebElement spHcoHcpAffil_cancelDateInput;
    @FindBy(xpath="//table[contains(.,'HCO-HCP Affiliations')]//table//td[8]//div[@id='hcoHcpAffiliationsCancelReason']//div[@role='button']")
    private WebElement spHcoHcpAffil_cancelReasonShowListBtn;
    @FindBy(xpath = "//table[contains(.,'HCO-HCP Affiliations')]//table//td[8]//li")
    private List<WebElement> spHcoHcpAffil_cancReasonList;

    //pagination elements
    @FindBy(xpath = "(//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement spHcoHcpAffil_setPageLimit_100_Btn;
    @FindBy(xpath = "(//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement spHcoHcpAffil_setPageLimit_50_Btn;
    @FindBy(xpath = "(//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement spHcoHcpAffil_setPageLimit_25_Btn;
    @FindBy(xpath = "(//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'10')and not(contains(.,'100'))])[1]")
    private WebElement spHcoHcpAffil_setPageLimit_10_Btn; //button[contains(.,'10')and not(contains(.,'100'))

    @FindBy(xpath = "(//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement spHcoHcpAffil_nextPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement spHcoHcpAffil_goPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement spHcoHcpAffil_previousPage_Btn;

    @FindBy(xpath = "//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')]")
    private WebElement spHcoHcpAffil_noNextPage_errMsg;

        //dynamic record xpath
    private String HCOHCPAffiliation_hcpLtk="//table[contains(.,'HCO-HCP Affiliations')]//table//td[2-"+pivotIndex+"]";
    private String HCOHCPAffiliation_hcpMpin="//table[contains(.,'HCO-HCP Affiliations')]//table//td[3-"+pivotIndex+"]";
    private String HCOHCPAffiliation_hcpPulsCode="//table[contains(.,'HCO-HCP Affiliations')]//table//td[4-"+pivotIndex+"]";
    private String HCOHCPAffiliation_hcpName="//table[contains(.,'HCO-HCP Affiliations')]//table//td[5-"+pivotIndex+"]";
    private String HCOHCPAffiliation_effDate="//table[contains(.,'HCO-HCP Affiliations')]//table//td[6-"+pivotIndex+"]";
    private String HCOHCPAffiliation_cancDate="//table[contains(.,'HCO-HCP Affiliations')]//table//td[7-"+pivotIndex+"]";
    private String HCOHCPAffiliation_cancReason="//table[contains(.,'HCO-HCP Affiliations')]//table//td[8-"+pivotIndex+"]";
    private String HCOHCPAffiliation_lastUpDt="//table[contains(.,'HCO-HCP Affiliations')]//table//td[9-"+pivotIndex+"]";
    private String HCOHCPAffiliation_lasUpUser="//table[contains(.,'HCO-HCP Affiliations')]//table//td[10-"+pivotIndex+"]";



    //Sorting Elements
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'HCP LTK')]")
    private WebElement spHcoHcpAffil_sortButton_hcpLTK;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'HCP MPIN')]")
    private WebElement spHcoHcpAffil_sortButton_hcpMpin;

    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'HCP Pulse Code')]")
    private WebElement spHcoHcpAffil_sortButton_hcpPulseCode;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'HCP Name')]")
    private WebElement spHcoHcpAffil_sortButton_hcpName;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Effective Date')]")
    private WebElement spHcoHcpAffil_sortButton_effDate;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Date')]")
    private WebElement spHcoHcpAffil_sortButton_cancDate;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Reason')]")
    private WebElement spHcoHcpAffil_sortButton_cancReason;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Updated Date')]")
    private WebElement spHcoHcpAffil_sortButton_lastUpdateDate;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Updated User')]")
    private WebElement spHcoHcpAffil_sortButton_lastUpdateUser;

        //filter elements
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[.='Show Filters']")
    private WebElement spHcoHcpAffil_Button_showFilter;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[.='Hide Filters']")
    private WebElement spHcoHcpAffil_Button_hideFilter;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'Apply Filters')]")
    private WebElement spHcoHcpAffil_Button_applyFilter;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//button[contains(.,'Clear Filters')]")
    private WebElement spHcoHcpAffil_Button_clearFilter;


    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//input[@id='HCPLTK-filter']")
    private WebElement spHcoHcpAffil_filterInput_hcpLtk;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//input[@id='HCPMPIN-filter']")
    private WebElement spHcoHcpAffil_filterInput_hcpMpin;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//input[@id='HCPPulsecode-filter']")
    private WebElement spHcoHcpAffil_filterInput_hcpPulseCode;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//input[@id='HCPName-filter']")
    private WebElement spHcoHcpAffil_filterInput_hcpName;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//input[@id='Cancelreasondescription-filter']")
    private WebElement spHcoHcpAffil_filterInput_cancReason;
    @FindBy(xpath="//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr[1]//input[@id='LastupdatedUser-filter']")
    private WebElement spHcoHcpAffil_filterInput_lastUpdateUser;


    //Address Details Section
    @FindBy(xpath = "//*[text()=' Address Details ']")
    private WebElement AddressDetails;
    @FindBy(xpath = "//*[text()=' Address Details ']/preceding::button[1]")
    private WebElement AddressDetailsSection;
    @FindBy(xpath = "(//td[contains(.,'Address Details')]/../following-sibling::tr)[1]//button[contains(.,'Show Filters')]")
    private WebElement AddressDetailsShowFilters;
    @FindBy(xpath = "(//td[contains(.,'Address Details')]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement AddressDetailsAddRow;
    @FindBy(xpath = "(//td[contains(.,'Address Details')]/../following-sibling::tr)[1]//td[1]//a[contains(.,' delete row ')]")
    private WebElement AddressDetailsDelete;

    //Input elements
    @FindBy(xpath=".//input[@id='addressEffectiveDate-dp-input']")
    private WebElement AddressDetailsEffectiveDate;
    @FindBy(xpath=".//div[@id='spAddrsPreferredIndicator']/div[@role='button']")
    private WebElement AddressDetailsPrimaryIndicator;
    @FindBy(xpath=".//div[@id='spAddrsPreferredIndicator']//li")
    private List<WebElement> AddressDetailsPrimaryIndicatorList;
    @FindBy(xpath=".//input[@id='addressAddressLine1']")
    private WebElement AddressDetailsAddressLineOne;
    @FindBy(xpath=".//input[@id='addressAddressLine2']")
    private WebElement AddressDetailsAddressLineTwo;
    @FindBy(xpath=".//input[@id='addressCity']")
    private WebElement AddressDetailsCity;
    @FindBy(xpath=".//input[@id='addressZipPostalCode']")
    private WebElement AddressDetailsZipPostalCode;
    @FindBy(xpath=".//div[@id='spAddrsProvinceStateTyper']/div[@role='button']")
    private WebElement AddressDetailsProvinceStateType;
    @FindBy(xpath=".//div[@id='spAddrsProvinceStateTyper']//li")
    private List<WebElement> AddressDetailsProvinceStateTypeList;
    @FindBy(xpath=".//div[@id='spAddrsHandicapAccessibleIndicator']/div[@role='button']")
    private WebElement AddressDetailsHandicapAccessibleIndicator;
    @FindBy(xpath=".//div[@id='spAddrsHandicapAccessibleIndicator']//li")
    private List<WebElement> AddressDetailsHandicapAccessibleIndicatorList;
    @FindBy(xpath = "(//td[contains(.,'Address Details')]/../following-sibling::tr)[1]//uitk-icon[@iconname='save']")
    private WebElement AddressDetailsSave;


    //Level 1 Elements
        //expand buttons
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td//button[contains(.,'expand SP level 1 details')]")
    private List<WebElement> spAddressDetailsL1expandBtnList;
        //edit elements
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td//a[.='edit']")
    private List<WebElement> spAddressDetailsL1editBtnList;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td//a[.='save']")
    private WebElement spAddressDetailsL1_saveEditBtn;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td//a[.='close']")
    private WebElement spAddressDetailsL1_closeEditBtn;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td//input[@id='addressCancelDate-dp-input']")
    private WebElement spAddressDetailsL1_cancelDateInput;

        //pagination elements
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement spAddressDetailsL1_setPageLimit_100_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement spAddressDetailsL1_setPageLimit_50_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement spAddressDetailsL1_setPageLimit_25_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'10')])[1]")
    private WebElement spAddressDetailsL1_setPageLimit_10_Btn;

    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement spAddressDetailsL1_nextPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement spAddressDetailsL1_goPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement spAddressDetailsL1_previousPage_Btn;

    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//span[.='There are no more pages']")
    private WebElement spAddressDetailsL1_noNextPage_errMsg;

        //dynamic record xpath
    private String hcoSp_AddressDetails_AddressUsageType_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[3-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_effDate_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[4-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_cancDate_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[5-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_primaryIndicator_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[6-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_AddressLineOne_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[7-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_AddressLineTwo_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[8-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_City_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[9-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_postalZip_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[10-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_proviceStateType_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[11-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_CountryName_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[12-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_handicapAccessInd_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[13-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_SiteSurveyScore_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[14-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_AddressStdStatus_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[15-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_pmdmMaid_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[16-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_lastUpdateDate_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[17-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_lastUpdateUser_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//table//td[18-"+pivotIndex+"]";


    //Sorting Elements
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Address Usage Type')]")
    private WebElement spAddressDetailsL1_sortButton_addressUsageTp;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Effective Date')]")
    private WebElement spAddressDetailsL1_sortButton_effDate;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Date')]")
    private WebElement spAddressDetailsL1_sortButton_cancDate;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Primary Indicator')]")
    private WebElement spAddressDetailsL1_sortButton_primaryIndicator;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Address Line One')]")
    private WebElement spAddressDetailsL1_sortButton_addressLineOne;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Address Line Two')]")
    private WebElement spAddressDetailsL1_sortButton_addresslineTwo;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'City')]")
    private WebElement spAddressDetailsL1_sortButton_city;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Zip Postal Code')]")
    private WebElement spAddressDetailsL1_sortButton_postalZip;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Province State Type')]")
    private WebElement spAddressDetailsL1_sortButton_provinceStateType;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Country Name')]")
    private WebElement spAddressDetailsL1_sortButton_countryName;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Handicap Accessible Indicator')]")
    private WebElement spAddressDetailsL1_sortButton_handicapAccessibleIndicator;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Site Survey Score')]")
    private WebElement spAddressDetailsL1_sortButton_siteSurveyScore;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Address Std Status')]")
    private WebElement spAddressDetailsL1_sortButton_addressStdStatus;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'PMDMAID')]")
    private WebElement spAddressDetailsL1_sortButton_pmdmMaid;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Update Date')]")
    private WebElement spAddressDetailsL1_sortButton_lastUpdateDate;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Update User')]")
    private WebElement spAddressDetailsL1_sortButton_lastUpdateUser;

    //filter elements

        //buttons
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'Show Filter')]")
    private WebElement spAddressDetailsL1_Button_showFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'Hide Filter')]")
    private WebElement spAddressDetailsL1_Button_hideFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'Apply Filter')]")
    private WebElement spAddressDetailsL1_Button_applyFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'Clear Filter')]")
    private WebElement spAddressDetailsL1_Button_clearFilter;


        //input text fields
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='AddressUsageType-filter']")
    private WebElement spAddressDetailsL1_filterInput_AddressUsageType ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='PreferredIndicator-filter']")
    private WebElement spAddressDetailsL1_filterInput_PreferredIndicator ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='AddressLineOne-filter']")
    private WebElement spAddressDetailsL1_filterInput_AddressLineOne ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='AddressLineTwo-filter']")
    private WebElement spAddressDetailsL1_filterInput_AddressLineTwo ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='City-filter']")
    private WebElement spAddressDetailsL1_filterInput_City ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='ZipPostalCode-filter']")
    private WebElement spAddressDetailsL1_filterInput_ZipPostalCode ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='ProvinceStateType-filter']")
    private WebElement spAddressDetailsL1_filterInput_ProvinceStateType ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='CountryName-filter']")
    private WebElement spAddressDetailsL1_filterInput_CountryName ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='HandicapAccessibleIndicator-filter']")
    private WebElement spAddressDetailsL1_filterInput_HandicapAccessibleIndicator ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='SiteSurveyScoreAmount-filter']")
    private WebElement spAddressDetailsL1_filterInput_SiteSurveyScoreAmount ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='AddressStdStatus-filter']")
    private WebElement spAddressDetailsL1_filterInput_AddressStdStatus ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//input[@id='PMDMAID-filter']")
    private WebElement spAddressDetailsL1_filterInput_PMDMAID ;

    //Level2
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//button[contains(.,'sp goldenrecord nested section details')]")
    private List<WebElement> hcoSp_AddressDetails_L2_expBtn_List;
    @FindBy(xpath ="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//td[contains(.,'sp goldenrecord nested section details')]/following-sibling::td")
    private List<WebElement> hcoSp_AddressDetails_L2_SectionLabels_List;

//Billing Location
    //expand buttons
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]//td[1]//button[.='sp goldenrecord nested section details']")
    private WebElement spAddressDetails_billingLocations_sectionExpandBtn;
//Filter
    //Buttons
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'Show Filter')]")
    private WebElement spAddressDetails_billingLocations_filtrBtn_showFilter ;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'Hide Filter')]")
    private WebElement spAddressDetails_billingLocations_filtrBtn_hideFilter ;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'Apply Filter')]")
    private WebElement spAddressDetails_billingLocations_filtrBtn_applyFilter ;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'Clear Filter')]")
    private WebElement spAddressDetails_billingLocations_filtrBtn_clearFilter ;

//Input Filter
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//input[@id='AddressLineOne-filter']")
    private WebElement spAddressDetails_billingLocations_filter_input_addrLine1 ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//input[@id='AddressLineTwo-filter']")
    private WebElement spAddressDetails_billingLocations_filter_input_addrLine2 ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//input[@id='City-filter']")
    private WebElement spAddressDetails_billingLocations_filter_input_city ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//input[@id='ZipPostalCode-filter']")
    private WebElement spAddressDetails_billingLocations_filter_input_zipCd ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//input[@id='ProvinceStateType-filter']")
    private WebElement spAddressDetails_billingLocations_filter_input_provStateTp ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//input[@id='CountryName-filter']")
    private WebElement spAddressDetails_billingLocations_filter_input_countryName ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//input[@id='PMDMAID-filter']")
    private WebElement spAddressDetails_billingLocations_filter_input_pmdmmaid ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//input[@id='LastUpdateUser-filter']")
    private WebElement spAddressDetails_billingLocations_filter_input_lastUpdateUser ;

//Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'Next')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_Btn_Next;
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'Previous')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_Btn_previous;
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'Go')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_Go;

    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'10')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_Btn_setLimit_10;
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'25')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_Btn_setLimit_25;
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'50')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_Btn_setLimit_50;
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_Btn_setLimit_100;


    //error msg
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//span[contains(.,'There are no more pages')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_errMsg_noNextPage;
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//span[contains(.,'There are no previous pages')])[1]")
    private WebElement spAddressDetails_billingLocations_pagination_errMsg_noPrevPage;

    //Data Table
    //sort buttons
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[2]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_addrL1 ;
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[3]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_addrL2 ;
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[4]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_city ;
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[5]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_postalZip ;
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[6]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_provinceStateType ;
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[7]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_countryName ;
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[8]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_pmdmmaid ;
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[9]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_lastUpdateDt ;
    @FindBy(xpath="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//thead)[1]//th[10]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_sortBtn_lastUpdateUser ;
//row
    @FindBy(xpath = "((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[1]//button[.='expand SP level 3 details']")
    private List<WebElement> spAddressDetails_billingLocations_L1_expandBtnList ;

    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[2]")
    private List<WebElement> spAddressDetails_billingLocations_List_addrLine1 ;
    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[3]")
    private List<WebElement> spAddressDetails_billingLocations_List_addrLine2;
    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[4]")
    private List<WebElement> spAddressDetails_billingLocations_List_city;
    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[5]")
    private List<WebElement> spAddressDetails_billingLocations_List_postalZip;
    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[6]")
    private List<WebElement> spAddressDetails_billingLocations_List_provinceStateType ;
    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[7]")
    private List<WebElement> spAddressDetails_billingLocations_List_countryName;
    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[8]")
    private List<WebElement> spAddressDetails_billingLocations_List_pmdmmaid;
    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[9]")
    private List<WebElement> spAddressDetails_billingLocations_List_lastUpdateDate;
    @FindBy(xpath ="((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody[@id='SPLevel3Details'])[1]/tr/td[10]")
    private List<WebElement> spAddressDetails_billingLocations_List_lastUpdateUser;

    //BillingLocation-ContactDetails
    //expand button
    @FindBy(xpath="(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]//td[1]//button")
    private WebElement spAddressDetails_billingLocations_contactDetails_expandBtn;

    //Filter
        //Buttons
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'Show Filter')]")
    private WebElement spAddressDetails_billingLocations_contactDetails_Btn_showFilter;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'Hide Filter')]")
    private WebElement spAddressDetails_billingLocations_contactDetails_Btn_hideFilter;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'Apply Filter')]")
    private WebElement spAddressDetails_billingLocations_contactDetails_Btn_applyFilter;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'Clear Filter')]")
    private WebElement spAddressDetails_billingLocations_contactDetails_Btn_clearFilter;
        //Input Filter
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//input[@id='ContactMethodUsageValue-filter']")
    private WebElement spAddressDetails_billingLocations_contactDetails_input_ContactMethodUsageValue ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//input[@id='PreferredContactMethodIndicator-filter']")
    private WebElement spAddressDetails_billingLocations_contactDetails_input_PreferredContactMethodIndicator ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//input[@id='SourceSystem-filter']")
    private WebElement spAddressDetails_billingLocations_contactDetails_input_SourceSystem ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//input[@id='ReferenceNumber-filter']")
    private WebElement spAddressDetails_billingLocations_contactDetails_input_Contact ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//input[@id='ContactMethodValue-filter']")
    private WebElement spAddressDetails_billingLocations_contactDetails_input_ContactMethodValue ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//input[@id='LastUpdateUser-filter']")
    private WebElement spAddressDetails_billingLocations_contactDetails_input_LastUpdateUser ;

    //Pagination
        //buttons
    @FindBy(xpath = "((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'Previous')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_btn_prev ;
    @FindBy(xpath = "((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'Next')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_btn_next ;
    @FindBy(xpath = "((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'Go')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_btn_go ;

    @FindBy(xpath = "((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'10')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_10 ;
    @FindBy(xpath = "((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'25')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_25 ;
    @FindBy(xpath = "((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'50')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_50 ;
    @FindBy(xpath = "((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//button[contains(.,'100')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_100 ;

        //error msg
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//span[contains(.,'There are no more pages')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_errMsg_noNextpage;
    @FindBy(xpath="((//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//span[contains(.,'There are no previous pages')])[1]")
    private WebElement spAddressDetails_billingLocations_contactDetails_pagination_errMsg_noPrevpage;

    //Data Table
        //sort buttons
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//th[1]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_contactDetails_sortBtn_ContactMethodUsageValue ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//th[2]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_contactDetails_sortBtn_PreferredContactMethodIndicator ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//th[3]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_contactDetails_sortBtn_SourceSystem ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//th[4]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_contactDetails_sortBtn_Contact ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//th[5]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_contactDetails_sortBtn_ContactMethodValue ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//th[6]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_contactDetails_sortBtn_LastUpdateDate ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//th[7]//div[@role='button']")
    private WebElement spAddressDetails_billingLocations_contactDetails_sortBtn_LastUpdateUser ;

    //row

    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//tbody//td[1]")
    private List<WebElement> spAddressDetails_billingLocations_contactDetails_dataList_ContactMethodUsageValue ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//tbody//td[2]")
    private List<WebElement> spAddressDetails_billingLocations_contactDetails_dataList_PreferredContactMethodIndicator ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//tbody//td[3]")
    private List<WebElement> spAddressDetails_billingLocations_contactDetails_dataList_SourceSystem ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//tbody//td[4]")
    private List<WebElement> spAddressDetails_billingLocations_contactDetails_dataList_Contact ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//tbody//td[5]")
    private List<WebElement> spAddressDetails_billingLocations_contactDetails_dataList_ContactMethodValue ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//tbody//td[6]")
    private List<WebElement> spAddressDetails_billingLocations_contactDetails_dataList_LastUpdateDate ;
    @FindBy(xpath = "(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tr//tr[contains(.,'Contact Details')]/following-sibling::tr//tbody//td[7]")
    private List<WebElement> spAddressDetails_billingLocations_contactDetails_dataList_LastUpdateUser ;


//Address Details-Location Language
    //expand buttons
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]//button")
    private WebElement addDetailsLocLang_sectionExpandBtn;
    //Filter
        //Buttons
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'Show Filter')]")
    private WebElement addDetailsLocLang_filterBtn_showFilter;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'Hide Filter')]")
    private WebElement addDetailsLocLang_filterBtn_hideFilter;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'Apply Filter')]")
    private WebElement addDetailsLocLang_filterBtn_applyFilter;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'Clear Filter')]")
    private WebElement addDetailsLocLang_filterBtn_clearFilter;
        //Input Filter
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//input[@id='LocationLanguage-filter']")
    private WebElement addDetailsLocLang_filterInput_LocationLanguage ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//input[@id='LocationLanguageSpokenByValue-filter']")
    private WebElement addDetailsLocLang_filterInput_LocationLanguageSpokenByValue ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//input[@id='LocationLanguageWrittenByValue-filter']")
    private WebElement addDetailsLocLang_filterInput_LocationLanguageWrittenByValue ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//input[@id='LastUpdateUser-filter']")
    private WebElement addDetailsLocLang_filterInput_LastUpdateUser ;

    //Pagination
        //buttons
    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement addDetailsLocLang_pageBtn_prev ;
    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement addDetailsLocLang_pageBtn_next ;
    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement addDetailsLocLang_pageBtn_go ;

    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'10')])[1]")
    private WebElement addDetailsLocLang_pageBtn_setLimit_10 ;
    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement addDetailsLocLang_pageBtn_setLimit_25 ;
    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement addDetailsLocLang_pageBtn_setLimit_50 ;
    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement addDetailsLocLang_pageBtn_setLimit_100 ;
        //error msg
    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')])[1]")
    private WebElement addDetailsLocLang_pageErrMsg_noNextPage ;
    @FindBy(xpath = "(//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//span[contains(.,'There are no previous pages')])[1]")
    private WebElement addDetailsLocLang_pageErrMsg_noPrevPage ;

    //Data Table
    //sort buttons
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//th[1]//div[@role='button']")
    private WebElement addDetailsLocLang_sortBtn_LocationLanguage ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//th[2]//div[@role='button']")
    private WebElement addDetailsLocLang_sortBtn_LocationLanguageSpokenByValue ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//th[3]//div[@role='button']")
    private WebElement addDetailsLocLang_sortBtn_LocationLanguageWrittenByValue ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//th[4]//div[@role='button']")
    private WebElement addDetailsLocLang_sortBtn_LastUpdateDate ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//th[5]//div[@role='button']")
    private WebElement addDetailsLocLang_sortBtn_LastUpdateUser ;
    //row
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//tbody//td[1]")
    private List<WebElement> addDetailsLocLang_dataList_LocationLanguage ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//tbody//td[2]")
    private List<WebElement> addDetailsLocLang_dataList_LocationLanguageSpokenByValue ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//tbody//td[3]")
    private List<WebElement> addDetailsLocLang_dataList_LocationLanguageWrittenByValue ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//tbody//td[4]")
    private List<WebElement> addDetailsLocLang_dataList_LastUpdateDate ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Location Languages')]/following-sibling::tr[1]//tbody//td[5]")
    private List<WebElement> addDetailsLocLang_dataList_LastUpdateUser ;
//Address Details-Provider Schedule Details
    //expand buttons
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]//button")
    private WebElement adddetails_ProvSchedDet_sectionExpBtn ;
    //Filter
    //Buttons
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'Show Filter')]")
    private WebElement adddetails_ProvSchedDet_filterBtn_show ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'Hide Filter')]")
    private WebElement adddetails_ProvSchedDet_filterBtn_hide ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'Apply Filter')]")
    private WebElement adddetails_ProvSchedDet_filterBtn_apply ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'Clear Filter')]")
    private WebElement adddetails_ProvSchedDet_filterBtn_clear ;

    //Input Filter
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//input[@id='XDayofWeekTypeValue-filter']")
    private WebElement adddetails_ProvSchedDet_filterInput_dayOfWeek ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//input[@id='XStatusValue-filter']")
    private WebElement adddetails_ProvSchedDet_filterInput_statusValue ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//input[@id='LastUpdateUser-filter']")
    private WebElement adddetails_ProvSchedDet_filterInput_lastUpdateUser ;

    //Pagination
    //buttons
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement adddetails_ProvSchedDet_pageBtn_prev ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement adddetails_ProvSchedDet_pageBtn_next ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement adddetails_ProvSchedDet_pageBtn_go ;

    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'10')])[1]")
    private WebElement adddetails_ProvSchedDet_pageBtn_10 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement adddetails_ProvSchedDet_pageBtn_25 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement adddetails_ProvSchedDet_pageBtn_50 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement adddetails_ProvSchedDet_pageBtn_100 ;

    //error msg

    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')]")
    private WebElement adddetails_ProvSchedDet_pageErrMsg_noNextPage ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//span[contains(.,'There are no previous pages')]")
    private WebElement adddetails_ProvSchedDet_pageErrMsg_noPrevPage ;

    //Data Table
    //sort buttons
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//th[1]//div[@role='button']")
    private WebElement adddetails_ProvSchedDet_sortBtn_dayOfWeek ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//th[2]//div[@role='button']")
    private WebElement adddetails_ProvSchedDet_sortBtn_startDate ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//th[3]//div[@role='button']")
    private WebElement adddetails_ProvSchedDet_sortBtn_endDate ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//th[4]//div[@role='button']")
    private WebElement adddetails_ProvSchedDet_sortBtn_satusValue ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//th[5]//div[@role='button']")
    private WebElement adddetails_ProvSchedDet_sortBtn_lastUpdateDate ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//th[6]//div[@role='button']")
    private WebElement adddetails_ProvSchedDet_sortBtn_lastUpdateUser ;
    //row
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//tbody//td[6]")
    private List<WebElement> adddetails_ProvSchedDet_dataList_dayOfWeek ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//tbody//td[6]")
    private List<WebElement> adddetails_ProvSchedDet_dataList_startDate ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//tbody//td[6]")
    private List<WebElement> adddetails_ProvSchedDet_dataList_endDate ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//tbody//td[6]")
    private List<WebElement> adddetails_ProvSchedDet_dataList_statusValue ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//tbody//td[6]")
    private List<WebElement> adddetails_ProvSchedDet_dataList_lastUpdateDate ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr[1]//tbody//td[6]")
    private List<WebElement> adddetails_ProvSchedDet_dataList_lastUpdateUser ;

//Address Details-Provider Limitations
    //expand buttons
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]//button")
    private WebElement adddetails_ProvLim_sectionExpBtn ;
    //Filter
    //Buttons
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'Show Filter')]")
    private WebElement adddetails_ProvLim_filterBtn_show ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'Hide Filter')]")
    private WebElement adddetails_ProvLim_filterBtn_hide ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'Apply Filter')]")
    private WebElement adddetails_ProvLim_filterBtn_apply ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'Clear Filter')]")
    private WebElement adddetails_ProvLim_filterBtn_clear ;

    //Input Filter
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//input[@id='PatientBeginAge-filter']")
    private WebElement adddetails_ProvLim_filterInput_beginAge ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//input[@id='PatientEndAge-filter']")
    private WebElement adddetails_ProvLim_filterInput_endAge ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//input[@id='PatientGenderValue-filter']")
    private WebElement adddetails_ProvLim_filterInput_gender ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//input[@id='LastUpdateUser-filter']")
    private WebElement adddetails_ProvLim_filterInput_lastUpdateUser ;

    //Pagination
    //buttons
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement adddetails_ProvLim_pageBtn_prev ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement adddetails_ProvLim_pageBtn_next ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement adddetails_ProvLim_pageBtn_go ;

    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'10')])[1]")
    private WebElement adddetails_ProvLim_pageBtn_10 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement adddetails_ProvLim_pageBtn_25 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement adddetails_ProvLim_pageBtn_50 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement adddetails_ProvLim_pageBtn_100 ;

    //error msg

    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')]")
    private WebElement adddetails_ProvLim_pageErrMsg_noNextPage ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//span[contains(.,'There are no previous pages')]")
    private WebElement adddetails_ProvLim_pageErrMsg_noPrevPage ;


    //Data Table
    //sort buttons
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//th[1]//div[@role='button']")
    private WebElement adddetails_ProvLim_sortBtn_patientBeginAge ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//th[2]//div[@role='button']")
    private WebElement adddetails_ProvLim_sortBtn_patientEndAge ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//th[3]//div[@role='button']")
    private WebElement adddetails_ProvLim_sortBtn_gender ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//th[4]//div[@role='button']")
    private WebElement adddetails_ProvLim_sortBtn_lastUpdateDate ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//th[5]//div[@role='button']")
    private WebElement adddetails_ProvLim_sortBtn_lastUpdateUser ;
    //row
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//tbody//td[1]")
    private List<WebElement> adddetails_ProvLim_dataList_patientBeginAge ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//tbody//td[2]")
    private List<WebElement> adddetails_ProvLim_dataList_patientEndAge ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//tbody//td[3]")
    private List<WebElement> adddetails_ProvLim_dataList_gender ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//tbody//td[4]")
    private List<WebElement> adddetails_ProvLim_dataList_lastUpdateDate ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'Provider Limitations')]/following-sibling::tr[1]//tbody//td[5]")
    private List<WebElement> adddetails_ProvLim_dataList_lastUpdateUser ;

//Address Details-CLIA Certification Details
    //expand buttons
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]//button")
    private WebElement adddetails_CLIA_Cert_sectionExpBtn ;
    //Filter
        //Buttons
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'Show Filter')]")
    private WebElement adddetails_CLIA_Cert_filterBtn_show ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'Hide Filter')]")
    private WebElement adddetails_CLIA_Cert_filterBtn_hide ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'Apply Filter')]")
    private WebElement adddetails_CLIA_Cert_filterBtn_apply ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'Clear Filter')]")
    private WebElement adddetails_CLIA_Cert_filterBtn_clear ;

     //Input Filter
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//input[@id='CLIACertificationNumber-filter']")
    private WebElement adddetails_CLIA_Cert_filterInput_CLIANum ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//input[@id='CLIALevelTypeCode-filter']")
    private WebElement adddetails_CLIA_Cert_filterInput_CLIATpCd ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//input[@id='CLIALevelTypeDescription-filter']")
    private WebElement adddetails_CLIA_Cert_filterInput_CLIALevelTpDesc ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//input[@id='CLIATermType-filter']")
    private WebElement adddetails_CLIA_Cert_filterInput_CLIATermType ;
    @FindBy(xpath = "//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//input[@id='CLIATermTypeDescription-filter']")
    private WebElement adddetails_CLIA_Cert_filterInput_CLIATermTypeDesc ;

    //Pagination
        //buttons
    @FindBy(xpath="(//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement adddetails_CLIA_Cert_pageBtn_prev ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement adddetails_CLIA_Cert_pageBtn_next ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement adddetails_CLIA_Cert_pageBtn_go ;

    @FindBy(xpath="(//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'10')])[1]")
    private WebElement adddetails_CLIA_Cert_pageBtn_10 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement adddetails_CLIA_Cert_pageBtn_25 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement adddetails_CLIA_Cert_pageBtn_50 ;
    @FindBy(xpath="(//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement adddetails_CLIA_Cert_pageBtn_100 ;

     //error msg
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')]")
    private WebElement adddetails_CLIA_Cert_pageErrMsg_noNextPage ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//span[contains(.,'There are no previous pages')]")
    private WebElement adddetails_CLIA_Cert_pageErrMsg_noPrevPage ;


    //Data Table
    //sort buttons
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//th[1]")
    private WebElement adddetails_CLIA_Cert_sortBtn_CLIANum ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//th[2]")
    private WebElement adddetails_CLIA_Cert_sortBtn_CLIAEffDate ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//th[3]")
    private WebElement adddetails_CLIA_Cert_sortBtn_CLIALvlTpCd  ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//th[4]")
    private WebElement adddetails_CLIA_Cert_sortBtn_CLIALevelTpDesc ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//th[5]")
    private WebElement adddetails_CLIA_Cert_sortBtn_CLIAExpDate  ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//th[6]")
    private WebElement adddetails_CLIA_Cert_sortBtn_CLIATermType  ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//th[7]")
    private WebElement adddetails_CLIA_Cert_sortBtn_CLIATermTypeDesc  ;
    //row
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//tbody//td[7]")
    private List<WebElement> adddetails_CLIA_Cert_dataList_CLIANum ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//tbody//td[7]")
    private List<WebElement> adddetails_CLIA_Cert_dataList_CLIAEffDate ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//tbody//td[7]")
    private List<WebElement> adddetails_CLIA_Cert_dataList_CLIALvlTpCd  ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//tbody//td[7]")
    private List<WebElement> adddetails_CLIA_Cert_dataList_CLIALevelTpDesc ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//tbody//td[7]")
    private List<WebElement> adddetails_CLIA_Cert_dataList_CLIAExpDate ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//tbody//td[7]")
    private List<WebElement> adddetails_CLIA_Cert_dataList_CLIATermType ;
    @FindBy(xpath="//tr//tr//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr[1]//tbody//td[7]")
    private List<WebElement> adddetails_CLIA_Cert_dataList_CLIATermTypeDesc ;

//Contact Details
    //expand buttons
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]//button")
    private WebElement spAddressDetails_contactDetails_expBtnList;

    //Filter
        //Buttons
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'Show Filter')]")
    private WebElement spAddressDetails_contactDetails_filter_Btn_showFilter;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'Hide Filter')]")
    private WebElement spAddressDetails_contactDetails_filter_Btn_hideFilter;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'Apply Filter')]")
    private WebElement spAddressDetails_contactDetails_filter_Btn_applyFilter;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'Clear Filter')]")
    private WebElement spAddressDetails_contactDetails_filter_Btn_clearFilter;

    //Input Filter
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//input[@id='ContactMethodUsageValue-filter']")
    private WebElement spAddressDetails_contactDetails_filter_input_contactMethodUsageValue ;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//input[@id='PreferredContactMethodIndicator-filter']")
    private WebElement spAddressDetails_contactDetails_filter_input_primaryIndicator ;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//input[@id='AdminSystemType-filter']")
    private WebElement spAddressDetails_contactDetails_filter_input_adminSysTp ;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//input[@id='Contact-filter']")
    private WebElement spAddressDetails_contactDetails_filter_input_contact ;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//input[@id='ContactMethodValue-filter']")
    private WebElement spAddressDetails_contactDetails_filter_input_contactMethodValue ;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//input[@id='LastUpdateUser-filter']")
    private WebElement spAddressDetails_contactDetails_filter_input_lastUpdateUser ;

    //Pagination
    @FindBy(xpath = "((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'10')])[1]")
    private WebElement spAddressDetails_contactDetails_pagination_setLimit_10;
    @FindBy(xpath = "((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'25')])[1]")
    private WebElement spAddressDetails_contactDetails_pagination_setLimit_25;
    @FindBy(xpath = "((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'50')])[1]")
    private WebElement spAddressDetails_contactDetails_pagination_setLimit_50;
    @FindBy(xpath = "((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private WebElement spAddressDetails_contactDetails_pagination_setLimit_100;
    @FindBy(xpath = "((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'Next')])[1]")
    private WebElement spAddressDetails_contactDetails_pagination_next;
    @FindBy(xpath = "((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'Previous')])[1]")
    private WebElement spAddressDetails_contactDetails_pagination_prev;
    @FindBy(xpath = "((//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//button[contains(.,'Go')])[1]")
    private WebElement spAddressDetails_contactDetails_pagination_go;
        //error msg
     @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//span[.='There are no more pages']")
     private WebElement spAddressDetails_contactDetails_pagination_errorMsg_NoNextPage;
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//span[.='There are no previous pages']")
    private WebElement spAddressDetails_contactDetails_pagination_errorMsg_NoPrevPage;

    //Data Table
    //sort buttons
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//th[1]//div[@role='button']")
    private WebElement spAddressDetails_contactDetails_sortBtn_contactMethodUsageValue ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//th[2]//div[@role='button']")
    private WebElement spAddressDetails_contactDetails_sortBtn_primaryIndicator ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//th[3]//div[@role='button']")
    private WebElement spAddressDetails_contactDetails_sortBtn_adminSysTp ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//th[4]//div[@role='button']")
    private WebElement spAddressDetails_contactDetails_sortBtn_contact ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//th[5]//div[@role='button']")
    private WebElement spAddressDetails_contactDetails_sortBtn_contactMethodValue ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//th[6]//div[@role='button']")
    private WebElement spAddressDetails_contactDetails_sortBtn_lastUpdateDate  ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//th[7]//div[@role='button']")
    private WebElement spAddressDetails_contactDetails_sortBtn_lastUpdateUser ;

    //row
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//tbody//td[1]")
    private List<WebElement> spAddressDetails_contactDetails_dataList_contactMethodUsageValue ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//tbody//td[2]")
    private List<WebElement> spAddressDetails_contactDetails_dataList_primaryIndicator ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//tbody//td[3]")
    private List<WebElement> spAddressDetails_contactDetails_dataList_adminSysTp ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//tbody//td[4]")
    private List<WebElement> spAddressDetails_contactDetails_dataList_contact ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//tbody//td[5]")
    private List<WebElement> spAddressDetails_contactDetails_dataList_contactMethodValue ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//tbody//td[6]")
    private List<WebElement> spAddressDetails_contactDetails_dataList_lastUpdateDate ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//tbody//td[7]")
    private List<WebElement> spAddressDetails_contactDetails_dataList_lastUpdateUser ;
    //AddressDetails Nice Level
        //edit elements
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//a[.='edit']")
    private List<WebElement> spAddressDetails_NiceIdLevel_editBtnList;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//a[.='save']")
    private WebElement spAddressDetails_NiceIdLevel_saveEditBtn;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//a[.='close']")
    private WebElement spAddressDetails_NiceIdLevel_closeEditBtn;

    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//input[@id='spAddrniceEndDate-dp-input']")
    private WebElement spAddressDetails_NiceIdLevel_cancelDateInput;

    //pagination elements
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement spAddressDetails_NiceIdLevel_setPageLimit_100_Btn;

    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement spAddressDetails_NiceIdLevel_nextPage_Btn;

    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')]")
    private WebElement spAddressDetails_NiceIdLevel_noNextPage_errMsg;


    //Sort Buttons
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Group Id')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_grpId ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Facility Id')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_facId ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Group Type')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_grpTp ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Group Name')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_grpName ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Facility Name')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_facName ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Effective Date')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_effDt ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Date')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_canDt ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Reason')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_canRes ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Update Date')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_lastUpdateDt ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Update User')]")
    private WebElement hcoSp_AddressDetails_NiceIdLevel_sortBtn_lastUpdateUser ;

    //filter elements

    //buttons
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//button[contains(.,'Show Filter')]")
    private WebElement spAddDetails_NiceIdentifiers_Button_showFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//button[contains(.,'Hide Filter')]")
    private WebElement spAddDetails_NiceIdentifiers_Button_hideFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//button[contains(.,'Apply Filter')]")
    private WebElement spAddDetails_NiceIdentifiers_Button_applyFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//button[contains(.,'Clear Filter')]")
    private WebElement spAddDetails_NiceIdentifiers_Button_clearFilter;


    //input text fields
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//input[@id='AdminClientId1-filter']")
    private WebElement spAddDetails_NiceIdentifiers_filterInput_grpId ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//input[@id='AdminClientId2-filter']")
    private WebElement spAddDetails_NiceIdentifiers_filterInput_facId ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//input[@id='ProviderValue-filter']")
    private WebElement spAddDetails_NiceIdentifiers_filterInput_grpTp ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//input[@id='OtherName-filter']")
    private WebElement spAddDetails_NiceIdentifiers_filterInput_grpName ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//input[@id='OtherName2-filter']")
    private WebElement spAddDetails_NiceIdentifiers_filterInput_facName ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//input[@id='EndReasonValue-filter']")
    private WebElement spAddDetails_NiceIdentifiers_filterInput_cancRes ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//input[@id='XContEntityEquivLastUpdateUser-filter']")
    private WebElement spAddDetails_NiceIdentifiers_filterInput_lastUpdateUser ;




    //dynamic record xpath
    private String hcoSp_AddressDetails_NiceIdLevel_groupId_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[2-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_facId_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[3-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_grpTp_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[4-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_grpName_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[5-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_facName_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[6-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_effDt_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[7-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_cancDt_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[8-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_canRes_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[9-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_lastUpdDt_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[10-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_NiceIdLevel_lastUpdUsr_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'NICE Identifiers')]/following-sibling::tr[1]//tbody//td[11-"+pivotIndex+"]";

//AddressDetails HCP Practice Relationships
    //expand buttons
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//button[.='expand SP level 3 details']")
    private List<WebElement> spAddressDetails_HCPPracRelLevel_L2_expBtnList;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//button[.='sp level4 goldenrecord details']")
    private WebElement spAddressDetails_HCPPracRelLevel_AltId_Level_expBtnList;
    //edit elements

    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//a[.='edit']")
    private List<WebElement> spAddressDetails_HCPPracRelLevel_editBtnList;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//a[.='save']")
    private WebElement spAddressDetails_HCPPracRelLevel_saveEditBtn;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//a[.='close']")
    private WebElement spAddressDetails_HCPPracRelLevel_closeEditBtn;


    //pagination elements
    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement spAddressDetails_HCPPracRelLevel_setPageLimit_100_Btn;

    @FindBy(xpath = "(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement spAddressDetails_HCPPracRelLevel_nextPage_Btn;

    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')]")
    private WebElement spAddressDetails_HCPPracRelLevel_noNextPage_errMsg;

    //dynamic record xpath
    private String hcoSp_AddressDetails_HCPPracRelLevel_ltk_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//td[3-"+pivotIndex+"]";
    private String hcoSp_AddressDetails_HCPPracRelLevel_name_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//td[4-"+pivotIndex+"]" ;
    private String hcoSp_AddressDetails_HCPPracRelLevel_effDt_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//td[5-"+pivotIndex+"]" ;
    private String hcoSp_AddressDetails_HCPPracRelLevel_cancDt_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//td[6-"+pivotIndex+"]" ;
    private String hcoSp_AddressDetails_HCPPracRelLevel_cancReasCd_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//td[7-"+pivotIndex+"]" ;
    private String hcoSp_AddressDetails_HCPPracRelLevel_lastUpdateDt_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//td[8-"+pivotIndex+"]" ;
    private String hcoSp_AddressDetails_HCPPracRelLevel_lastUpdateUser_List_xPath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tbody//td[9-"+pivotIndex+"]" ;

    //Sort Buttons
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'LTK')]")
    private WebElement  hcoSp_AddressDetails_HCPPracRelLevel_SortBtn_Ltk ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Name')]")
    private WebElement  hcoSp_AddressDetails_HCPPracRelLevel_SortBtn_Name ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Effective Date')]")
    private WebElement  hcoSp_AddressDetails_HCPPracRelLevel_SortBtn_effDt ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Date')]")
    private WebElement  hcoSp_AddressDetails_HCPPracRelLevel_SortBtn_cancDt ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Reason Code')]")
    private WebElement  hcoSp_AddressDetails_HCPPracRelLevel_SortBtn_cancReasCd ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Updated Date')]")
    private WebElement  hcoSp_AddressDetails_HCPPracRelLevel_SortBtn_lastUpdateDt ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Updated User')]")
    private WebElement  hcoSp_AddressDetails_HCPPracRelLevel_SortBtn_lastUpdateUser ;

    //filter elements

        //buttons
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//button[contains(.,'Show Filter')]")
    private WebElement hcoSp_AddressDetails_HCPPracRelLevel_Button_showFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//button[contains(.,'Hide Filter')]")
    private WebElement hcoSp_AddressDetails_HCPPracRelLevel_Button_hideFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//button[contains(.,'Apply Filter')]")
    private WebElement hcoSp_AddressDetails_HCPPracRelLevel_Button_applyFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//button[contains(.,'Clear Filter')]")
    private WebElement hcoSp_AddressDetails_HCPPracRelLevel_Button_clearFilter;

    //input text fields
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//input[@id='LTK-filter']")
    private WebElement hcoSp_AddressDetails_HCPPracRelLevel_filterInput_Ltk ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//input[@id='Name-filter']")
    private WebElement hcoSp_AddressDetails_HCPPracRelLevel_filterInput_Name ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//input[@id='CancelReasonCode-filter']")
    private WebElement hcoSp_AddressDetails_HCPPracRelLevel_filterInput_canResCd ;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//input[@id='LastUpdatedUser-filter']")
    private WebElement hcoSp_AddressDetails_HCPPracRelLevel_filterInput_lastUpdateUser ;

    //HCPPracRel -> Alternate Ids
        //tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]

    //table row data
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//td[1]")
    private List<WebElement> hcoSp_AddressDetails_AltIds_Level_tableDataList_idVal ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//td[2]")
    private List<WebElement> hcoSp_AddressDetails_AltIds_Level_tableDataList_idTp ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//td[3]")
    private List<WebElement> hcoSp_AddressDetails_AltIds_Level_tableDataList_effDt ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//td[4]")
    private List<WebElement> hcoSp_AddressDetails_AltIds_Level_tableDataList_canDt ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//td[5]")
    private List<WebElement> hcoSp_AddressDetails_AltIds_Level_tableDataList_canRes ;

    //sort Button
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//th[1]//div[@role='button']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_sortBtn_idVal ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//th[2]//div[@role='button']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_sortBtn_idTp ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//th[3]//div[@role='button']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_sortBtn_effDt ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//th[4]//div[@role='button']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_sortBtn_canDt ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//table//th[5]//div[@role='button']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_sortBtn_canRes ;

    //filter
        //filter button
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'Show Filters')]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Btn_ShowFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'Apply Filters')]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Btn_ApplyFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'Clear Filters')]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Btn_ClearFilter;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'Hide Filters')]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Btn_HideFilter;

    //Pagination
        //button
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Pagination_Btn_nextPage ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_100 ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_50 ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_25 ;
    @FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//button[contains(.,'10') and not(contains(.,'100'))])[1]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_10;
        //err msg
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Pagination_errorMsg_NoNextPage;
    @FindBy(xpath="//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//span[contains(.,'There are no previous pages')]")
    private WebElement hcoSp_AddressDetails_AltIds_Level_Pagination_errorMsg_NoPrevPage;

    //filter input
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//input[@id='IdentifierValue-filter']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_filter_Input_idVal ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//input[@id='IdentifierType-filter']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_filter_Input_idTp ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//input[@id='XStartDate-filter']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_filter_Input_effDt ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//input[@id='XEndDate-filter']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_filter_Input_canDt ;
    @FindBy(xpath = "//tr[contains(.,'Address Details')]/following-sibling::tr[1]//tbody//tbody[@id='uitkExpandRowspnestedsection']//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr[1]//tr[contains(.,'Alternate IDs')]/following-sibling::tr[1]//input[@id='InactReasonTpCdDescription-filter']")
    private WebElement hcoSp_AddressDetails_AltIds_Level_filter_Input_canRes ;



    //Warning Popup Elements
     @FindBy(xpath="//div[@id='spdeleteRecordPrompt2_main']")
        private WebElement hcoSp_WarningPopup;
    @FindBy(xpath="//div[@id='spdeleteRecordPrompt2_main']//button[contains(.,'Yes')]")
    private WebElement hcoSp_WarningPopup_yesBtn;

    @FindBy(xpath = "//div[@id='spdeleteRecordPrompt2_main']//p")
    private WebElement hcoSp_WarningPopup_msgText;

    //Contract Group Model Code Sections
    @FindBy(xpath = "//*[text()=' Contract Group Model Code ']")
    private WebElement ContractGroupModelCode;
    @FindBy(xpath = "//*[text()=' Contract Group Model Code ']/preceding::button[1]")
    private WebElement ContractGroupModelCodeSection;

    //filter
    @FindBy(xpath = "(//td[contains(.,'Contract Group Model Code')]/../following-sibling::tr)[1]//button[contains(.,'Show Filters')]")
    private WebElement ContractGroupModelCodeShowFilters;

    //pagination elements
    @FindBy(xpath = "(//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement ContractGroupModelCode_setPageLimit_100_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement ContractGroupModelCode_setPageLimit_50_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement ContractGroupModelCode_setPageLimit_25_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//button[contains(.,'10')])[1]")
    private WebElement ContractGroupModelCode_setPageLimit_10_Btn;

    @FindBy(xpath = "(//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement ContractGroupModelCode_nextPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement ContractGroupModelCode_goPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement ContractGroupModelCode_previousPage_Btn;

    //Sorting Elements
    @FindBy(xpath="//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Business Segment Code')]")
    private WebElement ContractGroupModelCode_sortButton_BusinessSegmentCode;
    @FindBy(xpath="//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Contract Group Model Code')]")
    private WebElement ContractGroupModelCode_sortButton_ContractGroupModelCode;
    @FindBy(xpath="//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Effective date')]")
    private WebElement ContractGroupModelCode_sortButton_effectiveDate;
    @FindBy(xpath="//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Date')]")
    private WebElement ContractGroupModelCode_sortButton_CancelDate;
    @FindBy(xpath="//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Update Date')]")
    private WebElement ContractGroupModelCode_sortButton_lastUpdateDate;
    @FindBy(xpath="//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Update User')]")
    private WebElement ContractGroupModelCode_sortButton_lastUpdateUser;

    //Alternate Other Identifiers Sections
    @FindBy(xpath = "//*[text()=' Alternate Other Identifiers ']")
    private WebElement AlternateOtherIdentifiers;
    @FindBy(xpath = "//*[text()=' Alternate Other Identifiers ']/preceding::button[1]")
    private WebElement AlternateOtherIdentifiersSection;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement AlternateOtherIdentifiersAddRow;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//td[1]//a[contains(.,' delete row ')]")
    private WebElement AlternateOtherIdentifiersDelete;
    @FindBy(xpath = ".//div[@id='spAltIdentifirIdentifierType']/div")
    private WebElement AlternateOtherIdentifiersIdentifierType;
    @FindBy(xpath = ".//div[@id='spAltIdentifirIdentifierType']//li")
    private List<WebElement> AlternateOtherIdentifiersIdentifierTypeList;
    @FindBy(xpath = ".//input[@id='SpaltOthrIdentfirIdentifrValue']")
    private WebElement AlternateOtherIdentifiersIdentifierValue;
    @FindBy(xpath = ".//input[@id='spAltothrIdentiStDt-dp-input']")
    private WebElement AlternateOtherIdentifiersEffectiveDate;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//uitk-icon[@iconname='save']")
    private WebElement AlternateOtherIdentifiersSave;

    //Alternate Other IdentifiersFilters
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Show Filters')]")
    private WebElement AlternateOtherIdentifiersShowFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Hide Filters')]")
    private WebElement AlternateOtherIdentifiersHideFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Apply Filters')]")
    private WebElement AlternateOtherIdentifiersApplyFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Clear Filters')]")
    private WebElement AlternateOtherIdentifiersClearFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//input[@id='IdentifierType-filter']")
    private WebElement AlternateOtherIdentifiersTypeFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//input[@id='IdentifierValue-filter']")
    private WebElement AlternateOtherIdentifiersValueFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//input[@id='CancelReasonCode-filter']")
    private WebElement AlternateOtherIdentifiersCancelReasonFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Other Identifiers')]/../following-sibling::tr)[1]//input[@id='LastUpdateUser-filter']")
    private WebElement AlternateOtherIdentifiersLastUpdateUserFilterInput;


    //edit elements
    @FindBy(xpath = "//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td//a[.='edit']")
    private List<WebElement> spAlternateOtherIdentifierseditBtnList;
    @FindBy(xpath = "//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td//a[.='save']")
    private WebElement spAlternateOtherIdentifiers_saveEditBtn;
    @FindBy(xpath = "//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td//a[.='close']")
    private WebElement spAlternateOtherIdentifiers_closeEditBtn;

    @FindBy(xpath = "//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td//input[@id='spAltothrIdentiStDt-dp-input']")
    private WebElement spAlternateOtherIdentifiers_effectiveDateInput;
    @FindBy(xpath = "//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td//input[@id='spAltothrIdentiEndDt-dp-input']")
    private WebElement spAlternateOtherIdentifiers_cancelDateInput;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td//div[@id='spAltothrIdentCancelReasonCode']//div[@role='button']")
    private WebElement spAlternateOtherIdentifiers_cancelReasonShowListBtn; //cancel reason drop down button
    @FindBy(xpath = "//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td//div[@id='spAltothrIdentCancelReasonCode']//li")
    private List<WebElement> spAlternateOtherIdentifiers_cancReasonList; //cancel reason drop down list

    //pagination elements
    @FindBy(xpath = "(//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement spAlternateOtherIdentifiers_setPageLimit_100_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement spAlternateOtherIdentifiers_setPageLimit_50_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement spAlternateOtherIdentifiers_setPageLimit_25_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//button[contains(.,'10')])[1]")
    private WebElement spAlternateOtherIdentifiers_setPageLimit_10_Btn;

    @FindBy(xpath = "(//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement spAlternateOtherIdentifiers_nextPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement spAlternateOtherIdentifiers_goPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement spAlternateOtherIdentifiers_previousPage_Btn;

    @FindBy(xpath = "//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//span[.='There are no more pages']")
    private WebElement spAlternateOtherIdentifiers_noNextPage_errMsg;

    //dynamic record xpath
    private String AlternateOtherIdentifiers_idType_List_xPath="//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td[2-"+pivotIndex+"]";
    private String AlternateOtherIdentifiers_idValue_List_xPath="//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td[3-"+pivotIndex+"]";
    private String AlternateOtherIdentifiers_effDate_List_xPath="//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td[4-"+pivotIndex+"]";
    private String AlternateOtherIdentifiers_cancDate_List_xPath="//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td[5-"+pivotIndex+"]";
    private String AlternateOtherIdentifiers_cancReason_List_xPath="//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td[6-"+pivotIndex+"]";
    private String AlternateOtherIdentifiers_lastUpdateDate_List_xPath="//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td[7-"+pivotIndex+"]";
    private String AlternateOtherIdentifiers_lastUpdateUser_List_xPath="//tr[contains(.,'Alternate Other Identifier')]/following-sibling::tr[1]//table//td[8-"+pivotIndex+"]";
    //Sorting Elements
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Identifier Type')]")
    private WebElement AlternateOtherIdentifiers_sortButton_idType;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Identifier Value')]")
    private WebElement AlternateOtherIdentifiers_sortButton_idValue;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Effective Date')]")
    private WebElement AlternateOtherIdentifiers_sortButton_effDate;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Date')]")
    private WebElement AlternateOtherIdentifiers_sortButton_cancDate;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Cancel Reason')]")
    private WebElement AlternateOtherIdentifiers_sortButton_cancReason;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Update Date')]")
    private WebElement AlternateOtherIdentifiers_sortButton_lastUpdateDate;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Update User')]")
    private WebElement AlternateOtherIdentifiers_sortButton_lastUpdateUser;
    //filter elements

    //buttons
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//button[contains(.,'Show Filter')]")
    private WebElement spAltOthIds_Button_showFilter;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//button[contains(.,'Hide Filter')]")
    private WebElement spAltOthIds_Button_hideFilter;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//button[contains(.,'Apply Filter')]")
    private WebElement spAltOthIds_Button_applyFilter;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//button[contains(.,'Clear Filter')]")
    private WebElement spAltOthIds_Button_clearFilter;

    //input text fields
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//input[@id='IdentifierType-filter']")
    private WebElement spAltOthIds_filterInput_IdentifierType ;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//input[@id='IdentifierValue-filter']")
    private WebElement spAltOthIds_filterInput_IdentifierValue ;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//input[@id='CancelReasonCode-filter']")
    private WebElement spAltOthIds_filterInput_CancelReasonCode;
    @FindBy(xpath="//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr[1]//input[@id='LastUpdateUser-filter']")
    private WebElement spAltOthIds_filterInput_LastUpdateUser ;



    //Accreditation sections
    @FindBy(xpath = "//*[text()=' Accreditation ']")
    private WebElement Accreditation;
    @FindBy(xpath = "//*[text()=' Accreditation ']/preceding::button[1]")
    private WebElement AccreditationSection;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement AccreditationAddRow;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//td[1]//a[contains(.,' delete row ')]")
    private WebElement AccreditationDelete;
    @FindBy(xpath="(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//table//td[1]//a[contains(.,'save')]")
    private WebElement hco_sp_Accreditation_saveBtn;
    @FindBy(xpath="(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//table//td[1]//a[contains(.,'close')]")
    private WebElement hco_sp_Accreditation_closeBtn;
    @FindBy(xpath = ".//div[@id='AccreditationValue']/div")
    private WebElement AccreditationType;
    @FindBy(xpath = ".//div[@id='AccreditationValue']//ul[@class='uitk-c-dropdown__list']//li")
    private List<WebElement> AccreditationTypeList;
    @FindBy(xpath = ".//div[@id='AccreditationSubDescription']/div")
    private WebElement AccreditationSubDescType;
    @FindBy(xpath = "//div[@id='AccreditationSubDescription']//li")
    private List<WebElement> AccreditationSubDescTypeList;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//input[@id='StartDate-dp-input']")
    private WebElement AccreditationEffectiveDate;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//table//td[1]//a[contains(.,'edit')]")
    private List<WebElement> hco_sp_Accreditation_edit_button;


    //edit elements
    @FindBy(xpath = "//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//td//a[.='edit']")
    private List<WebElement> spAccreditationeditBtnList;
    @FindBy(xpath = "//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//td//a[.='save']")
    private WebElement spAccreditation_saveEditBtn;
    @FindBy(xpath = "//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//td//a[.='close']")
    private WebElement spAccreditation_closeEditBtn;

    @FindBy(xpath = "//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//td//input[@id='EndDate-dp-input']")
    private WebElement spAccreditation_cancelDateInput;

    //pagination elements
    @FindBy(xpath = "(//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//button[contains(.,'10')])[1]")
    private WebElement spAccreditation_setPageLimit_10_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//button[contains(.,'25')])[1]")
    private WebElement spAccreditation_setPageLimit_25_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//button[contains(.,'50')])[1]")
    private WebElement spAccreditation_setPageLimit_50_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//button[contains(.,'100')])[1]")
    private WebElement spAccreditation_setPageLimit_100_Btn;

    @FindBy(xpath = "(//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//button[contains(.,'Next')])[1]")
    private WebElement spAccreditation_nextPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//button[contains(.,'Go')])[1]")
    private WebElement spAccreditation_goPage_Btn;
    @FindBy(xpath = "(//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//button[contains(.,'Previous')])[1]")
    private WebElement spAccreditation_previousPage_Btn;

    @FindBy(xpath = "//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//span[contains(.,'There are no more pages')]")
    private WebElement spAccreditation_noNextPage_errMsg;

    //dynamic record xpath
    private String hcoSp_Accreditation_AccreditationType_List_xPath
            ="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//table//td[2-"+pivotIndex+"]";
    private String hcoSp_Accreditation_AccreditationDesc_List_xPath
            ="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//table//td[3-"+pivotIndex+"]";
    private String hcoSp_Accreditation_AccreditationSubType_List_xPath
            ="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//table//td[4-"+pivotIndex+"]";
    private String hcoSp_Accreditation_AccreditationEffDate_List_xPath
            ="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//table//td[5-"+pivotIndex+"]";
    private String hcoSp_Accreditation_CancelDate_List_xPath
            ="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//table//td[6-"+pivotIndex+"]";
    private String hcoSp_Accreditation_sourceSystem_List_xPath
            ="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//table//td[7-"+pivotIndex+"]";
    private String hcoSp_Accreditation_LastUpdateDate_List_xPath
            ="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//table//td[8-"+pivotIndex+"]";
    private String hcoSp_Accreditation_LastUpdateUser_List_xPath
            ="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//table//td[9-"+pivotIndex+"]";

    //Sorting Elements
    @FindBy(xpath="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Accreditation Type')]")
    private WebElement Accreditation_sortButton_accType;
    @FindBy(xpath="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Accreditation Description')]")
    private WebElement Accreditation_sortButton_accDesc;
    @FindBy(xpath="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Accreditation Sub Type')]")
    private WebElement Accreditation_sortButton_accSubTp;
    @FindBy(xpath="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Accreditation Effective Date')]")
    private WebElement Accreditation_sortButton_accEffDt;
    @FindBy(xpath="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Accreditation Cancel Date')]")
    private WebElement Accreditation_sortButton_accCancDt;
    @FindBy(xpath="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Source System')]")
    private WebElement Accreditation_sortButton_srcSys;
    @FindBy(xpath="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Updated Date')]")
    private WebElement Accreditation_sortButton_lastUpdateDt;
    @FindBy(xpath="//tr[contains(.,'Accreditation')]/following-sibling::tr[1]//th//div[@role='button' and contains(.,'Last Updated User')]")
    private WebElement Accreditation_sortButton_lastUpdateUser;


    //Filters
    //buttons
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//button[contains(.,'Show Filters')]")
    private WebElement AccreditationShowFilters;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//button[contains(.,'Hide Filters')]")
    private WebElement AccreditationHideFilters;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//button[contains(.,'Apply Filters')]")
    private WebElement AccreditationApplyFilters;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//button[contains(.,'Clear Filters')]")
    private WebElement AccreditationClearFilters;
    //input field
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//input[@id='AccreditationValue-filter']")
    private WebElement AccreditationTypeFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//input[@id='AccreditationDescription-filter']")
    private WebElement AccreditationDescFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//input[@id='AccreditationSubDescription-filter']")
    private WebElement AccreditationSubDescFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//input[@id='SourceIdentifierValue-filter']")
    private WebElement AccreditationSourceSystemFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//input[@id='lastUpdateUser-filter']")
    private WebElement AccreditationLastUpdateUserFilterInput;

    //Name Details Pagination
    @FindBy(xpath ="((//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//button[contains(.,'Next')])[1]")
    private  WebElement Accreditation_nextBtn;
    @FindBy(xpath ="((//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//button[contains(.,'Next')])[1]")
    private  WebElement Accreditation_prevBtn;
    @FindBy(xpath="((//td[contains(.,'Accreditation')]/../following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private  WebElement Accreditation_setPageLimit_100_btn;
    @FindBy(xpath="((//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'50')])[1]")
    private  WebElement nameDetails_setPageLimit_50_btn;
    @FindBy(xpath="((//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'25')])[1]")
    private  WebElement nameDetails_setPageLimit_25_btn;
    @FindBy(xpath="((//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'10')and not(contains(.,'100'))])[1]")
    private  WebElement nameDetails_setPageLimit_10_btn;
    @FindBy(xpath="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//span[@id='hcoPaginationLevel1_top_error' and contains(.,'There are no more pages')]")
    private WebElement nameDetails_Pagination_noNextPage_ErrorMsg;
    @FindBy(xpath ="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//span[@id='hcoPaginationLevel1_top_error' and contains(.,'There are no previous pages')]")
    private WebElement nameDetails_Pagination_noPrevPage_ErrorMsg;

//filter error msg
// HCO-HCP Affiliations
@FindBy(xpath="(//tr[contains(.,'HCO-HCP Affiliations')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
private WebElement hcoHcpAffiliations_NoRecordFoundErrorMsg;
// Address Details
@FindBy(xpath="(//tr[contains(.,'Address Details')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
private WebElement addressDetails_NoRecordFoundErrorMsg;
    // Location Languages
    @FindBy(xpath="(//tr[contains(.,'Location Languages')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
    private WebElement locationLanguages_NoRecordFoundErrorMsg;
    // Provider Schedule Details
    @FindBy(xpath="(//tr[contains(.,'Provider Schedule Details')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
    private WebElement providerScheduleDetails_NoRecordFoundErrorMsg;
    // Provider Limitations
    @FindBy(xpath="(//tr[contains(.,'Provider Limitations')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
    private WebElement providerLimitations_NoRecordFoundErrorMsg;
    // CLIA Certification Details
    @FindBy(xpath="(//tr[contains(.,'CLIA Certification Details')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
    private WebElement cliaCertificationDetails_NoRecordFoundErrorMsg;
    // Contact Details
    @FindBy(xpath="(//tr[contains(.,'Contact Details')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
    private WebElement contactDetails_NoRecordFoundErrorMsg;
    // Billing Locations
    @FindBy(xpath="(//tr[contains(.,'Billing Locations')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
    private WebElement billingLocations_NoRecordFoundErrorMsg;
        //
    @FindBy(xpath="(//tr//tr//tr[contains(normalize-space(),'Billing Locations')]/following-sibling::tr)[1]//tr[contains(.,'Contact Details')]/following-sibling::tr//tbody//td[contains(.,'No records found')]")
    private WebElement billingLocationsContactDetails_NoRecordFoundErrorMsg;
    // HCP-Practice Relationships
    @FindBy(xpath="(//tr[contains(.,'HCP-Practice Relationships')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
    private WebElement hcpPracticeRelationships_NoRecordFoundErrorMsg;
        // Alternate IDs
        @FindBy(xpath = "(//tr[contains(.,'Alternate IDs')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
        private WebElement alternateIDs_NoRecordFoundErrorMsg;
    // NICE Identifiers
    @FindBy(xpath="(//tr[contains(.,'NICE Identifiers')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
    private WebElement niceIdentifiers_NoRecordFoundErrorMsg;
// Contract Group Model Code
@FindBy(xpath="(//tr[contains(.,'Contract Group Model Code')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
private WebElement contractGroupModelCode_NoRecordFoundErrorMsg;
// Alternate Other Identifiers
@FindBy(xpath="(//tr[contains(.,'Alternate Other Identifiers')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
private WebElement alternateOtherIdentifiers_NoRecordFoundErrorMsg;
// Accreditation
@FindBy(xpath="(//tr[contains(.,'Accreditation')]/following-sibling::tr)[1]//tbody//td[contains(.,'No records found')]")
private WebElement accreditation_NoRecordFoundErrorMsg;


}
