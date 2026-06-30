package Pages.PageRepository;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static UISteps.UI_Hooks.pivotIndex;

@Getter
public class hcoSummary_webElements {
    public hcoSummary_webElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Summary page button for all sections
    @FindBy(xpath = "//div[@class='header']/p")
    private WebElement hcoSummaryHeader;
    @FindBy(xpath = "//button[text()='Back']")
    private WebElement back;
    @FindBy(xpath = "//button[text()=' Submit']")
    private WebElement submit;
    @FindBy(xpath = "//button[text()='Refresh']")
    private WebElement refresh;
    @FindBy(xpath ="//div[@id='save_msg_content']/h1")
    private WebElement PopupText;
    @FindBy(xpath ="//button[text()=' Close ']")
    private WebElement ClosePopUp;

    //Before Delete Pop Up
    @FindBy(xpath = ".//div[@id='deleteReocrdPrompt_header']/h1")
    private WebElement DeletePopUpHeader;
    @FindBy(xpath = ".//div[@id='deleteReocrdPrompt_content']//p")
    private WebElement DeletePopUpDesc;
    @FindBy(xpath = ".//button[@id='deleteReocrdPrompt_closeBtn']")
    private WebElement DeletePopUpClose;
    @FindBy(xpath = ".//button[text()=' Delete ']")
    private WebElement DeletePopUpDelete;
    @FindBy(xpath = ".//button[text()=' Cancel ']")
    private WebElement DeletePopUpCancel;
    //After delete pop up
    @FindBy(xpath = ".//div[@id='save_msg_content']/h1")
    private WebElement AfterDeletePopUpHeader;

//Name details Section
    @FindBy(xpath = "//*[text()=' Name Details ']")
    private WebElement nameDetails;
    @FindBy(xpath = "//*[text()=' Name Details ']/preceding::button[1]")
    private WebElement nameDetailsSection;
    @FindBy(xpath = "(//td[contains(.,'Name Details')]/../following-sibling::tr)[1]//input[@id='hco-name-startDt-dp-input']")
    private WebElement NameDetailsEffectiveDate;
    @FindBy(xpath = "(//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement NameDetailsAddRow;
    @FindBy(xpath = ".//select[@id='Name Usage Type-dropdown']")
    private WebElement NameUsageType;
    @FindBy(xpath = "(//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//uitk-icon[@iconname='save']")
    private WebElement NameDetailsSave;
    @FindBy(xpath = "((//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//input[@type='text'])[1]")
    private WebElement NameDetailsOrganizationName;
    @FindBy(xpath="(//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//table//td[1]//a[contains(.,'edit')]")
    private List<WebElement> nameDetails_HCO_Edit_btnList;
    @FindBy(xpath="(//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//input")
    private WebElement editNameDetails_OrgName_InputText;
    @FindBy(xpath="(//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//table//td[1]//a[contains(.,'save')]")
    private WebElement edit_hco_nameDetails_saveBtn;
    @FindBy(xpath="(//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//table//td[1]//a[2]")
    private WebElement edit_hco_nameDetails_closeBtn;
    @FindBy(xpath="(//td[contains(.,'Name Details')]/../following-sibling::tr)[1]//tbody//td//a[contains(.,'delete row')]")
    private WebElement NameDetailsDeleteButton;

    //Filters
    @FindBy(xpath = "(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'Show Filters')]")
    private WebElement NameDetailsShowFilters;
    @FindBy(xpath="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[.='Hide Filters']")
    private WebElement NameDetailsHideFilters;
    @FindBy(xpath = "(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'Apply Filters')]")
    private WebElement NameDetailsApplyFilters;
    @FindBy(xpath = "(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'Clear Filters')]")
    private WebElement NameDetailsClearFilters;
    @FindBy(xpath = "(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//input[@id='NameUsageType-filter']")
    private WebElement NameDetailsNameUsageTypeInput;
    @FindBy(xpath = "(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//input[@id='OrganizationName-filter']")
    private WebElement NameDetailsOrganizationNameInput;
    @FindBy(xpath = "(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//input[@id='LastUpdatedDate-filter']")
    private WebElement NameDetailsLastUpdatedDateInput;
    @FindBy(xpath = "(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//input[@id='LastUpdatedUser-filter']")
    private WebElement NameDetailsLastUpdatedUserInput;

    //sort buttons

    @FindBy(xpath = "(//tr[contains(.,'Name Details') and not(contains(.,'Alternate'))]/following-sibling::tr)[1]//th//div[normalize-space()='Name Usage Type']")
    private WebElement nameDetailsSortBtn_NameUsageType;
    @FindBy(xpath = "(//tr[contains(.,'Name Details') and not(contains(.,'Alternate'))]/following-sibling::tr)[1]//th//div[normalize-space()='Organization Name']")
    private WebElement nameDetailsSortBtn_OrganizationName;
    @FindBy(xpath = "(//tr[contains(.,'Name Details') and not(contains(.,'Alternate'))]/following-sibling::tr)[1]//th//div[normalize-space()='Effective Date']")
    private WebElement nameDetailsSortBtn_EffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'Name Details') and not(contains(.,'Alternate'))]/following-sibling::tr)[1]//th//div[normalize-space()='Cancel Date']")
    private WebElement nameDetailsSortBtn_CancelDate;
    @FindBy(xpath = "(//tr[contains(.,'Name Details') and not(contains(.,'Alternate'))]/following-sibling::tr)[1]//th//div[normalize-space()='Last Updated Date']")
    private WebElement nameDetailsSortBtn_LastUpdatedDate;
    @FindBy(xpath = "(//tr[contains(.,'Name Details') and not(contains(.,'Alternate'))]/following-sibling::tr)[1]//th//div[normalize-space()='Last Updated User']")
    private WebElement nameDetailsSortBtn_LastUpdatedUser;
    //list
    private String NameDetailsNameUsageType_listXpath="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//tbody//td[2-"+pivotIndex+"]";
    private String NameDetailsOrganizationName_listXpath="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//tbody//td[3-"+pivotIndex+"]";
    private String NameDetails_effDate_listXpath="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//tbody//td[4-"+pivotIndex+"]";
    private String NameDetails_cancelDate_listXpath="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//tbody//td[5-"+pivotIndex+"]";
    private String NameDetails_lastUpdateDate_listXpath="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//tbody//td[6-"+pivotIndex+"]";
    private String NameDetails_lastUpdateUser_listXpath="(//td[contains(.,'Name Details') and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//tbody//td[7-"+pivotIndex+"]";

    //Name Details Pagination
    @FindBy(xpath ="((//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'Next')])[1]")
    private  WebElement nameDetails_nextBtn;
    @FindBy(xpath ="((//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'Previous')])[1]")
    private  WebElement nameDetails_prevBtn;
    @FindBy(xpath ="((//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'Go')])[1]")
    private  WebElement nameDetails_goBtn;
    @FindBy(xpath="((//td[contains(.,'Name Details')and not(contains(.,'Alternate'))]/../following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private  WebElement nameDetails_setPageLimit_100_btn;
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

//Alternate name details Section
    @FindBy(xpath = "//*[text()=' Alternate Name Details ']")
    private WebElement alternateNameDetails;
    @FindBy(xpath = "//*[text()=' Alternate Name Details ']/preceding::button[1]")
    private WebElement alternateNameDetailsSection;
    @FindBy(xpath = "((//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//input[@type='text'])[1]")
    private WebElement AlternateNameDetailsOrganizationName;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement AlternateNameDetailsAddRow;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//uitk-icon[@iconname='save']")
    private WebElement AlternateNameDetailsSave;
    //edit buttons
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//table//td[1]//a[contains(.,'edit')]")
    private List<WebElement> altNameDetails_Hco_editBtnList;
    //save edit
    @FindBy(xpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//a[contains(.,'save')]")
    private WebElement altNameDetailsHco_Edit_saveBtn;
    //close edit
    @FindBy(xpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//a[2]")
    private WebElement altNameDetailsHco_Edit_closeBtn;
    //edit text inputs
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//table//td[3]//input")
    private WebElement altNameDetailsHCO_Edit_orgNameInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//table//input[@id='hco-altname-startDt-dp-input']")
    private WebElement altNameDetailsHCO_Edit_effDateInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//table//input[@id='hcoAltnameDetailsEndDt-dp-input']")
    private WebElement altNameDetailsHCO_Edit_cancDateInput;
    @FindBy(xpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//td//a[contains(.,'delete row')]")
    private WebElement AlternateNameDetailsDeleteButton;

    //date picker buttons
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//button[@id='hco-altname-startDt-dp-input_calIcon']")
    private WebElement altNameDetailsHCO_Edit_datePickerBtn_effDate;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//button[@id='hcoAltnameDetailsEndDt-dp-input_calIcon']")
    private WebElement altNameDetailsHCO_Edit_datePickerBtn_cancDate;
    //Filter
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'Show Filters')]")
    private WebElement AlternateNameDetailsShowFilters;
    @FindBy(xpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'Hide Filters')]")
    private WebElement AlternateNameDetailsHideFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'Apply Filters')]")
    private WebElement AlternateNameDetailsApplyFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'Clear Filters')]")
    private WebElement AlternateNameDetailsClearFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//input[@id='NameUsageType-filter']")
    private WebElement AltNameDetailsNameUsageTypeFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//input[@id='OrganizationName-filter']")
    private WebElement AltNameDetailsOrgNameFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//input[@id='LastUpdatedDate-filter']")
    private WebElement AltNameDetailsLastUpdateDateFilterInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//input[@id='LastUpdatedUser-filter']")
    private WebElement AltNameDetailsLastUpdateUserFilterInput;



    //pagination
    @FindBy(xpath = "((//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private WebElement AltNameDetailsPageLimit_100_Btn;
    @FindBy(xpath = "((//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'50')])[1]")
    private WebElement AltNameDetailsPageLimit_50_Btn;
    @FindBy(xpath = "((//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'25')])[1]")
    private WebElement AltNameDetailsPageLimit_25_Btn;
    @FindBy(xpath = "((//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'10') and not(contains(.,'100'))])[1]")
    private WebElement AltNameDetailsPageLimit_10_Btn;
    @FindBy(xpath="((//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'Next')])[1]")
    private WebElement altNameDetails_nextPageBtn;
    @FindBy(xpath="((//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'Previous')])[1]")
    private WebElement altNameDetails_prevPageBtn;
    @FindBy(xpath="((//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//button[contains(.,'Go')])[1]")
    private WebElement altNameDetails_goPageBtn;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//span[@id='hcoPaginationLevel1_top_error' and contains(.,'There are no more pages')]")
    private WebElement altNameDetail_Pagination_NoNextPage_ErrorMsg;
    @FindBy(xpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//span[@id='hcoPaginationLevel1_top_error' and contains(.,'There are no previous pages')]")
    private WebElement altNameDetail_Pagination_NoPrevPage_ErrorMsg;

    //sort buttons

    @FindBy(xpath = "(//tr[contains(.,'Alternate Name Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Name Usage Type' and @role='button']")
    private WebElement altNameDetailsSortBtn_NameUsageType;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Name Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Organization Name' and @role='button']")
    private WebElement altNameDetailsSortBtn_OrganizationName;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Name Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Effective Date' and @role='button']")
    private WebElement altNameDetailsSortBtn_EffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Name Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Cancel Date' and @role='button']")
    private WebElement altNameDetailsSortBtn_CancelDate;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Name Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Last Updated Date' and @role='button']")
    private WebElement altNameDetailsSortBtn_LastUpdatedDate;
    @FindBy(xpath = "(//tr[contains(.,'Alternate Name Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Last Updated User' and @role='button']")
    private WebElement altNameDetailsSortBtn_LastUpdatedUser;
    //list
    private String AltNameDetailsNameUsageType_listXpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//td[2-"+pivotIndex+"]";
    private String AltNameDetailsOrgName_listXpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//td[3-"+pivotIndex+"]";
    private String AltNameDetailsEffectiveDate_listXpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//td[4-"+pivotIndex+"]";
    private String AltNameDetailsCancelDate_listXpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//td[5-"+pivotIndex+"]";
    private String AltNameDetailsLastUpdateDate_listXpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//td[6-"+pivotIndex+"]";
    private String AltNameDetailsLastUpdateUser_listXpath="(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//tbody//td[7-"+pivotIndex+"]";


//Taxonomy Details Section
    //expand buttons
    @FindBy(xpath = "//*[text()=' Taxonomy Details ']")
    private WebElement taxonomyDetails;
    @FindBy(xpath = "//*[text()=' Taxonomy Details ']/preceding::button[1]")
    private WebElement taxonomyDetailsSection; //expand Section
    @FindBy(xpath="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//button[.='expand HCO level 1 details']")
    private List<WebElement> taxonomyDetails_hco_level1_expandBtnList; //expand level 1
    @FindBy(xpath="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//button[.='expand HCO level 2 details']")
    private List<WebElement> taxonomyDetails_hco_level2_expandBtnList; //expand level 2

    //update buttons
    @FindBy(xpath="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td/a[contains(.,'edit')]")
    private List<WebElement> taxonomyDetails_hco_level1EditBtnList;
    @FindBy(xpath ="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']/tr/td/a[contains(.,'edit')]")
    private List<WebElement> taxonomyDetails_hco_level2EditBtnList;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel3Details']/tr/td/a[contains(.,'edit')]")
    private List<WebElement> taxonomyDetails_hco_level3EditBtnList;

    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td/a[contains(.,'save')]")
    private WebElement taxonomyDetails_hco_level1Edit_saveBtn;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td/a[contains(.,'close')]")
    private WebElement taxonomyDetails_hco_level1Edit_closeBtn;

    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']/tr/td/a[contains(.,'save')]")
    private WebElement taxonomyDetails_hco_level2Edit_saveBtn;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']/tr/td/a[contains(.,'close')]")
    private WebElement taxonomyDetails_hco_level2Edit_closeBtn;

    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel3Details']/tr/td/a[contains(.,'save')]")
    private WebElement taxonomyDetails_hco_level3Edit_saveBtn;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel3Details']/tr/td/a[contains(.,'close')]")
    private WebElement taxonomyDetails_hco_level3Edit_closeBtn;

    //edit inputs
    //effective date
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//input[@id='taxonomyStartDate-dp-input'])[1]")
    private WebElement taxonomyDetails_hco_level1Edit_effDateInput;
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//input[@id='taxonomyClassifStartDate-dp-input'])[1]")
    private WebElement taxonomyDetails_hco_level2Edit_effDateInput;
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel3Details']//input[@id='taxonomyClassifStartDate-dp-input'])[1]")
    private WebElement taxonomyDetails_hco_level3Edit_effDateInput;

    //cancel date
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//input[@id='taxonomyendDate-dp-input'])[1]")
    private WebElement taxonomyDetails_hco_level1Edit_cancleDateInput;
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//input[@id='taxonomyendDate-dp-input'])[1]")
    private WebElement taxonomyDetails_hco_level2Edit_cancleDateInput;
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel3Details']//input[@id='taxonomyendDate-dp-input'])[1]")
    private WebElement taxonomyDetails_hco_level3Edit_cancleDateInput;

    //level 1 input
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//input[@id='ProviderTypeCode-filter']")
    private WebElement TaxonomyDetailsProviderTypeCodeFilterLevel1Input;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//input[@id='ProviderTypeDescription-filter']")
    private WebElement TaxonomyDetailsProviderTypeDescriptionFilterLevel1Input;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//input[@id='LastUpdatedUser-filter']")
    private WebElement TaxonomyDetailsLastUpdateUserFilterLevel1Input;

    //Filters
    //Level 1
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'Show Filters')]")
    private WebElement TaxonomyDetailsLevel1ShowFilters;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'Apply Filters')]")
    private WebElement TaxonomyDetailsLevel1ApplyFilters;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'Hide Filters')]")
    private WebElement TaxonomyDetailsLevel1HideFilters;
    @FindBy(xpath = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'Clear Filters')]")
    private WebElement TaxonomyDetailsLevel1ClearFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//input[@id='NameUsageType-filter']")
    private WebElement TaxonomyDetailsLevel1FilterInput;

    //pagination elements
    //level1 pgn
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//span[contains(.,'There are no more pages')])[1]")
    private WebElement taxonomyDetails_hco_level1_noNextPageErrorMsg;
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//span[contains(.,'There are no previous pages')])[1]")
    private WebElement taxonomyDetails_hco_level1_noPrevPageErrorMsg;
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'Next')])[1]")
    private WebElement taxonomyDetails_hco_level1_nextPageBtn;
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'Previous')])[1]")
    private WebElement taxonomyDetails_hco_level1_previousPageBtn;
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'Go')])[1]")
    private WebElement taxonomyDetails_hco_level1_goPageBtn;
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private WebElement taxonomyDetails_hco_level1_setLimit100Btn;
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'50')])[1]")
    private WebElement taxonomyDetails_hco_level1_setLimit50Btn;
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'25')])[1]")
    private WebElement taxonomyDetails_hco_level1_setLimit25Btn;
    @FindBy(xpath = "((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//button[contains(.,'10') and not(contains(.,'100'))])[1]")
    private WebElement taxonomyDetails_hco_level1_setLimit10Btn;
    //level 2 pgn
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//button[contains(.,'Next')])[1]")
    private WebElement taxonomyDetails_hco_level2_nextPageBtn;
    @FindBy (xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//button[contains(.,'100')])[1]")
    private WebElement taxonomyDetails_hco_level2_setPageLimit_100Btn;
    @FindBy (xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//button[contains(.,'50')])[1]")
    private WebElement taxonomyDetails_hco_level2_setPageLimit_50Btn;
    @FindBy (xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//button[contains(.,'25')])[1]")
    private WebElement taxonomyDetails_hco_level2_setPageLimit_25Btn;
    @FindBy (xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//button[contains(.,'10') and not(contains(.,'100'))])[1]")
    private WebElement taxonomyDetails_hco_level2_setPageLimit_10Btn;
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//span[contains(.,'There are no more pages') ])[1]")
    private WebElement taxonomyDetails_hco_level2_noNextPage_errorMsg;
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//span[contains(.,'There are no previous pages') ])[1]")
    private WebElement taxonomyDetails_hco_level2_noPrevPage_errorMsg;

    //level 3 pgn
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//button[contains(.,'Next')])[1]")
    private WebElement taxonomyDetails_hco_level3_nextPageBtn;
    @FindBy (xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//button[contains(.,'100')])[1]")
    private WebElement taxonomyDetails_hco_level3_setPageLimit_100Btn;
    @FindBy (xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//button[contains(.,'50')])[1]")
    private WebElement taxonomyDetails_hco_level3_setPageLimit_50Btn;
    @FindBy (xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//button[contains(.,'25')])[1]")
    private WebElement taxonomyDetails_hco_level3_setPageLimit_25Btn;
    @FindBy (xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//button[contains(.,'10') and not(contains(.,'100'))])[1]")
    private WebElement taxonomyDetails_hco_level3_setPageLimit_10Btn;
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//span[contains(.,'There are no more pages') ])[1]")
    private WebElement taxonomyDetails_hco_level3_noNextPage_errorMsg;
    @FindBy(xpath="((//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']//span[contains(.,'There are no previous pages') ])[1]")
    private WebElement taxonomyDetails_hco_level3_noPrevPage_errorMsg;

    //Sort Buttons
    @FindBy(xpath = "(//tr[contains(.,'Taxonomy Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Provider Type Code' and @role='button']")
    private WebElement taxonomyDetailsSortBtn_ProviderTypeCode;
    @FindBy(xpath = "(//tr[contains(.,'Taxonomy Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Provider Type Description' and @role='button']")
    private WebElement taxonomyDetailsSortBtn_ProviderTypeDescription;
    @FindBy(xpath = "(//tr[contains(.,'Taxonomy Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Effective Date' and @role='button']")
    private WebElement taxonomyDetailsSortBtn_EffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'Taxonomy Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Cancel Date' and @role='button']")
    private WebElement taxonomyDetailsSortBtn_CancelDate;
    @FindBy(xpath = "(//tr[contains(.,'Taxonomy Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Last Updated Date' and @role='button']")
    private WebElement taxonomyDetailsSortBtn_LastUpdatedDate;
    @FindBy(xpath = "(//tr[contains(.,'Taxonomy Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Last Updated User' and @role='button']")
    private WebElement taxonomyDetailsSortBtn_LastUpdatedUser;

    //records list xpaths
    //level 1
    private String taxonomyDetails_hco_level1_provTypeCodeList = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td[3-" + pivotIndex + "]";
  private String taxonomyDetails_hco_level1_provTypeDescList = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td[4-" + pivotIndex + "]";
  private String taxonomyDetails_hco_level1_effDateList = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td[5-" + pivotIndex + "]";
  private String taxonomyDetails_hco_level1_cancelDateList = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td[6-" + pivotIndex + "]";
  private String taxonomyDetails_hco_level1_lastUpdateDateList = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td[7-" + pivotIndex + "]";
  private String taxonomyDetails_hco_level1_lastUpdateUserList = "(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']/tr/td[8-" + pivotIndex + "]";
    //level 2
    private  String taxonomyDetails_hco_level2_classificationTypeCodeList="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']/tr/td[3-"+pivotIndex+"]";
    private String taxonomyDetails_hco_level2_classificationDescList="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']/tr/td[4-"+pivotIndex+"]";
    private String taxonomyDetails_hco_level2_sourceNameList="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel2Details']/tr/td[5-"+pivotIndex+"]";
    //level3
    private  String taxonomyDetails_hco_level3_specialityTypeCodeList="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel3Details']/tr/td[2-"+pivotIndex+"]";
    private String taxonomyDetails_hco_level3_specialityDescList="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel3Details']/tr/td[3-"+pivotIndex+"]";
    private String taxonomyDetails_hco_level3_sourceNameList="(//td[contains(.,'Taxonomy Details')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel3Details']/tr/td[4-"+pivotIndex+"]";

//taxonomyByBusinessSegment
//Taxonomy by Business Segment
    @FindBy(xpath = "//*[text()=' Taxonomy by Business Segment ']/preceding::button[1]")
    private WebElement taxonomyByBusinessSegmentSection;
    @FindBy(xpath = "//*[text()=' Taxonomy by Business Segment ']")
    private WebElement taxonomyByBusinessSegment;

    //Filter
    //Buttons
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[.='Show Filters']")
    private WebElement taxonomyByBusinessSegmentShowFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[.='Hide Filters']")
    private WebElement taxonomyByBusinessSegmentHideFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[.='Apply Filters']")
    private WebElement taxonomyByBusinessSegmentApplyFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[.='Clear Filters']")
    private WebElement taxonomyByBusinessSegmentClearFiltersButton;
    //Input Filter
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//input[@id='BusinessSegmentCode-filter']")
    private WebElement taxonomyByBusinessSegmentFilterInput_BusinessSegmentCode;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//input[@id='BusinessSegmentDesc-filter']")
    private WebElement taxonomyByBusinessSegmentFilterInput_BusinessSegmentDesc; ;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//input[@id='ProviderTypeCode-filter']")
    private WebElement taxonomyByBusinessSegmentFilterInput_ProviderTypeCode; ;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//input[@id='ProviderTypeDescription-filter']")
    private WebElement taxonomyByBusinessSegmentFilterInput_ProviderTypeDesc; ;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//input[@id='LastUpdatedUser-filter']")
    private WebElement taxonomyByBusinessSegmentFilterInput_LastUpdatedUser;

    //filter error msg
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement taxonomyByBusinessSegmentFilterErrorMsg;
    //Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[normalize-space()='10'])[1]")
    private WebElement taxonomyByBusinessSegmentPaginationButton10;
    @FindBy(xpath="((//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[normalize-space()='25'])[1]")
    private WebElement taxonomyByBusinessSegmentPaginationButton25;
    @FindBy(xpath="((//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[normalize-space()='50'])[1]")
    private WebElement taxonomyByBusinessSegmentPaginationButton50;
    @FindBy(xpath="((//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[normalize-space()='100'])[1]")
    private WebElement taxonomyByBusinessSegmentPaginationButton100;

    @FindBy(xpath="((//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[normalize-space()='Previous'])[1]")
    private WebElement taxonomyByBusinessSegmentPaginationButtonPrevious;
    @FindBy(xpath="((//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[normalize-space()='Next'])[1]")
    private WebElement taxonomyByBusinessSegmentPaginationButtonNext;
    @FindBy(xpath="((//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//button[normalize-space()='Go'])[1]")
    private WebElement taxonomyByBusinessSegmentPaginationButtonGo;
    //error msg
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//span[normalize-space()='There are no more pages']")
    private WebElement taxonomyByBusinessSegmentErrorMsgNoNextPage;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//span[normalize-space()='There are no previous pages']")
    private WebElement taxonomyByBusinessSegmentErrorMsgNoPreviousPage;

    //Data Table
    //sort buttons
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//th//div[@role='button' and normalize-space()='Business Segment Code']")
    private WebElement taxonomyByBusinessSegmentSortBtn_BusinessSegmentCode;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//th//div[@role='button' and normalize-space()='Business Segment Description']")
    private WebElement taxonomyByBusinessSegmentSortBtn_BusinessSegmentDescription;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//th//div[@role='button' and normalize-space()='Provider Type Code']")
    private WebElement taxonomyByBusinessSegmentSortBtn_ProviderTypeCode;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//th//div[@role='button' and normalize-space()='Provider Type Description']")
    private WebElement taxonomyByBusinessSegmentSortBtn_ProviderTypeDescription;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//th//div[@role='button' and normalize-space()='Effective Date']")
    private WebElement taxonomyByBusinessSegmentSortBtn_EffectiveDate;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//th//div[@role='button' and normalize-space()='Cancel Date']")
    private WebElement taxonomyByBusinessSegmentSortBtn_CancelDate;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//th//div[@role='button' and normalize-space()='Last Updated Date']")
    private WebElement taxonomyByBusinessSegmentSortBtn_LastUpdatedDate;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//th//div[@role='button' and normalize-space()='Last Updated User']")
    private WebElement taxonomyByBusinessSegmentSortBtn_LastUpdatedUser;
    //row
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[2]")
    private List<WebElement> taxonomyByBusinessSegment_dataList_BusinessSegmentCode;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[3]")
    private List<WebElement> taxonomyByBusinessSegment_dataList_BusinessSegmentDescription;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[4]")
    private List<WebElement> taxonomyByBusinessSegment_dataList_ProviderTypeCode;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[5]")
    private List<WebElement> taxonomyByBusinessSegment_dataList_ProviderTypeDescription;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[6]")
    private List<WebElement> taxonomyByBusinessSegment_dataList_EffectiveDate;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[7]")
    private List<WebElement> taxonomyByBusinessSegment_dataList_CancelDate;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[8]")
    private List<WebElement> taxonomyByBusinessSegment_dataList_LastUpdatedDate;
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[9]")
    private List<WebElement> taxonomyByBusinessSegment_dataList_LastUpdatedUser;

    //credentialDetails
//Credential Details
    @FindBy(xpath = "//*[text()=' Credential Details ']/preceding::button[1]")
    private WebElement credentialDetailsSection;
    @FindBy(xpath = "//*[text()=' Credential Details ']")
    private WebElement credentialDetails;

    //Filter
    //Buttons
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='Show Filters']")
    private WebElement credentialDetailsShowFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='Hide Filters']")
    private WebElement credentialDetailsHideFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='Apply Filters']")
    private WebElement credentialDetailsApplyFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='Clear Filters']")
    private WebElement credentialDetailsClearFiltersButton;
    //Input Filter
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//input[@id='CredentialType-filter']")
    private WebElement credentialDetailsFilterInput_CredentialType;

    //filter error msg
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement credentialDetailsFilterErrorMsg;
    //Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='10'])[1]")
    private WebElement credentialDetailsPaginationButton10;
    @FindBy(xpath="((//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='25'])[1]")
    private WebElement credentialDetailsPaginationButton25;
    @FindBy(xpath="((//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='50'])[1]")
    private WebElement credentialDetailsPaginationButton50;
    @FindBy(xpath="((//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='100'])[1]")
    private WebElement credentialDetailsPaginationButton100;

    @FindBy(xpath="((//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='Previous'])[1]")
    private WebElement credentialDetailsPaginationButtonPrevious;
    @FindBy(xpath="((//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='Next'])[1]")
    private WebElement credentialDetailsPaginationButtonNext;
    @FindBy(xpath="((//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//button[normalize-space()='Go'])[1]")
    private WebElement credentialDetailsPaginationButtonGo;
    //error msg
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//span[normalize-space()='There are no more pages']")
    private WebElement credentialDetailsErrorMsgNoNextPage;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//span[normalize-space()='There are no previous pages']")
    private WebElement credentialDetailsErrorMsgNoPreviousPage;

    //Data Table
    //sort buttons
    @FindBy(xpath = "(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//th[1]//div[@role='button']")
    private WebElement credentialDetailsSortButton_CredentialType;
    @FindBy(xpath = "(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//th[2]//div[@role='button']")
    private WebElement credentialDetailsSortButton_StatusEffectiveStartDate;
    @FindBy(xpath = "(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//th[3]//div[@role='button']")
    private WebElement credentialDetailsSortButton_StatusEffectiveEndDate;
    @FindBy(xpath = "(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//th[4]//div[@role='button']")
    private WebElement credentialDetailsSortButton_OriginalCredentialStartDate;
    @FindBy(xpath = "(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//th[5]//div[@role='button']")
    private WebElement credentialDetailsSortButton_RecredentialDate;
    @FindBy(xpath = "(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//th[6]//div[@role='button']")
    private WebElement credentialDetailsSortButton_LastUpdatedDate;
    @FindBy(xpath = "(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//th[7]//div[@role='button']")
    private WebElement credentialDetailsSortButton_LastUpdatedUser;
    //row

    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[1]")
    private List<WebElement> credentialDetails_dataList_CredentialType;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[2]")
    private List<WebElement> credentialDetails_dataList_StatusEffectiveStartDate;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[3]")
    private List<WebElement> credentialDetails_dataList_StatusEffectiveEndDate;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[4]")
    private List<WebElement> credentialDetails_dataList_OriginalCredentialStartDate;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[5]")
    private List<WebElement> credentialDetails_dataList_RecredentialDate;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[6]")
    private List<WebElement> credentialDetails_dataList_LastUpdatedDate;
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[7]")
    private List<WebElement> credentialDetails_dataList_LastUpdatedUser;


//npiDetails
//NPI Details
    @FindBy(xpath = "//*[text()=' NPI Details ']/preceding::button[1]")
    private WebElement npiDetailsSection;
    @FindBy(xpath = "//*[text()=' NPI Details ']")
    private WebElement npiDetails;
    //add row elements
    @FindBy(xpath = "((//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//input[@type='text'])[1]")
    private WebElement NPIDetailsOrganizationName;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//input[@id='tnpiStartDate-dp-input']")
    private WebElement NPIDetailsEffectiveDate;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[contains(.,'Show Filter')]")
    private WebElement NPIDetailsShowFilters;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[contains(.,'Apply Filter')]")
    private WebElement NPIDetailsApplyFilters;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[contains(.,'Clear Filter')]")
    private WebElement NPIDetailsClearFilters;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement NPIDetailsAddRow;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//uitk-icon[@iconname='save']")
    private WebElement NPIDetailsSave;
    @FindBy(xpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//tbody//td//a[contains(.,'delete row')]")
    private WebElement NPIDetailsDetailsDeleteButton;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//input[@id='IdentificationNumber-filter']")
    private WebElement NPIDetailsNameUsageTypeFilterInput;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//input[@id='IdentificationStatusType-filter']")
    private WebElement NPIDetailsOrgNameFilterInput;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//input[@id='SourceIdentifierValue-filter']")
    private WebElement NPIDetailsLastUpdateDateFilterInput;
    @FindBy(xpath = "(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//input[@id='PartyIdentificationLastUpdateUser-filter']")
    private WebElement NPIDetailsLastUpdateUserFilterInput;

    //NPI Pagination
    @FindBy(xpath="((//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[.=' Next '])[1]")
    private WebElement NPIDetails_Pagination_nextBtn;
    @FindBy(xpath="((//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[.=' Go '])[1]")
    private WebElement NPIDetails_Pagination_goBtn;
    @FindBy(xpath="((//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[.=' Previous '])[1]")
    private WebElement NPIDetails_Pagination_previousBtn;
    @FindBy(xpath="((//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private WebElement NPIDetails_Pagination_setLimit_100_Btn;
    @FindBy(xpath="((//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[contains(.,'50')])[1]")
    private WebElement NPIDetails_Pagination_setLimit_50_Btn;
    @FindBy(xpath="((//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[contains(.,'25')])[1]")
    private WebElement NPIDetails_Pagination_setLimit_25_Btn;
    @FindBy(xpath="((//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//button[contains(.,'10') and not(contains(.,'100'))])[1]")
    private WebElement NPIDetails_Pagination_setLimit_10_Btn;
    @FindBy(xpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//span[@id='hcoPaginationLevel1_top_error' and contains(.,'There are no more pages')]")
    private WebElement NPIDetails_Pagination_noNextPage_ErrorMsg;
    @FindBy(xpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//span[@id='hcoPaginationLevel1_top_error' and contains(.,'There are no previous pages')]")
    private WebElement NPIDetails_Pagination_noPrevPage_ErrorMsg;

    //sort buttons
    @FindBy(xpath="(//tr[contains(.,'NPI Details')]/following-sibling::tr)[1]//th//div[normalize-space()='National Provider Identifier' and @role='button']")
    private WebElement NPIDetailsSortButton_NationalProviderIdentifier;
    @FindBy(xpath="(//tr[contains(.,'NPI Details')]/following-sibling::tr)[1]//th//div[normalize-space()='NPI Status' and @role='button']")
    private WebElement NPIDetailsSortButton_NPIStatus;
    @FindBy(xpath="(//tr[contains(.,'NPI Details')]/following-sibling::tr)[1]//th//div[normalize-space()='NPI Source Type Code' and @role='button']")
    private WebElement NPIDetailsSortButton_NPISourceTypeCode;
    @FindBy(xpath="(//tr[contains(.,'NPI Details')]/following-sibling::tr)[1]//th//div[normalize-space()='NPI Start Date' and @role='button']")
    private WebElement NPIDetailsSortButton_NPIStartDate;
    @FindBy(xpath="(//tr[contains(.,'NPI Details')]/following-sibling::tr)[1]//th//div[normalize-space()='NPI Cancel Date' and @role='button']")
    private WebElement NPIDetailsSortButton_NPICancelDate;
    @FindBy(xpath="(//tr[contains(.,'NPI Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Last Updated Date' and @role='button']")
    private WebElement NPIDetailsSortButton_LastUpdatedDate;

@FindBy(xpath="(//tr[contains(.,'NPI Details')]/following-sibling::tr)[1]//th//div[normalize-space()='Last Updated User' and @role='button']")
private WebElement NPIDetailsSortButton_LastUpdatedUser;
    //list
    private String NPIDetailsNpi_listXpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//tbody//td[3-"+pivotIndex+"]";
    private String NPIDetailsNpiStatus_listXpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//tbody//td[4-"+pivotIndex+"]";
    private String NPIDetailsNpiSourceCodeType_listXpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//tbody//td[5-"+pivotIndex+"]";
    private String NPIDetailsNpiStartDate_listXpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//tbody//td[6-"+pivotIndex+"]";
    private String NPIDetailsNpiCancelDate_listXpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//tbody//td[7-"+pivotIndex+"]";
    private String NPIDetailsLastUpdatedDate_listXpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//tbody//td[8-"+pivotIndex+"]";
    private String NPIDetailsLastUpdateUser_listXpath="(//td[contains(.,'NPI Details')]/../following-sibling::tr)[1]//tbody//td[9-"+pivotIndex+"]";


//identificationDetails
//Identification Details
    @FindBy(xpath = "//*[text()=' Identification Details ']/preceding::button[1]")
    private WebElement identificationDetailsSection;
    @FindBy(xpath = "//*[text()=' Identification Details ']")
    private WebElement identificationDetails;

    //Filter
    //Buttons
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='Show Filters']")
    private WebElement identificationDetailsShowFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='Hide Filters']")
    private WebElement identificationDetailsHideFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='Apply Filters']")
    private WebElement identificationDetailsApplyFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='Clear Filters']")
    private WebElement identificationDetailsClearFiltersButton;
    //Input Filter
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//input[@id='IdentificationType-filter']")
    private WebElement identificationDetailsFilterInput_IdentificationType;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//input[@id='IdentificationNumber-filter']")
    private WebElement identificationDetailsFilterInput_IdentificationNumber;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//input[@id='IdentificationStatusType-filter']")
    private WebElement identificationDetailsFilterInput_IdentificationStatusType;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//input[@id='IdentificationIssueLocation-filter']")
    private WebElement identificationDetailsFilterInput_IdentificationIssueLocation;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//input[@id='PartyIdentificationLastUpdateUser-filter']")
    private WebElement identificationDetailsFilterInput_LastUpdateUser;


    //filter error msg
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement identificationDetailsFilterErrorMsg;
    //Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='10'])[1]")
    private WebElement identificationDetailsPaginationButton10;
    @FindBy(xpath="((//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='25'])[1]")
    private WebElement identificationDetailsPaginationButton25;
    @FindBy(xpath="((//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='50'])[1]")
    private WebElement identificationDetailsPaginationButton50;
    @FindBy(xpath="((//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='100'])[1]")
    private WebElement identificationDetailsPaginationButton100;

    @FindBy(xpath="((//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='Previous'])[1]")
    private WebElement identificationDetailsPaginationButtonPrevious;
    @FindBy(xpath="((//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='Next'])[1]")
    private WebElement identificationDetailsPaginationButtonNext;
    @FindBy(xpath="((//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//button[normalize-space()='Go'])[1]")
    private WebElement identificationDetailsPaginationButtonGo;
    //error msg
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//span[normalize-space()='There are no more pages']")
    private WebElement identificationDetailsErrorMsgNoNextPage;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//span[normalize-space()='There are no previous pages']")
    private WebElement identificationDetailsErrorMsgNoPreviousPage;

    //Data Table
    //sort buttons
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[1]//div[@role='button']")
    private WebElement identificationDetailsSortButton_IdentificationType;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[2]//div[@role='button']")
    private WebElement identificationDetailsSortButton_IdentificationNumber;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[3]//div[@role='button']")
    private WebElement identificationDetailsSortButton_IdentificationStatusType;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[4]//div[@role='button']")
    private WebElement identificationDetailsSortButton_IdentificationExpiryDate;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[5]//div[@role='button']")
    private WebElement identificationDetailsSortButton_EffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[6]//div[@role='button']")
    private WebElement identificationDetailsSortButton_CancelDate;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[7]//div[@role='button']")
    private WebElement identificationDetailsSortButton_IdentificationIssueLocation;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[8]//div[@role='button']")
    private WebElement identificationDetailsSortButton_SourceIdentifierValue;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[9]//div[@role='button']")
    private WebElement identificationDetailsSortButton_LastUpdatedDate;
    @FindBy(xpath = "(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//th[10]//div[@role='button']")
    private WebElement identificationDetailsSortButton_LastUpdatedUser;
    //row
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[1]")
    private List<WebElement> identificationDetails_dataList_IdentificationType;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[2]")
    private List<WebElement> identificationDetails_dataList_IdentificationNumber;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[3]")
    private List<WebElement> identificationDetails_dataList_IdentificationStatusType;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[4]")
    private List<WebElement> identificationDetails_dataList_IdentificationExpiryDate;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[5]")
    private List<WebElement> identificationDetails_dataList_EffectiveDate;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[6]")
    private List<WebElement> identificationDetails_dataList_CancelDate;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[7]")
    private List<WebElement> identificationDetails_dataList_IdentificationIssueLocation;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[8]")
    private List<WebElement> identificationDetails_dataList_SourceIdentifierValue;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[9]")
    private List<WebElement> identificationDetails_dataList_LastUpdatedDate;
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[10]")
    private List<WebElement> identificationDetails_dataList_LastUpdatedUser;

//electronicCommunications
//Electronic Communications
    @FindBy(xpath = "//*[text()=' Electronic Communications ']/preceding::button[1]")
    private WebElement electronicCommunicationsSection;
    @FindBy(xpath = "//*[text()=' Electronic Communications ']")
    private WebElement electronicCommunications;

    //Filter
    //Buttons
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='Show Filters']")
    private WebElement electronicCommunicationsShowFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='Hide Filters']")
    private WebElement electronicCommunicationsHideFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='Apply Filters']")
    private WebElement electronicCommunicationsApplyFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='Clear Filters']")
    private WebElement electronicCommunicationsClearFiltersButton;
    //Input Filter
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//input[@id='ContactMethodValue-filter']")
    private WebElement electronicCommunicationsFilterInput_ContactMethodValue;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//input[@id='CommunicationStatus-filter']")
    private WebElement electronicCommunicationsFilterInput_CommunicationStatus;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//input[@id='ReferenceNumber-filter']")
    private WebElement electronicCommunicationsFilterInput_EmailWebAddress;

    //filter error msg
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement electronicCommunicationsFilterErrorMsg;
    //Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='10'])[1]")
    private WebElement electronicCommunicationsPaginationButton10;
    @FindBy(xpath="((//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='25'])[1]")
    private WebElement electronicCommunicationsPaginationButton25;
    @FindBy(xpath="((//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='50'])[1]")
    private WebElement electronicCommunicationsPaginationButton50;
    @FindBy(xpath="((//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='100'])[1]")
    private WebElement electronicCommunicationsPaginationButton100;

    @FindBy(xpath="((//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='Previous'])[1]")
    private WebElement electronicCommunicationsPaginationButtonPrevious;
    @FindBy(xpath="((//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='Next'])[1]")
    private WebElement electronicCommunicationsPaginationButtonNext;
    @FindBy(xpath="((//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//button[normalize-space()='Go'])[1]")
    private WebElement electronicCommunicationsPaginationButtonGo;
    //error msg
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//span[normalize-space()='There are no more pages']")
    private WebElement electronicCommunicationsErrorMsgNoNextPage;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//span[normalize-space()='There are no previous pages']")
    private WebElement electronicCommunicationsErrorMsgNoPreviousPage;

    //Data Table
    //sort buttons
    @FindBy(xpath = "(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//th[1]//div[@role='button']")
    private WebElement electronicCommunicationsSortButton_CommunicationType;
    @FindBy(xpath = "(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//th[2]//div[@role='button']")
    private WebElement electronicCommunicationsSortButton_CommunicationStatus;
    @FindBy(xpath = "(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//th[3]//div[@role='button']")
    private WebElement electronicCommunicationsSortButton_EmailWebAddress;
    @FindBy(xpath = "(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//th[4]//div[@role='button']")
    private WebElement electronicCommunicationsSortButton_EffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//th[5]//div[@role='button']")
    private WebElement electronicCommunicationsSortButton_CancelDate;
    @FindBy(xpath = "(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//th[6]//div[@role='button']")
    private WebElement electronicCommunicationsSortButton_LastUpdateDate;
    @FindBy(xpath = "(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//th[7]//div[@role='button']")
    private WebElement electronicCommunicationsSortButton_LastUpdateUser;
    //row
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[1]")
    private List<WebElement> electronicCommunications_dataList_CommunicationType;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[2]")
    private List<WebElement> electronicCommunications_dataList_CommunicationStatus;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[3]")
    private List<WebElement> electronicCommunications_dataList_EmailWebAddress;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[4]")
    private List<WebElement> electronicCommunications_dataList_EffectiveDate;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[5]")
    private List<WebElement> electronicCommunications_dataList_CancelDate;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[6]")
    private List<WebElement> electronicCommunications_dataList_LastUpdateDate;
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[7]")
    private List<WebElement> electronicCommunications_dataList_LastUpdateUser;



    //alternateIdentifiersSection
    @FindBy(xpath = "//*[text()=' Alternate Identifiers ']")
    private WebElement alternateIdentifiers;
    @FindBy(xpath = "//*[text()=' Alternate Identifiers ']/preceding::button[1]")
    private WebElement alternateIdentifiersSection;
    @FindBy(xpath = ".//div[@id='hcoAltIdentAdminSystemValue']/div")
    private WebElement AlternateIdentifiersIdentifierType;
    @FindBy(xpath = ".//div[@id='hcoAltIdentAdminSystemValue']//ul[@class='uitk-c-dropdown__list']/li")
    private List<WebElement> AlternateIdentifiersIdentifierTypeList;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='hcoAltIdentiStDt-dp-input']")
    private WebElement AlternateIdentifiersEffectiveDate;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers')]/../following-sibling::tr)[1]//button[@class='uitk-c-date-picker__button']")
    private WebElement AlternateIdentifiersDatePicker;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers')and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement AlternateIdentifiersAddRow;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Show Filter')]")
    private WebElement AlternateIdentifiersShowFilters;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//uitk-icon[@iconname='save']")
    private WebElement AlternateIdentifiersSave;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers')and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//uitk-icon[@iconname='close']")
    private WebElement AlternateIdentifiersClose;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers')and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//input[@id='AdminPartyId']")
    private WebElement AlternateIdentifiersIdentifierValue;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers')and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td//a[contains(.,'delete row')]")
    private WebElement AlternateIdentifiersDeleteButton;
    //AltID Pagination
    @FindBy(xpath="((//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[.=' Next '])[1]")
    private WebElement alternateId_Pagination_nextBtn;
    @FindBy(xpath="((//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[.=' Go '])[1]")
    private WebElement alternateId_Pagination_goBtn;
    @FindBy(xpath="((//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[.=' Previous '])[1]")
    private WebElement alternateId_Pagination_previousBtn;
    @FindBy(xpath="((//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private WebElement alternateId_Pagination_setLimit_100_Btn;
    @FindBy(xpath="((//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[contains(.,'50')])[1]")
    private WebElement alternateId_Pagination_setLimit_50_Btn;
    @FindBy(xpath="((//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[contains(.,'25')])[1]")
    private WebElement alternateId_Pagination_setLimit_25_Btn;
    @FindBy(xpath="((//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[contains(.,'10') and not(contains(.,'100'))])[1]")
    private WebElement alternateId_Pagination_setLimit_10_Btn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers')]/../following-sibling::tr)[1]//span[@id='hcoPaginationLevel1_top_error' and contains(.,'There are no more pages')]")
    private WebElement altId_Pagination_noNextPage_ErrorMsg;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers')]/../following-sibling::tr)[1]//span[@id='hcoPaginationLevel1_top_error' and contains(.,'There are no previous pages')]")
    private WebElement altId_Pagination_noPrevPage_ErrorMsg;
    //AlternateId table Element List
    @FindBy(xpath ="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[.='edit']//a[contains(.,'edit')]")
    private List<WebElement> edit_AltenateId_editBtn_List;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[1]//a[contains(.,'save')]")
    private WebElement edit_AltenateId_saveBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[1]//a[2]")
    private WebElement edit_AltenateId_closeBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[4]//input")
    private WebElement edit_AltenateId_effDateInput;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[5]//input")
    private WebElement edit_AltenateId_cancleDateInput;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[@id='hcoAltIdentInactReasonTpCdValue']//div[@role='button']")
    private WebElement edit_AltenateId_CancelReason_dropDownBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[@id='hcoAltIdentUncollapseInd']//div[@role='button']")
    private WebElement edit_AltenateId_Uncolapse_dropDownBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//uitk-dropdown[@id='hcoAltIdentUncollapseInd']//li")
    private List<WebElement> edit_AlternateId_UnColapse_optionList;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//uitk-dropdown[@id='hcoAltIdentInactReasonTpCdValue']//li")
    private List<WebElement> edit_AlternateId_CancelReason_optionList;


    //Sort Buttons
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[contains(.,'Identifier Type') and @role='button']")
    private WebElement altIdHco_IdentifierType_sortBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[contains(.,'Identifier Value') and @role='button']")
    private WebElement altIdHco_IdentifierValue_sortBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[contains(.,'Effective Date') and @role='button']")
    private WebElement altIdHco_effDate_sortBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[contains(.,'Cancel Date') and @role='button']")
    private WebElement altIdHco_cancelDate_sortBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[contains(.,'Cancel Reason') and @role='button']")
    private WebElement altIdHco_cancelReason_sortBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[contains(.,'UnCollapse') and @role='button']")
    private WebElement altIdHco_unCollapse_sortBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[contains(.,'Last Update Date') and @role='button']")
    private WebElement altIdHco_lastUpdateDate_sortBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//div[contains(.,'Last Update User') and @role='button']")
    private WebElement altIdHco_lastUpdateUser_sortBtn;

    //Filters
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[.='Show Filters']")
    private WebElement altIdHco_showFilterBtn;
    @FindBy(xpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[.='Hide Filters']")
    private WebElement altIdHco_hideFilterBtn;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[contains(.,'Apply Filters')]")
    private WebElement altIdHco_applyFilterBtn;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//button[contains(.,'Clear Filters')]")
    private WebElement altIdHco_clearFilterBtn;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//input[@id='AdminSystemValue-filter']")
    private WebElement altIdHco_filter_idTypeInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//input[@id='AdminPartyId-filter']")
    private WebElement altIdHco_filter_idValueInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//input[@id='InactReasonTpCdValue-filter']")
    private WebElement altIdHco_filter_cancelReasonInput;
    @FindBy(xpath = "(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//input[@id='ContEquivLastUpdateUser-filter']")
    private WebElement altIdHco_filter_lastUpdateUserInput;

    //Warning Messageser
    //Uncollapse Warning
    @FindBy(xpath = "//div[@id='hcoAltIdentfyUncolapsIndPopUp_main']//button[contains(.,'Close')]")
    private WebElement altIdUpdate_Uncollapse_Y_Confirm_closeBtn;
    @FindBy(xpath = "//div[@id='hcoAltIdentfyUncolapsIndPopUp_main']//button[contains(.,'Yes')]")
    private WebElement altIdUpdate_Uncollapse_Y_Confirm_yesBtn;
    @FindBy(xpath = "//div[@id='hcoAltIdentfyUncolapsIndPopUp_main']//button[contains(.,'No')]")
    private WebElement altIdUpdate_Uncollapse_Y_Confirm_noBtn;
    @FindBy(xpath = "//div[@id='hcoAltIdentfyUncolapsIndPopUp_main']//h1[contains(.,'Warning')]")
    private WebElement altIdUpdate_Uncollapse_Y_Confirm_Warning_popupHeading;
    @FindBy(xpath = "//div[@id='hcoAltIdentfyUncolapsIndPopUp_main']//p") //Are you sure you want to update UnCollapse 'Y' in record(s)?
    private WebElement altIdUpdate_Uncollapse_Y_Confirm_Warning_popupMsg;

    //list
    private String altId_id_val_listXpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[3-"+pivotIndex+"]";
    private String altId_id_type_listXpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[2-"+pivotIndex+"]";
    private String altId_effDate_listXpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[4-"+pivotIndex+"]";
    private String altId_cancelDate_listXpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[5-"+pivotIndex+"]";
    private String altId_cancelReason_listXpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[6-"+pivotIndex+"]";
    private String altId_unCollapse_listXpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[7-"+pivotIndex+"]";
    private String altId_lastUpdateDate_listXpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[8-"+pivotIndex+"]";
    private String altId_lastUpdateUser_listXpath="(//td[contains(.,'Alternate Identifiers') and not(contains(.,'NICE'))]/../following-sibling::tr)[1]//tbody//td[9-"+pivotIndex+"]";

    //niceAlternateIdentifiersSection
    @FindBy(xpath = "//*[text()=' NICE Alternate Identifiers ']")
    private WebElement niceAlternateIdentifiers;
    @FindBy(xpath = "//*[text()=' NICE Alternate Identifiers ']/preceding::button[1]")
    private WebElement niceAlternateIdentifiersSection;
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//a/span[text()='Add Row']")
    private WebElement NICEAlternateIdentifiersAddRow;

    @FindBy(xpath = "((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='AdminClientId1'])")
    private  WebElement NICEGroupID;
    @FindBy(xpath = "((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='AdminClientId2'])")
    private  WebElement NICEFacilityID;
    @FindBy(xpath = "((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='OtherName'])")
    private  WebElement NICEGroupName;
    @FindBy(xpath = "((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='OtherName2'])")
    private  WebElement NICEFacilityName;
    @FindBy(xpath = "(//td[contains(.,'Alternate Name Details')]/../following-sibling::tr)[1]//input[@id='hco-altname-startDt-dp-input']")
    private WebElement AlternateNameDetailsEffectiveDate;
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='niceStartDate-dp-input']")
    private WebElement NICEEffectiveDate;
    @FindBy(xpath = ".//div[@id='hconiceAltIdentProviderValue']/div")
    private WebElement NICEGroupType;
    @FindBy(xpath = ".//div[@id='hconiceAltIdentProviderValue']//ul/li")
    private List<WebElement> NICEGroupTypeList;
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//uitk-icon[@iconname='save']")
    private WebElement NICESave;
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Show Filter')]")
    private WebElement NICEAlternateIdentifierShowFilters;
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Apply Filter')]")
    private WebElement NICEAlternateIdentifierApplyFilters;
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Clear Filter')]")
    private WebElement NICEAlternateIdentifierClearFilters;
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//tbody//td//a[contains(.,'delete row')]")
    private WebElement NICEAlternateIdentifiersDeleteButton;

    //input
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='AdminClientId1-filter']")
    private WebElement NICEAltIdGroupIdFilterInput;
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='AdminClientId2-filter']")
    private WebElement NICEAltIdFacilityIdFilterInput;
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='ProviderValue-filter']")
    private WebElement NICEAltIdGroupTypeFilterInput;
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='OtherName-filter']")
    private WebElement NICEAltIdGroupNameFilterInput;
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='EndReasonValue-filter']")
    private WebElement NICEAltIdCancelReasonFilterInput;
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//input[@id='XContEntityEquivLastUpdateUser-filter']")
    private WebElement NICEAltIdLastUpdateUserFilterInput;


    //Update buttons
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//td//a[contains(.,'edit')]")
    private List<WebElement> niceAltId_HCO_editBtnList;
    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//a[contains(.,'save')]")
    private WebElement niceAltId_HCO_editSaveBtn;
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//a[2]")
    private WebElement niceAltId_HCO_editCloseBtn;

    @FindBy(xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//input[@id='niceCancelDate-dp-input']")
    private WebElement niceAltId_HCO_editCancleDtInput;
    //Pagination
    @FindBy(xpath="((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'100')])[1]")
    private WebElement niceAltId_Pagination_setLimit100Btn;
    @FindBy(xpath="((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'50')])[1]")
    private WebElement niceAltId_Pagination_setLimit50Btn;
    @FindBy(xpath="((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'25')])[1]")
    private WebElement niceAltId_Pagination_setLimit25Btn;
    @FindBy(xpath="((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'10') and not(contains(.,'100'))])[1]")
    private WebElement niceAltId_Pagination_setLimit10Btn;

    @FindBy(xpath = "((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Next')])[1]")
    private WebElement niceAltId_Pagination_nextBtn;
    @FindBy(xpath = "((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Previous')])[1]")
    private WebElement niceAltId_Pagination_PrevBtn;
    @FindBy(xpath = "((//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//button[contains(.,'Go')])[1]")
    private WebElement niceAltId_Pagination_goBtn;
    //pagination errors
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//span[contains(.,'There are no more pages')]")
    private WebElement niceAltId_noNextPage_errorMsg;
    @FindBy(xpath = "(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//span[contains(.,'There are no previous pages')]")
    private WebElement niceAltId_noPrevPage_errorMsg;

    //sort button
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Group Id' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_GroupId;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Facility Id' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_FacilityId;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Group Type' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_GroupType;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Group Name' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_GroupName;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Facility Name' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_FacilityName;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Effective Date' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_EffectiveDate;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Cancel Date' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_CancelDate;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Cancel Reason' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_CancelReason;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Last Update Date' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_LastUpdateDate;
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//th//div[normalize-space()='Last Update User' and @role='button']")
    private WebElement niceAltId_HCO_sortBtn_LastUpdateUser;

    //List Xpath
    private String niceAltId_HCO_GrpId_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[2-"+pivotIndex+"]";
    private String niceAltId_HCO_FacId_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[3-"+pivotIndex+"]";
    private String niceAltId_HCO_GroupType_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[4-"+pivotIndex+"]";
    private String niceAltId_HCO_GroupName_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[5-"+pivotIndex+"]";
    private String niceAltId_HCO_FacName_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[6-"+pivotIndex+"]";
    private String niceAltId_HCO_EffDate_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[7-"+pivotIndex+"]";
    private String niceAltId_HCO_CancelDate_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[8-"+pivotIndex+"]";
    private String niceAltId_HCO_CancelReason_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[9-"+pivotIndex+"]";
    private String niceAltId_HCO_LastUpdateDate_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[10-"+pivotIndex+"]";
    private String niceAltId_HCO_LastUpdateUser_List_Xpath="(//td[contains(.,'NICE Alternate Identifiers')]/../following-sibling::tr)[1]//table[@id='otherIdentifiers-source-record-table']//tbody//td[11-"+pivotIndex+"]";

//TINs Used
    @FindBy(xpath = "//*[text()=' TINs Used ']")
    private WebElement tinsUsed;
    //expand buttons
    @FindBy(xpath = "//*[text()=' TINs Used ']/preceding::button[1]")
    private WebElement tinsUsedSection;
        //expand buttons
        //Filter
        //Buttons
     @FindBy(xpath="(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='Show Filters']")
     private WebElement tinsUsedShowFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='Hide Filters']")
    private WebElement tinsUsedHideFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='Apply Filters']")
    private WebElement tinsUsedApplyFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='Clear Filters']")
    private WebElement tinsUsedClearFiltersButton;
    //Input Filter
    @FindBy(xpath = "(//td[contains(.,'TINs Used')]/../following-sibling::tr)[1]//input[@id='TaxId-filter']")
    private WebElement tinsUsedFilterInput_TaxId;
    @FindBy(xpath = "(//td[contains(.,'TINs Used')]/../following-sibling::tr)[1]//input[@id='TaxIdType-filter']")
    private WebElement tinsUsedFilterInput_TaxIdType;
    @FindBy(xpath = "(//td[contains(.,'TINs Used')]/../following-sibling::tr)[1]//input[@id='SPrelationShipKey-filter']")
    private WebElement tinsUsedFilterInput_SPRelationShipKey;


    //filter error msg
    @FindBy(xpath="(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement tinsUsedFilterErrorMsg;
    //Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='10'])[1]")
    private WebElement tinsUsedPaginationButton10;
    @FindBy(xpath="((//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='25'])[1]")
    private WebElement tinsUsedPaginationButton25;
    @FindBy(xpath="((//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='50'])[1]")
    private WebElement tinsUsedPaginationButton50;
    @FindBy(xpath="((//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='100'])[1]")
    private WebElement tinsUsedPaginationButton100;

    @FindBy(xpath="((//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='Previous'])[1]")
    private WebElement tinsUsedPaginationButtonPrevious;
    @FindBy(xpath="((//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='Next'])[1]")
    private WebElement tinsUsedPaginationButtonNext;
    @FindBy(xpath="((//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//button[normalize-space()='Go'])[1]")
    private WebElement tinsUsedPaginationButtonGo;
    //error msg
    @FindBy(xpath="(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//span[normalize-space()='There are no more pages']")
    private WebElement tinsUsedErrorMsgNoNextPage;
    @FindBy(xpath="(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//span[normalize-space()='There are no previous pages']")
    private WebElement tinsUsedErrorMsgNoPreviousPage;
        //Data Table
    //sort buttons
    @FindBy(xpath = "(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//th[1]//div[@role='button']")
    private WebElement tinsUsedSortButton_TinURL;
    @FindBy(xpath = "(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//th[2]//div[@role='button']")
    private WebElement tinsUsedSortButton_TinType;
    @FindBy(xpath = "(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//th[3]//div[@role='button']")
    private WebElement tinsUsedSortButton_EffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//th[4]//div[@role='button']")
    private WebElement tinsUsedSortButton_CancelDate;
    @FindBy(xpath = "(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//th[5]//div[@role='button']")
    private WebElement tinsUsedSortButton_SPRelationShipKey; //row
    //Record List
    @FindBy(xpath="(//td[contains(.,'TINs Used')]/../following-sibling::tr)[1]//a")
    private List<WebElement> hcoTinsUsed_TinURL_Lists;
    @FindBy(xpath="(//td[contains(.,'TINs Used')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//td[2]")
    private List<WebElement> hcoTinsUsed_TinTypeLists;
    @FindBy(xpath="(//td[contains(.,'TINs Used')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//td[3]")
    private List<WebElement> hcoTinsUsed_dataLists_effDt;
    @FindBy(xpath="(//td[contains(.,'TINs Used')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//td[4]")
    private List<WebElement> hcoTinsUsed_dataLists_canDt;
    @FindBy(xpath="(//td[contains(.,'TINs Used')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//td[5]")
    private List<WebElement> hcoTinsUsed_dataLists_SPRelationShipKey;

//TINs Owned
    @FindBy(xpath = "//*[text()=' TINs Owned ']")
    private WebElement tinsOwned;
    //expand buttons
    @FindBy(xpath = "//*[text()=' TINs Owned ']/preceding::button[1]")
    private WebElement tinsOwnedSection;

        //Filter
        //Buttons
    @FindBy(xpath="(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='Show Filters']")
    private WebElement tinsOwnedShowFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='Hide Filters']")
    private WebElement tinsOwnedHideFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='Apply Filters']")
    private WebElement tinsOwnedApplyFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='Clear Filters']")
    private WebElement tinsOwnedClearFiltersButton;
    //Input Filter
    @FindBy(xpath = "(//td[contains(.,'TINs Owned')]/../following-sibling::tr)[1]//input[@id='TaxId_TinOwn-filter']")
    private WebElement tinsOwnedFilterInput_TaxId;
    @FindBy(xpath = "(//td[contains(.,'TINs Owned')]/../following-sibling::tr)[1]//input[@id='TaxIdType-filter']")
    private WebElement tinsOwnedFilterInput_TaxIdType;
    //filter error msg
    @FindBy(xpath="(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement tinsOwnedFilterErrorMsg;
    //Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='10'])[1]")
    private WebElement tinsOwnedPaginationButton10;
    @FindBy(xpath="((//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='25'])[1]")
    private WebElement tinsOwnedPaginationButton25;
    @FindBy(xpath="((//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='50'])[1]")
    private WebElement tinsOwnedPaginationButton50;
    @FindBy(xpath="((//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='100'])[1]")
    private WebElement tinsOwnedPaginationButton100;

    @FindBy(xpath="((//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='Previous'])[1]")
    private WebElement tinsOwnedPaginationButtonPrevious;
    @FindBy(xpath="((//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='Next'])[1]")
    private WebElement tinsOwnedPaginationButtonNext;
    @FindBy(xpath="((//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//button[normalize-space()='Go'])[1]")
    private WebElement tinsOwnedPaginationButtonGo;
    //error msg
    @FindBy(xpath="(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//span[normalize-space()='There are no more pages']")
    private WebElement tinsOwnedErrorMsgNoNextPage;
    @FindBy(xpath="(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//span[normalize-space()='There are no previous pages']")
    private WebElement tinsOwnedErrorMsgNoPreviousPage;

    //sort buttons
    @FindBy(xpath = "(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//th[1]//div[@role='button']")
    private WebElement tinsOwnedSortButton_TinURL;
    @FindBy(xpath = "(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//th[2]//div[@role='button']")
    private WebElement tinsOwnedSortButton_TinType;
    @FindBy(xpath = "(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//th[3]//div[@role='button']")
    private WebElement tinsOwnedSortButton_EffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//th[4]//div[@role='button']")
    private WebElement tinsOwnedSortButton_CancelDate;

    //row
//Data Table
    @FindBy(xpath="(//td[contains(.,'TINs Owned')]/../following-sibling::tr)[1]//a")
    private List<WebElement> hcoTinsOwned_TinURL_Lists;
    @FindBy(xpath="(//td[contains(.,'TINs Owned')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//td[2]")
    private List<WebElement> hcoTinsOwned_TinTypeLists;
    @FindBy(xpath="(//td[contains(.,'TINs Owned')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//td[3]")
    private List<WebElement> hcoTinsOwned_dataLists_effDt;
    @FindBy(xpath="(//td[contains(.,'TINs Owned')]/../following-sibling::tr)[1]//tbody[@id='hcoLevel1Details']//td[4]")
    private List<WebElement> hcoTinsOwned_dataLists_canDt;


//Process Exception
    @FindBy(xpath = "//*[text()=' Process Exception ']")
    private WebElement processException;

    //expand buttons
    @FindBy(xpath = "//*[text()=' Process Exception ']/preceding::button[1]")
    private WebElement processExceptionSection;

    //Filter
    //Buttons
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='Show Filters']")
    private WebElement processExceptionShowFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='Hide Filters']")
    private WebElement processExceptionHideFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='Apply Filters']")
    private WebElement processExceptionApplyFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='Clear Filters']")
    private WebElement processExceptionClearFiltersButton;
    //Input Filter
    @FindBy(xpath = "(//td[contains(.,'Process Exception')]/../following-sibling::tr)[1]//input[@id='ProcessExceptionCode-filter']")
    private WebElement processExceptionFilterInput_ProcessExceptionCode;
    @FindBy(xpath = "(//td[contains(.,'Process Exception')]/../following-sibling::tr)[1]//input[@id='ProcessExceptionCodeDescription-filter']")
    private WebElement processExceptionFilterInput_ProcessExceptionCodeDescription;

    //filter error msg
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement processExceptionFilterErrorMsg;
    //Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='10'])[1]")
    private WebElement processExceptionPaginationButton10;
    @FindBy(xpath="((//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='25'])[1]")
    private WebElement processExceptionPaginationButton25;
    @FindBy(xpath="((//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='50'])[1]")
    private WebElement processExceptionPaginationButton50;
    @FindBy(xpath="((//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='100'])[1]")
    private WebElement processExceptionPaginationButton100;

    @FindBy(xpath="((//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='Previous'])[1]")
    private WebElement processExceptionPaginationButtonPrevious;
    @FindBy(xpath="((//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='Next'])[1]")
    private WebElement processExceptionPaginationButtonNext;
    @FindBy(xpath="((//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//button[normalize-space()='Go'])[1]")
    private WebElement processExceptionPaginationButtonGo;
    //error msg
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//span[normalize-space()='There are no more pages']")
    private WebElement processExceptionErrorMsgNoNextPage;
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//span[normalize-space()='There are no previous pages']")
    private WebElement processExceptionErrorMsgNoPreviousPage;

        //Data Table
        //sort buttons
    @FindBy(xpath = "(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//th[1]//div[@role='button']")
    private WebElement processExceptionSortButton_ProcessExceptionCode;
    @FindBy(xpath = "(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//th[2]//div[@role='button']")
    private WebElement processExceptionSortButton_ProcessExceptionCodeDescription;
    @FindBy(xpath = "(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//th[3]//div[@role='button']")
    private WebElement processExceptionSortButton_ProcessExceptionEffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//th[4]//div[@role='button']")
    private WebElement processExceptionSortButton_ProcessExceptionCancelDate;
    @FindBy(xpath = "(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//th[5]//div[@role='button']")
    private WebElement processExceptionSortButton_LastUpdateDate;
        //row
     @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//tbody//td[1]")
     private List<WebElement> processException_dataList_ProcessExceptionCode;
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//tbody//td[2]")
    private List<WebElement> processException_dataList_ProcessExceptionCodeDescription;
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//tbody//td[3]")
    private List<WebElement> processException_dataList_ProcessExceptionEffectiveDate;
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//tbody//td[4]")
    private List<WebElement> processException_dataList_ProcessExceptionCancelDate;
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//tbody//td[5]")
    private List<WebElement> processException_dataList_LastUpdateDate;



//Sanction Data
    @FindBy(xpath = "//*[text()=' Sanction Data ']")
    private WebElement sanctionData;
    //expand buttons
    @FindBy(xpath = "//*[text()=' Sanction Data ']/preceding::button[1]")
    private WebElement sanctionDataSection;
        //Filter
        //Buttons
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='Show Filters']")
    private WebElement sanctionDataShowFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='Hide Filters']")
    private WebElement sanctionDataHideFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='Apply Filters']")
    private WebElement sanctionDataApplyFiltersButton;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='Clear Filters']")
    private WebElement sanctionDataClearFiltersButton;
    //Input Filter

    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[1]")
    private WebElement sanctionDataFilterInput_SanctionIdentifier;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[2]")
    private WebElement sanctionDataFilterInput_SanctionBoardCode;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[3]")
    private WebElement sanctionDataFilterInput_SanctionBoardDescription;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[4]")
    private WebElement sanctionDataFilterInput_SanctionStatus;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[5]")
    private WebElement sanctionDataFilterInput_SanctionDescription;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[6]")
    private WebElement sanctionDataFilterInput_SanctionStateProvinceCode;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[7]")
    private WebElement sanctionDataFilterInput_SanctionSourceCode;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[8]")
    private WebElement sanctionDataFilterInput_SanctionSourceDescription;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[9]")
    private WebElement sanctionDataFilterInput_SanctionEffectiveDate;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[10]")
    private WebElement sanctionDataFilterInput_EndOfLicenseIndicator;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[11]")
    private WebElement sanctionDataFilterInput_SanctionEnteredDate;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[12]")
    private WebElement sanctionDataFilterInput_EndSanctionDate;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[13]")
    private WebElement sanctionDataFilterInput_SanctionFineAmount;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[14]")
    private WebElement sanctionDataFilterInput_SanctionReasonText;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[15]")
    private WebElement sanctionDataFilterInput_SanctionConditionText;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[16]")
    private WebElement sanctionDataFilterInput_SanctionLastUpdatedDate;
    @FindBy(xpath = "((//td[contains(.,'Sanction Data')]/../following-sibling::tr)[1]//input[contains(@id,'filter')])[17]")
    private WebElement sanctionDataFilterInput_LastUpdatedDate;
    //filter error msg
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement sanctionDataFilterErrorMsg;
    //Pagination
    //buttons
    @FindBy(xpath="((//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='10'])[1]")
    private WebElement sanctionDataPaginationButton10;
    @FindBy(xpath="((//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='25'])[1]")
    private WebElement sanctionDataPaginationButton25;
    @FindBy(xpath="((//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='50'])[1]")
    private WebElement sanctionDataPaginationButton50;
    @FindBy(xpath="((//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='100'])[1]")
    private WebElement sanctionDataPaginationButton100;

    @FindBy(xpath="((//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='Previous'])[1]")
    private WebElement sanctionDataPaginationButtonPrevious;
    @FindBy(xpath="((//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='Next'])[1]")
    private WebElement sanctionDataPaginationButtonNext;
    @FindBy(xpath="((//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//button[normalize-space()='Go'])[1]")
    private WebElement sanctionDataPaginationButtonGo;
    //error msg
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//span[normalize-space()='There are no more pages']")
    private WebElement sanctionDataErrorMsgNoNextPage;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//span[normalize-space()='There are no previous pages']")
    private WebElement sanctionDataErrorMsgNoPreviousPage;
    //Data Table
    //sort buttons
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[1]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionIdentifier;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[2]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionBoardCode;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[3]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionBoardDescription;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[4]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionStatus;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[5]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionDescription;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[6]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionStateProvinceCode;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[7]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionSourceCode;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[8]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionSourceDescription;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[9]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionEffectiveDate;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[10]//div[@role='button']")
    private WebElement sanctionDataSortButton_EndOfLicenseIndicator;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[11]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionEnteredDate;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[12]//div[@role='button']")
    private WebElement sanctionDataSortButton_EndSanctionDate;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[13]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionFineAmount;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[14]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionReasonText;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[15]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionConditionText;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[16]//div[@role='button']")
    private WebElement sanctionDataSortButton_SanctionLastUpdatedDate;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//th[17]//div[@role='button']")
    private WebElement sanctionDataSortButton_LastUpdatedDate;
    //row

    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[1]")
    private List<WebElement> sanctionData_dataList_SanctionIdentifier;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[2]")
    private List<WebElement> sanctionData_dataList_SanctionBoardCode;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[3]")
    private List<WebElement> sanctionData_dataList_SanctionBoardDescription;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[4]")
    private List<WebElement> sanctionData_dataList_SanctionStatus;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[5]")
    private List<WebElement> sanctionData_dataList_SanctionDescription;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[6]")
    private List<WebElement> sanctionData_dataList_SanctionStateProvinceCode;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[7]")
    private List<WebElement> sanctionData_dataList_SanctionSourceCode;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[8]")
    private List<WebElement> sanctionData_dataList_SanctionSourceDescription;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[9]")
    private List<WebElement> sanctionData_dataList_SanctionEffectiveDate;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[10]")
    private List<WebElement> sanctionData_dataList_EndOfLicenseIndicator;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[11]")
    private List<WebElement> sanctionData_dataList_SanctionEnteredDate;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[12]")
    private List<WebElement> sanctionData_dataList_EndSanctionDate;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[13]")
    private List<WebElement> sanctionData_dataList_SanctionFineAmount;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[14]")
    private List<WebElement> sanctionData_dataList_SanctionReasonText;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[14]//span[@class='toolTipTxt']")
    private List<WebElement> sanctionData_dataList_SanctionReasonText_ToolTip;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[15]")
    private List<WebElement> sanctionData_dataList_SanctionConditionText;
    @FindBy(xpath = "(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[15]//span[@class='toolTipTxt']")
    private List<WebElement> sanctionData_dataList_SanctionConditionText_ToolTip;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[16]")
    private List<WebElement> sanctionData_dataList_SanctionLastUpdatedDate;
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[17]")
    private List<WebElement> sanctionData_dataList_LastUpdatedDate;

    //Filter error message
    // Name Details
    @FindBy(xpath="(//tr[contains(.,'Name Details')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement nameDetails_errMsg_noResultFound;

    // Alternate Name Details
    @FindBy(xpath="(//tr[contains(.,'Alternate Name Details')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement alternateNameDetails_errMsg_noResultFound;

    // Taxonomy Details
    @FindBy(xpath="(//tr[contains(.,'Taxonomy Details')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement taxonomyDetails_errMsg_noResultFound;

    // Taxonomy by Business Segment
    @FindBy(xpath="(//tr[contains(.,'Taxonomy by Business Segment')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement taxonomyByBusinessSegment_errMsg_noResultFound;

    // Credential Details
    @FindBy(xpath="(//tr[contains(.,'Credential Details')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement credentialDetails_errMsg_noResultFound;

    // NPI Details
    @FindBy(xpath="(//tr[contains(.,'NPI Details')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement npiDetails_errMsg_noResultFound;

    // Identification Details
    @FindBy(xpath="(//tr[contains(.,'Identification Details')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement identificationDetails_errMsg_noResultFound;

    // Electronic Communications
    @FindBy(xpath="(//tr[contains(.,'Electronic Communications')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement electronicCommunications_errMsg_noResultFound;

    // Alternate Identifiers
    @FindBy(xpath="(//tr[contains(.,'Alternate Identifiers')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement alternateIdentifiers_errMsg_noResultFound;

    // NICE Alternate Identifiers
    @FindBy(xpath="(//tr[contains(.,'NICE Alternate Identifiers')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement niceAlternateIdentifiers_errMsg_noResultFound;

    // TINs Used
    @FindBy(xpath="(//tr[contains(.,'TINs Used')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement tinsUsed_errMsg_noResultFound;

    // TINs Owned
    @FindBy(xpath="(//tr[contains(.,'TINs Owned')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement tinsOwned_errMsg_noResultFound;

    // Process Exception
    @FindBy(xpath="(//tr[contains(.,'Process Exception')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement processException_errMsg_noResultFound;

    // Sanction Data
    @FindBy(xpath="(//tr[contains(.,'Sanction Data')]/following-sibling::tr)[1]//tbody//td[normalize-space()='No records found']")
    private WebElement sanctionData_errMsg_noResultFound;

}
