package Pages;

import Pages.PageRepository.hcoSPSummary_webElements;
import UISteps.UI_Hooks;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import uiUtility.JS_Executor;
import uiUtility.MouseActions;
import uiUtility.SortingUtilities;
import uiUtility.TakeUIScreenshot;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import static uiUtility.ConditionalWaits.waitUntilClickable;
import static uiUtility.ConditionalWaits.waitUntilVisible;

public class hco_SP_page extends UI_Hooks {

    public static void clickOnSubmitButton() {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement submit = pageRepo.getHcoSPSummarySubmit();
        waitUntilClickable(driver, submit, 30);
        Assertions.assertTrue(submit.isDisplayed(), "Submit button is not Displayed...");
        submit.click();
    }

    public static void userHighlightsTheHcoSpSummaryPageHeader(){
        try
        {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            WebElement ele = pageRepo.getHcoSPSummaryHeader();
            JS_Executor.highlightElement(driver, ele);
        }
        catch (Exception e){
            System.out.println("Something went wrong-Label or Summary Page is not HCO-SP");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Something went wrong-Label or Summary Page is not HCO-SP");
            e.printStackTrace();

        }
    }
    public static void warningPopUpClickButton_HCO_Summary(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = btn.equalsIgnoreCase("yes") ? pageRepo.getHcoSp_WarningPopup_yesBtn() : null;
        Assertions.assertNotNull(button, "Invalid Button Name Given!");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void warningPopUpTextValidation_HCO_Summary(String popUpText) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        try {
            WebElement warningPopUp = pageRepo.getHcoSp_WarningPopup();
            WebElement actualPopUpText = pageRepo.getHcoSp_WarningPopup_msgText();
            waitUntilVisible(driver, warningPopUp, 20);
            waitUntilVisible(driver, actualPopUpText, 20);
            Assertions.assertTrue(actualPopUpText.isDisplayed(), "Pop-Up is not appeared or text also not matched");
            Assertions.assertEquals(popUpText, actualPopUpText.getText(), "Pop-Up text did not match");
        } catch (Exception e) {
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Pop-Up is not appeared or text also not matched");
        }
    }

    public static void successPopUpTextValidation_HCO_SP_Summary(String popUpText) {
        Assertions.assertTrue(popUpText != null && !popUpText.isBlank(), "Pop-Up text must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        try {
            WebElement actualPopUpText = pageRepo.getHcoSPSummaryPopupText();
            waitUntilVisible(driver, actualPopUpText, 20);

            if (actualPopUpText.isDisplayed()) {
                String actualPopUpTextMsg = actualPopUpText.getText();
                Assertions.assertEquals(popUpText, actualPopUpTextMsg, "Pop-Up text did not match");
            }
        } catch (Exception e) {
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Pop-Up is not appeared or text also not matched");
        }
    }

    public static void saveHCOSP_Update_Accreditation() {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getSpAccreditation_saveEditBtn();
        waitUntilClickable(driver, saveBtn, 20);
        Assertions.assertTrue(saveBtn.isDisplayed(), "Save button is not Displayed...");
        saveBtn.click();
    }

    public static void saveHCOSP_Update_AddressDetails_NICE_IdentifiersLevel() {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement saveBtn = pageRepo.getSpAddressDetails_NiceIdLevel_saveEditBtn();
        waitUntilClickable(driver, saveBtn, 20);
        Assertions.assertTrue(saveBtn.isDisplayed(), "Save button is not Displayed...");
        saveBtn.click();
    }

    public static void saveHCOSP_Update_AddressDetailsL1()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        WebElement saveBtn=pageRepo.getSpAddressDetailsL1_saveEditBtn();
        waitUntilClickable(driver,saveBtn,20);
        Assertions.assertTrue(saveBtn.isDisplayed(), "Save button is not Displayed...");
        saveBtn.click();
    }

    public static void saveHCOSP_Update_HCOHCPAffiliation()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        WebElement saveBtn=pageRepo.getSpHcoHcpAffil_saveEditBtnList();
        waitUntilClickable(driver,saveBtn,20);
        Assertions.assertTrue(saveBtn.isDisplayed(), "Save button is not Displayed...");
        saveBtn.click();
    }

    public static void saveHCOSP_Update_AlternateOtherId()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        WebElement saveBtn=pageRepo.getSpAlternateOtherIdentifiers_saveEditBtn();
        waitUntilClickable(driver,saveBtn,20);
        Assertions.assertTrue(saveBtn.isDisplayed(), "Save button is not Displayed...");
        saveBtn.click();
    }

    public static void enterAlternateOtherIdCancelReason(String cancReason) {
        if(cancReason == null || cancReason.isBlank())return;

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement cancReasExpBtn = pageRepo.getSpAlternateOtherIdentifiers_cancelReasonShowListBtn();
        waitUntilClickable(driver, cancReasExpBtn, 20);
        JS_Executor.jsClick(driver, cancReasExpBtn);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            TakeUIScreenshot.capture(driver);
            e.printStackTrace();
        }

        List<WebElement> canReasonList = pageRepo.getSpAlternateOtherIdentifiers_cancReasonList();
        for (WebElement canRes : canReasonList) {
            if (canRes.getText().equalsIgnoreCase(cancReason)) {
                waitUntilClickable(driver, canRes, 20);
                canRes.click();
                break;
            }
        }
    }

    public static void enterHCOHCPAffiliationCancelReason(String cancReason) {
        Assertions.assertTrue(cancReason != null && !cancReason.isBlank(), "Cancel reason must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement cancReasExpBtn = pageRepo.getSpHcoHcpAffil_cancelReasonShowListBtn();
        waitUntilClickable(driver, cancReasExpBtn, 20);
        JS_Executor.jsClick(driver, cancReasExpBtn);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            TakeUIScreenshot.capture(driver);
            e.printStackTrace();
        }

        List<WebElement> canReasonList = pageRepo.getSpHcoHcpAffil_cancReasonList();
        for (WebElement canRes : canReasonList) {
            if (canRes.getText().equalsIgnoreCase(cancReason)) {
                waitUntilClickable(driver, canRes, 20);
                canRes.click();
                break;
            }
        }
    }

    public static void enterHCOHCPAffiliationCancelDate(String cancDt)
    {
        Assertions.assertTrue(cancDt != null && !cancDt.isBlank(), "Cancel date must not be null or empty");
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        WebElement cancDtInp=pageRepo.getSpHcoHcpAffil_cancelDateInput();
        waitUntilVisible(driver,cancDtInp,20);
        cancDtInp.clear();
        cancDtInp.sendKeys(cancDt);
    }

    public static void enterAltOtherIdStartDateCancelDate(String startDt, String cancelDt) {

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);

        if (startDt != null && !startDt.isBlank()) {
            WebElement startDtInp = pageRepo.getSpAlternateOtherIdentifiers_effectiveDateInput();
            waitUntilVisible(driver, startDtInp, 20);
            startDtInp.clear();
            startDtInp.sendKeys(startDt);
        }

        if (cancelDt != null && !cancelDt.isBlank()) {
            WebElement cancelDtInp = pageRepo.getSpAlternateOtherIdentifiers_cancelDateInput();
            waitUntilVisible(driver, cancelDtInp, 20);
            cancelDtInp.clear();
            cancelDtInp.sendKeys(cancelDt);
        }
    }

    public static void enterAccreditationCancelDate(String cancDt) {
        Assertions.assertTrue(cancDt != null && !cancDt.isBlank(), "Cancel date must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement cancDtInp = pageRepo.getSpAccreditation_cancelDateInput();
        waitUntilVisible(driver, cancDtInp, 20);
        cancDtInp.clear();
        cancDtInp.sendKeys(cancDt);
    }

    public  static void enterAddressDetailsNiceLevelCancelDate(String cancDt)
    {
        Assertions.assertTrue(cancDt != null && !cancDt.isBlank(), "Cancel date must not be null or empty");
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        WebElement cancDtInp=pageRepo.getSpAddressDetails_NiceIdLevel_cancelDateInput();
        waitUntilVisible(driver,cancDtInp,20);
        cancDtInp.clear();
        cancDtInp.sendKeys(cancDt);
    }

    public static void enterAddressDetailsL1CancelDate(String cancDt)
    {
        Assertions.assertTrue(cancDt != null && !cancDt.isBlank(), "Cancel date must not be null or empty");
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        WebElement cancDtInp=pageRepo.getSpAddressDetailsL1_cancelDateInput();
        waitUntilVisible(driver,cancDtInp,20);
        cancDtInp.clear();
        cancDtInp.sendKeys(cancDt);
    }

    public static void editButtonAccreditation(String accreditationType, String accreditationDescription) {
        Assertions.assertTrue(accreditationType != null && !accreditationType.isBlank(), "Accreditation type must not be null or empty");
        Assertions.assertTrue(accreditationDescription != null && !accreditationDescription.isBlank(), "Accreditation description must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String accTpListXpath = pageRepo.getHcoSp_Accreditation_AccreditationType_List_xPath();
        String accDescListXpath = pageRepo.getHcoSp_Accreditation_AccreditationDesc_List_xPath();
        WebElement nextPage, noNextPageErr;

        List<WebElement> accTpList;
        List<WebElement> accDescList;

        int index = -1;
        boolean search = true;

        while (search) {
            accTpList = driver.findElements(By.xpath(accTpListXpath));
            accDescList = driver.findElements(By.xpath(accDescListXpath));
            for (int i = 0; i < accTpList.size(); i++) {
                if (accTpList.get(i).getText().equals(accreditationType) && accDescList.get(i).getText().equals(accreditationDescription)) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                nextPage = pageRepo.getSpAccreditation_nextPage_Btn();
                waitUntilClickable(driver, nextPage, 20);
                nextPage.click();
                try {
                    noNextPageErr = pageRepo.getSpAccreditation_noNextPage_errMsg();
                    if (noNextPageErr.isDisplayed())
                        Assertions.fail("No Such Records to edit...");
                } catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }
            }
        }
        List<WebElement> editBtnList = pageRepo.getHco_sp_Accreditation_edit_button();
        WebElement editBtn = editBtnList.get(index);
        waitUntilClickable(driver, editBtn, 30);
        editBtn.click();
    }

    public static void expandButtonAddressDetailsL1(String addLineOne, String postalZip) {
        Assertions.assertTrue(addLineOne != null && !addLineOne.isBlank(), "Address Line One must not be null or empty");
        Assertions.assertTrue(postalZip != null && !postalZip.isBlank(), "Postal Zip must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        int index = -1;
        boolean search = true;
        boolean isExp=false;
        do {
            try {
        String addLineOneListXpath = pageRepo.getHcoSp_AddressDetails_AddressLineOne_List_xPath();
        String zipListXpath = pageRepo.getHcoSp_AddressDetails_postalZip_List_xPath();
        WebElement nextPage, noNextPageErr;

        List<WebElement> addLineOneList;
        List<WebElement> zipList;

        while (search) {
            addLineOneList = driver.findElements(By.xpath(addLineOneListXpath));
            zipList = driver.findElements(By.xpath(zipListXpath));
            for (int i = 0; i < addLineOneList.size(); i++) {
                if (addLineOneList.get(i).getText().equals(addLineOne) &&
                        zipList.get(i).getText().equals(postalZip)) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                nextPage = pageRepo.getSpAddressDetailsL1_nextPage_Btn();
                waitUntilClickable(driver, nextPage, 20);
                nextPage.click();
                try {
                    noNextPageErr = pageRepo.getSpAddressDetailsL1_noNextPage_errMsg();
                    if (noNextPageErr.isDisplayed())
                        Assertions.fail("No Such Records to edit...");
                } catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }
            }
        }
                List<WebElement> expBtnList = pageRepo.getSpAddressDetailsL1expandBtnList();
                WebElement expBtn = expBtnList.get(index);
                waitUntilClickable(driver, expBtn, 30);
                expBtn.click();
                isExp = true;
            }catch(StaleElementReferenceException stale)
            {isExp=false;}
        }while(!isExp);
    }

    public static void validateCancelDateAddressDetailsL1(String canDt, String addLineOne, String postalZip) {
        Assertions.assertTrue(canDt != null && !canDt.isBlank(), "Cancel date must not be null or empty");
        Assertions.assertTrue(addLineOne != null && !addLineOne.isBlank(), "Address Line One must not be null or empty");
        Assertions.assertTrue(postalZip != null && !postalZip.isBlank(), "Postal Zip must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String addLineOneListXpath = pageRepo.getHcoSp_AddressDetails_AddressLineOne_List_xPath();
        String zipListXpath = pageRepo.getHcoSp_AddressDetails_postalZip_List_xPath();
        String canDtListXpath = pageRepo.getHcoSp_AddressDetails_cancDate_List_xPath();

        List<WebElement> addLineOneList = driver.findElements(By.xpath(addLineOneListXpath));
        List<WebElement> zipList = driver.findElements(By.xpath(zipListXpath));
        List<WebElement> canDtList = driver.findElements(By.xpath(canDtListXpath));

        int index = -1;
        for (int i = 0; i < addLineOneList.size(); i++) {
            if (addLineOneList.get(i).getText().equals(addLineOne) && zipList.get(i).getText().equals(postalZip)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        String cancelDate = canDtList.get(index).getText();
        System.out.println("Expected Date=" + canDt + " | Actual Date=" + cancelDate);
        Assertions.assertEquals(canDt, cancelDate, "Cancel Date Not Updated according to given date");
    }

    public static void validateCancelDateAccreditation(String canDt, String accTp, String accDesc) {
        Assertions.assertTrue(canDt != null && !canDt.isBlank(), "Cancel date must not be null or empty");
        Assertions.assertTrue(accTp != null && !accTp.isBlank(), "Accreditation type must not be null or empty");
        Assertions.assertTrue(accDesc != null && !accDesc.isBlank(), "Accreditation description must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String accTpListXpath = pageRepo.getHcoSp_Accreditation_AccreditationType_List_xPath();
        String accDescListXpath = pageRepo.getHcoSp_Accreditation_AccreditationDesc_List_xPath();
        String canDtListXpath = pageRepo.getHcoSp_Accreditation_CancelDate_List_xPath();

        List<WebElement> accTpList = driver.findElements(By.xpath(accTpListXpath));
        List<WebElement> accDescList = driver.findElements(By.xpath(accDescListXpath));
        List<WebElement> canDtList = driver.findElements(By.xpath(canDtListXpath));

        int index = -1;
        for (int i = 0; i < accTpList.size(); i++) {
            if (accTpList.get(i).getText().equals(accTp) && accDescList.get(i).getText().equals(accDesc)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        String cancelDate = canDtList.get(index).getText();
        System.out.println("Expected Date=" + canDt + " | Actual Date=" + cancelDate);
        Assertions.assertEquals(canDt, cancelDate, "Cancel Date Not Updated according to given date");
    }

    public static void validateCancelDateAddressDetailsNiceIdLevel(String canDt, String grpId, String facId) {
        Assertions.assertTrue(canDt != null && !canDt.isBlank(), "Cancel date must not be null or empty");
        Assertions.assertTrue(grpId != null && !grpId.isBlank(), "Group ID must not be null or empty");
        Assertions.assertTrue(facId != null && !facId.isBlank(), "Facility ID must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String grpIdListXpath = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_groupId_List_xPath();
        String facIdListXpath = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facId_List_xPath();
        String canDtListXpath = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_cancDt_List_xPath();

        List<WebElement> grpIdList = driver.findElements(By.xpath(grpIdListXpath));
        List<WebElement> facIdList = driver.findElements(By.xpath(facIdListXpath));
        List<WebElement> canDtList = driver.findElements(By.xpath(canDtListXpath));

        int index = -1;
        for (int i = 0; i < grpIdList.size(); i++) {
            if (grpIdList.get(i).getText().equals(grpId) && facIdList.get(i).getText().equals(facId)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        String cancelDate = canDtList.get(index).getText();
        System.out.println("Expected Date=" + canDt + " | Actual Date=" + cancelDate);
        Assertions.assertEquals(canDt, cancelDate, "Cancel Date Not Updated according to given date");
    }

    public static void editButtonAddressDetailsHCPPracRelLevel(String ltk, String name) {
        Assertions.assertTrue(ltk != null && !ltk.isBlank(), "LTK must not be null or empty");
        Assertions.assertTrue(name != null && !name.isBlank(), "Name must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String ltkListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_ltk_List_xPath();
        String nameListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_name_List_xPath();

        List<WebElement> ltkList;
        List<WebElement> nameList;
        int index = -1;
        boolean search = true;

        while (search) {
            ltkList = driver.findElements(By.xpath(ltkListXpath));
            nameList = driver.findElements(By.xpath(nameListXpath));
            for (int i = 0; i < ltkList.size(); i++) {
                if (ltkList.get(i).getText().equals(ltk) && nameList.get(i).getText().equals(name)) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                WebElement nextPage = pageRepo.getSpAddressDetails_HCPPracRelLevel_nextPage_Btn();
                waitUntilClickable(driver, nextPage, 20);
                nextPage.click();
                try {
                    WebElement noNextPageErr = pageRepo.getSpAddressDetails_HCPPracRelLevel_noNextPage_errMsg();
                    if (noNextPageErr.isDisplayed()) {
                        Assertions.fail("No Such Records to edit...");
                    }
                } catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }
            }
        }

        Assertions.assertTrue(true, "No matching record found");

        List<WebElement> editBtnList = pageRepo.getSpAddressDetails_HCPPracRelLevel_editBtnList();
        WebElement editBtn = editBtnList.get(index);
        waitUntilClickable(driver, editBtn, 30);
        editBtn.click();
    }

    public static void editButtonAddressDetailsNiceIdLevel(String grpId, String facId) {
        Assertions.assertTrue(grpId != null && !grpId.isBlank(), "Group ID must not be null or empty");
        Assertions.assertTrue(facId != null && !facId.isBlank(), "Facility ID must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String grpIdListXpath = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_groupId_List_xPath();
        String facIdListXpath = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facId_List_xPath();

        List<WebElement> grpIdList;
        List<WebElement> facIdList;
        int index = -1;
        boolean search = true;

        while (search) {
            grpIdList = driver.findElements(By.xpath(grpIdListXpath));
            facIdList = driver.findElements(By.xpath(facIdListXpath));
            for (int i = 0; i < grpIdList.size(); i++) {
                if (grpIdList.get(i).getText().equals(grpId) && facIdList.get(i).getText().equals(facId)) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                WebElement nextPage = pageRepo.getSpAddressDetails_NiceIdLevel_nextPage_Btn();
                waitUntilClickable(driver, nextPage, 20);
                nextPage.click();
                try {
                    WebElement noNextPageErr = pageRepo.getSpAddressDetails_NiceIdLevel_noNextPage_errMsg();
                    if (noNextPageErr.isDisplayed()) {
                        Assertions.fail("No Such Records to edit...");
                    }
                } catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }
            }
        }

        Assertions.assertTrue(true, "No matching record found");

        List<WebElement> editBtnList = pageRepo.getSpAddressDetails_NiceIdLevel_editBtnList();
        WebElement editBtn = editBtnList.get(index);
        waitUntilClickable(driver, editBtn, 30);
        editBtn.click();
    }

    public static void editButtonAddressDetailsL1(String addLineOne, String postalZip) {
        Assertions.assertTrue(addLineOne != null && !addLineOne.isBlank(), "Address Line One must not be null or empty");
        Assertions.assertTrue(postalZip != null && !postalZip.isBlank(), "Postal Zip must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String addLineOneListXpath = pageRepo.getHcoSp_AddressDetails_AddressLineOne_List_xPath();
        String zipListXpath = pageRepo.getHcoSp_AddressDetails_postalZip_List_xPath();

        List<WebElement> addLineOneList;
        List<WebElement> zipList;
        int index = -1;
        boolean search = true;

        while (search) {
            addLineOneList = driver.findElements(By.xpath(addLineOneListXpath));
            zipList = driver.findElements(By.xpath(zipListXpath));
            for (int i = 0; i < addLineOneList.size(); i++) {
                if (addLineOneList.get(i).getText().equals(addLineOne) && zipList.get(i).getText().equals(postalZip)) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                WebElement nextPage = pageRepo.getSpAddressDetailsL1_nextPage_Btn();
                waitUntilClickable(driver, nextPage, 20);
                nextPage.click();
                try {
                    WebElement noNextPageErr = pageRepo.getSpAddressDetailsL1_noNextPage_errMsg();
                    if (noNextPageErr.isDisplayed()) {
                        Assertions.fail("No Such Records to edit...");
                    }
                } catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }
            }
        }

        Assertions.assertTrue(true, "No matching record found");

        List<WebElement> editBtnList = pageRepo.getSpAddressDetailsL1editBtnList();
        WebElement editBtn = editBtnList.get(index);
        waitUntilClickable(driver, editBtn, 30);
        editBtn.click();
    }

    public static void editButtonAltOtherId(String idTp, String idVal) {
        Assertions.assertTrue(idTp != null && !idTp.isBlank(), "ID Type must not be null or empty");
        Assertions.assertTrue(idVal != null && !idVal.isBlank(), "ID Value must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String idTpListXpath = pageRepo.getAlternateOtherIdentifiers_idType_List_xPath();
        String idValListXpath = pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath();

        List<WebElement> idTpList;
        List<WebElement> idValList;
        int index = -1;
        boolean search = true;

        while (search) {
            idTpList = driver.findElements(By.xpath(idTpListXpath));
            idValList = driver.findElements(By.xpath(idValListXpath));
            for (int i = 0; i < idTpList.size(); i++) {
                if (idTpList.get(i).getText().equals(idTp) && idValList.get(i).getText().equals(idVal)) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                WebElement nextPage = pageRepo.getSpAccreditation_nextPage_Btn();
                waitUntilClickable(driver, nextPage, 20);
                nextPage.click();
                try {
                    WebElement noNextPageErr = pageRepo.getSpAlternateOtherIdentifiers_noNextPage_errMsg();
                    if (noNextPageErr.isDisplayed()) {
                        Assertions.fail("No Such Records to edit...");
                    }
                } catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }
            }
        }

        Assertions.assertTrue(true, "No matching record found");

        List<WebElement> editBtnList = pageRepo.getSpAlternateOtherIdentifierseditBtnList();
        WebElement editBtn = editBtnList.get(index);
        waitUntilClickable(driver, editBtn, 30);
        editBtn.click();
    }

    public static void verifyStartDateAltOtherId(String effDt, String idTp, String idVal) {

        if(effDt==null || effDt.isBlank()) return;
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String idTpListXpath = pageRepo.getAlternateOtherIdentifiers_idType_List_xPath();
        String idValListXpath = pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath();
        String effDtListXpath = pageRepo.getAlternateOtherIdentifiers_effDate_List_xPath();

        List<WebElement> idTpList = driver.findElements(By.xpath(idTpListXpath));
        List<WebElement> idValList = driver.findElements(By.xpath(idValListXpath));
        List<WebElement> effDtList = driver.findElements(By.xpath(effDtListXpath));

        int index = -1;
        for (int i = 0; i < idValList.size(); i++) {
            if (idTpList.get(i).getText().equals(idTp) && idValList.get(i).getText().equals(idVal)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        String effectiveStartDate = effDtList.get(index).getText();
        Assertions.assertEquals(effDt, effectiveStartDate, "Effective Start Date didn't match");
    }

    public static void verifyCancelDateAltOtherId(String canDt,String idTp,String idVal)
    {
        if(canDt==null || canDt.isBlank()) return;
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String idTpListXpath = pageRepo.getAlternateOtherIdentifiers_idType_List_xPath();
        String idValListXpath = pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath();
        String canDtListXpath = pageRepo.getAlternateOtherIdentifiers_cancDate_List_xPath();

        List<WebElement> idTpList = driver.findElements(By.xpath(idTpListXpath));
        List<WebElement> idValList = driver.findElements(By.xpath(idValListXpath));
        List<WebElement> canDtList = driver.findElements(By.xpath(canDtListXpath));


        int index = -1;
        for (int i = 0; i < idValList.size(); i++) {
            if (idTpList.get(i).getText().equals(idTp) && idValList.get(i).getText().equals(idVal)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        String cancelDate = canDtList.get(index).getText();
        Assertions.assertEquals(canDt, cancelDate, "Cancel Date didn't match");
    }

    public static void verifyCancelReasonAltOtherId(String canRes, String idTp, String idVal) {
        if(canRes==null || canRes.isBlank()) return;
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String idTpListXpath = pageRepo.getAlternateOtherIdentifiers_idType_List_xPath();
        String idValListXpath = pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath();
        String canResListXpath = pageRepo.getAlternateOtherIdentifiers_cancReason_List_xPath();

        List<WebElement> idTpList = driver.findElements(By.xpath(idTpListXpath));
        List<WebElement> idValList = driver.findElements(By.xpath(idValListXpath));
        List<WebElement> canResList = driver.findElements(By.xpath(canResListXpath));

        int index = -1;
        for (int i = 0; i < idValList.size(); i++) {
            if (idTpList.get(i).getText().equals(idTp) && idValList.get(i).getText().equals(idVal)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        String cancelReason = canResList.get(index).getText();
        Assertions.assertEquals(canRes, cancelReason, "Cancel Reason didn't match");
    }

    public static void verifyCancDtHCOHCPAffil(String cancDt, String hcoltk, String hcpMpin) {
        Assertions.assertTrue(cancDt != null && !cancDt.isBlank(), "Cancel Date must not be null or empty");
        Assertions.assertTrue(hcoltk != null && !hcoltk.isBlank(), "HCO LTK must not be null or empty");
        Assertions.assertTrue(hcpMpin != null && !hcpMpin.isBlank(), "HCP MPIN must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String ltkListXpath = pageRepo.getHCOHCPAffiliation_hcpLtk();
        String mpinListXpath = pageRepo.getHCOHCPAffiliation_hcpMpin();
        String canDtListXpath = pageRepo.getHCOHCPAffiliation_cancDate();

        List<WebElement> hcpLtkList = driver.findElements(By.xpath(ltkListXpath));
        List<WebElement> hcpMpinList = driver.findElements(By.xpath(mpinListXpath));
        List<WebElement> canDtList = driver.findElements(By.xpath(canDtListXpath));

        int index = -1;
        for (int i = 0; i < hcpLtkList.size(); i++) {
            if (hcpMpinList.get(i).getText().equals(hcpMpin) && hcpLtkList.get(i).getText().equals(hcoltk)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        String cancelDate = canDtList.get(index).getText();
        Assertions.assertEquals(cancDt, cancelDate, "Cancel Date didn't match");
    }

    public static void verifyCancReasonHCOHCPAffil(String cancRes, String hcoltk, String hcpMpin) {
        Assertions.assertTrue(cancRes != null && !cancRes.isBlank(), "Cancel Reason must not be null or empty");
        Assertions.assertTrue(hcoltk != null && !hcoltk.isBlank(), "HCO LTK must not be null or empty");
        Assertions.assertTrue(hcpMpin != null && !hcpMpin.isBlank(), "HCP MPIN must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String ltkListXpath = pageRepo.getHCOHCPAffiliation_hcpLtk();
        String mpinListXpath = pageRepo.getHCOHCPAffiliation_hcpMpin();
        String canResListXpath = pageRepo.getHCOHCPAffiliation_cancReason();

        List<WebElement> hcpLtkList = driver.findElements(By.xpath(ltkListXpath));
        List<WebElement> hcpMpinList = driver.findElements(By.xpath(mpinListXpath));
        List<WebElement> canResList = driver.findElements(By.xpath(canResListXpath));

        int index = -1;
        for (int i = 0; i < hcpLtkList.size(); i++) {
            if (hcpMpinList.get(i).getText().equals(hcpMpin) && hcpLtkList.get(i).getText().equals(hcoltk)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        String cancelReason = canResList.get(index).getText();
        Assertions.assertEquals(cancRes, cancelReason, "Cancel Reason didn't match");
    }

    public static void editButtonHCOHCPAffill(String hcoltk, String hcpMpin) {
        Assertions.assertTrue(hcoltk != null && !hcoltk.isBlank(), "HCO LTK must not be null or empty");
        Assertions.assertTrue(hcpMpin != null && !hcpMpin.isBlank(), "HCP MPIN must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String ltkListXpath = pageRepo.getHCOHCPAffiliation_hcpLtk();
        String mpinListXpath = pageRepo.getHCOHCPAffiliation_hcpMpin();

        List<WebElement> hcpLtkList;
        List<WebElement> hcpMpinList;
        int index = -1;
        boolean search = true;

        while (search) {
            hcpLtkList = driver.findElements(By.xpath(ltkListXpath));
            hcpMpinList = driver.findElements(By.xpath(mpinListXpath));
            for (int i = 0; i < hcpLtkList.size(); i++) {
                if (hcpMpinList.get(i).getText().equals(hcpMpin) && hcpLtkList.get(i).getText().equals(hcoltk)) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                WebElement nextPage = pageRepo.getSpHcoHcpAffil_nextPage_Btn();
                waitUntilClickable(driver, nextPage, 20);
                nextPage.click();
                try {
                    WebElement noNextPageErr = pageRepo.getSpHcoHcpAffil_noNextPage_errMsg();
                    if (noNextPageErr.isDisplayed()) {
                        Assertions.fail("No matching record found");
                    }
                } catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }
            }
        }

        Assertions.assertTrue(true, "No matching record found");

        List<WebElement> editBtnList = pageRepo.getSpHcoHcpAffileditBtnList();
        WebElement editBtn = editBtnList.get(index);
        waitUntilClickable(driver, editBtn, 30);
        editBtn.click();
    }

    public static void validateAndSwitchToTargetPage(String targetPageTitle) {
        Assertions.assertTrue(targetPageTitle != null && !targetPageTitle.isBlank(), "Target Page Title must not be null or empty");

        Set<String> windows = driver.getWindowHandles();
        boolean pageFound = false;

        for (String win : windows) {
            driver.switchTo().window(win);
            if (driver.getTitle().toLowerCase().contains(targetPageTitle.toLowerCase())) {
                pageFound = true;
                break;
            }
        }

        Assertions.assertTrue(pageFound, "No Matching Page Found for Page Title: " + targetPageTitle);
        Assertions.assertTrue(driver.getTitle().toLowerCase().contains(targetPageTitle.toLowerCase()),
                "Unable to switch to Page: " + targetPageTitle);

        setZoom.run();
        System.out.println("Landing page: " + driver.getTitle());
    }

    public static void expandL3SPSummaryAddressDetailsAltIdSection(String ltk, String name) {
        Assertions.assertTrue(ltk != null && !ltk.isBlank(), "LTK must not be null or empty");
        Assertions.assertTrue(name != null && !name.isBlank(), "Name must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String ltkListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_ltk_List_xPath();
        String nameListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_name_List_xPath();

        List<WebElement> ltkList;
        List<WebElement> nameList;
        int index = -1;
        boolean search = true;

        while (search) {
            ltkList = driver.findElements(By.xpath(ltkListXpath));
            nameList = driver.findElements(By.xpath(nameListXpath));
            for (int i = 0; i < ltkList.size(); i++) {
                if (ltkList.get(i).getText().equals(ltk) && nameList.get(i).getText().equals(name)) {
                    index = i;
                    search = false;
                    break;
                }
            }
            if (search) {
                WebElement nextPage = pageRepo.getSpAddressDetails_HCPPracRelLevel_nextPage_Btn();
                waitUntilClickable(driver, nextPage, 20);
                nextPage.click();
                try {
                    WebElement noNextPageErr = pageRepo.getSpAddressDetails_HCPPracRelLevel_noNextPage_errMsg();
                    if (noNextPageErr.isDisplayed()) {
                        Assertions.fail("No matching record found");
                    }
                } catch (NoSuchElementException e) {
                    TakeUIScreenshot.capture(driver);
                }
            }
        }

        Assertions.assertTrue(true, "No matching record found");

        WebElement expBtn = pageRepo.getSpAddressDetails_HCPPracRelLevel_L2_expBtnList().get(index);
        waitUntilClickable(driver, expBtn, 30);
        expBtn.click();

        WebElement expBtnAltId = pageRepo.getSpAddressDetails_HCPPracRelLevel_AltId_Level_expBtnList();
        JS_Executor.scrollToElement(driver, expBtnAltId);
        waitUntilClickable(driver, expBtnAltId, 30);
        expBtnAltId.click();
    }

    public static void expandL3SPSummaryAddressDetailsBillingLocContDetails(String addL1, String zip) {
        Assertions.assertTrue(addL1 != null && !addL1.isBlank(), "Address Line One must not be null or empty");
        Assertions.assertTrue(zip != null && !zip.isBlank(), "Postal Zip must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> addLineOneList = pageRepo.getSpAddressDetails_billingLocations_List_addrLine1();
        List<WebElement> zipList = pageRepo.getSpAddressDetails_billingLocations_List_postalZip();
        List<WebElement> billingExpandBtn = pageRepo.getSpAddressDetails_billingLocations_L1_expandBtnList();

        int index = -1;
        for (int i = 0; i < addLineOneList.size(); i++) {
            if (addLineOneList.get(i).getText().equalsIgnoreCase(addL1) && zipList.get(i).getText().equalsIgnoreCase(zip)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching record found");

        WebElement expBtn = billingExpandBtn.get(index);
        waitUntilClickable(driver, expBtn, 20);
        JS_Executor.scrollToElement(driver, expBtn);
        expBtn.click();

        WebElement expBtnContactDetails = pageRepo.getSpAddressDetails_billingLocations_contactDetails_expandBtn();
        waitUntilClickable(driver, expBtnContactDetails, 20);
        expBtnContactDetails.click();
    }

    public static void expandL2SPSummaryAddressDetailsSection(String section) {
        Assertions.assertTrue(section != null && !section.isBlank(), "Section must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> l2ExpandBtn = pageRepo.getHcoSp_AddressDetails_L2_expBtn_List();
        List<WebElement> l2ExpandSectionLabels = pageRepo.getHcoSp_AddressDetails_L2_SectionLabels_List();

        int index = -1;
        for (int i = 0; i < l2ExpandSectionLabels.size(); i++) {
            if (l2ExpandSectionLabels.get(i).getText().equalsIgnoreCase(section)) {
                index = i;
                break;
            }
        }

        Assertions.assertTrue(index != -1, "No matching section found");

        WebElement expBtn = l2ExpandBtn.get(index);
        waitUntilClickable(driver, expBtn, 20);
        JS_Executor.scrollToElement(driver, expBtn);
        expBtn.click();
    }

    public static void sortColumn_Validate_HcoSpSummary_Accreditation(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String sortListXpath;

        switch (sortedColumn.toLowerCase()) {
            case "accreditation type":
                sortListXpath = pageRepo.getHcoSp_Accreditation_AccreditationType_List_xPath();
                break;
            case "accreditation description":
                sortListXpath = pageRepo.getHcoSp_Accreditation_AccreditationDesc_List_xPath();
                break;
            case "accreditation sub type":
                sortListXpath = pageRepo.getHcoSp_Accreditation_AccreditationSubType_List_xPath();
                break;
            case "accreditation effective date":
                sortListXpath = pageRepo.getHcoSp_Accreditation_AccreditationEffDate_List_xPath();
                break;
            case "accreditation cancel date":
                sortListXpath = pageRepo.getHcoSp_Accreditation_CancelDate_List_xPath();
                break;
            case "source system":
                sortListXpath = pageRepo.getHcoSp_Accreditation_sourceSystem_List_xPath();
                break;
            case "last update date":
                sortListXpath = pageRepo.getHcoSp_Accreditation_LastUpdateDate_List_xPath();
                break;
            case "last update user":
                sortListXpath = pageRepo.getHcoSp_Accreditation_LastUpdateUser_List_xPath();
                break;
            default:
                Assertions.fail("Invalid Column! This column doesn't exist...");
                return;
        }

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }
    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_NiceIds(String sortedColumn,String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        String sortListXpath = null;

        if(sortedColumn.equalsIgnoreCase("Group Id"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_groupId_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Facility Id"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facId_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Group Type"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_grpTp_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Group Name"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_grpName_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Facility Name"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facName_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Effective Date"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_effDt_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Cancel Date"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_cancDt_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Cancel Reason"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_canRes_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Last Update Date"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_lastUpdDt_List_xPath() ;
        else if(sortedColumn.equalsIgnoreCase("Last Update User"))
            sortListXpath=pageRepo.getHcoSp_AddressDetails_NiceIdLevel_lastUpdUsr_List_xPath() ;


        else
            Assertions.fail("Invalid Column!This column doesn't exists...");

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));


        if (!sortedColumn.toLowerCase().contains(" date"))
        {
            if(!SortingUtilities.isSortedStrings(sortedList,order))
                Assertions.fail("Something went wrong!Sorting didn't happened properly for column : " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL3_hcpPracRel_altIds(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> sortedList;

        switch (sortedColumn.toLowerCase()) {
            case "identifier value":
                sortedList = pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_idVal();
                break;
            case "identifier type":
                sortedList = pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_idTp();
                break;
            case "effective date":
                sortedList = pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_effDt();
                break;
            case "cancel date":
                sortedList = pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_canDt();
                break;
            case "cancel reason code":
                sortedList = pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_canRes();
                break;
            default:
                Assertions.fail("Invalid Column! This column doesn't exist...");
                return;
        }

       if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
       else  {
           Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                   "Sorting didn't happen properly for column: " + sortedColumn);
       }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_billingLocs(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> sortedList;

        switch (sortedColumn.toLowerCase()) {
            case "address line one":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_addrLine1();
                break;
            case "address line two":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_addrLine2();
                break;
            case "city":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_city();
                break;
            case "zip postal code":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_postalZip();
                break;
            case "province state type":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_provinceStateType();
                break;
            case "country name":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_countryName();
                break;
            case "pmdmaid":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_pmdmmaid();
                break;
            case "last update date":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_lastUpdateDate();
                break;
            case "last update user":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_List_lastUpdateUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_billingLocs_contactMethod(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> sortedList;

        switch (sortedColumn.toLowerCase()) {
            case "contact method usage value":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_ContactMethodUsageValue();
                break;
            case "preferred contact method indicator":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_PreferredContactMethodIndicator();
                break;
            case "source system":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_SourceSystem();
                break;
            case "contact":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_Contact();
                break;
            case "contact method value":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_ContactMethodValue();
                break;
            case "last update date":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_LastUpdateDate();
                break;
            case "last update user":
                sortedList = pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_LastUpdateUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_cliaCertDet(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> sortedList;

        switch (sortedColumn.toLowerCase()) {
            case "clia number":
                sortedList = pageRepo.getAdddetails_CLIA_Cert_dataList_CLIANum();
                break;
            case "clia effective date":
                sortedList = pageRepo.getAdddetails_CLIA_Cert_dataList_CLIAEffDate();
                break;
            case "clia level type code":
                sortedList = pageRepo.getAdddetails_CLIA_Cert_dataList_CLIALvlTpCd();
                break;
            case "clia level type description":
                sortedList = pageRepo.getAdddetails_CLIA_Cert_dataList_CLIALevelTpDesc();
                break;
            case "clia expiration/termination date":
                sortedList = pageRepo.getAdddetails_CLIA_Cert_dataList_CLIAExpDate();
                break;
            case "clia term type":
                sortedList = pageRepo.getAdddetails_CLIA_Cert_dataList_CLIATermType();
                break;
            case "clia term type description":
                sortedList = pageRepo.getAdddetails_CLIA_Cert_dataList_CLIATermTypeDesc();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_provLim(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> sortedList;

        switch (sortedColumn.toLowerCase()) {
            case "patient begin age":
                sortedList = pageRepo.getAdddetails_ProvLim_dataList_patientBeginAge();
                break;
            case "patient end age":
                sortedList = pageRepo.getAdddetails_ProvLim_dataList_patientEndAge();
                break;
            case "gender":
                sortedList = pageRepo.getAdddetails_ProvLim_dataList_gender();
                break;
            case "last update date":
                sortedList = pageRepo.getAdddetails_ProvLim_dataList_lastUpdateDate();
                break;
            case "last update user":
                sortedList = pageRepo.getAdddetails_ProvLim_dataList_lastUpdateUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_provSchedDet(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> sortedList;

        switch (sortedColumn.toLowerCase()) {
            case "day of week":
                sortedList = pageRepo.getAdddetails_ProvSchedDet_dataList_dayOfWeek();
                break;
            case "start time":
                sortedList = pageRepo.getAdddetails_ProvSchedDet_dataList_startDate();
                break;
            case "end time":
                sortedList = pageRepo.getAdddetails_ProvSchedDet_dataList_endDate();
                break;
            case "status value":
                sortedList = pageRepo.getAdddetails_ProvSchedDet_dataList_statusValue();
                break;
            case "last update date":
                sortedList = pageRepo.getAdddetails_ProvSchedDet_dataList_lastUpdateDate();
                break;
            case "last update user":
                sortedList = pageRepo.getAdddetails_ProvSchedDet_dataList_lastUpdateUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_locLang(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> sortedList;

        switch (sortedColumn.toLowerCase()) {
            case "location language":
                sortedList = pageRepo.getAddDetailsLocLang_dataList_LocationLanguage();
                break;
            case "location language spoken by value":
                sortedList = pageRepo.getAddDetailsLocLang_dataList_LocationLanguageSpokenByValue();
                break;
            case "location language written by value":
                sortedList = pageRepo.getAddDetailsLocLang_dataList_LocationLanguageWrittenByValue();
                break;
            case "last update date":
                sortedList = pageRepo.getAddDetailsLocLang_dataList_LastUpdateDate();
                break;
            case "last update user":
                sortedList = pageRepo.getAddDetailsLocLang_dataList_LastUpdateUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_contactDetails(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        List<WebElement> sortedList;

        switch (sortedColumn.toLowerCase()) {
            case "contact method usage value":
                sortedList = pageRepo.getSpAddressDetails_contactDetails_dataList_contactMethodUsageValue();
                break;
            case "primary indicator":
                sortedList = pageRepo.getSpAddressDetails_contactDetails_dataList_primaryIndicator();
                break;
            case "admin system type":
                sortedList = pageRepo.getSpAddressDetails_contactDetails_dataList_adminSysTp();
                break;
            case "contact":
                sortedList = pageRepo.getSpAddressDetails_contactDetails_dataList_contact();
                break;
            case "contact method value":
                sortedList = pageRepo.getSpAddressDetails_contactDetails_dataList_contactMethodValue();
                break;
            case "last update date":
                sortedList = pageRepo.getSpAddressDetails_contactDetails_dataList_lastUpdateDate();
                break;
            case "last update user":
                sortedList = pageRepo.getSpAddressDetails_contactDetails_dataList_lastUpdateUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddDetailsL2_hcpPracRel(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String sortListXpath;

        switch (sortedColumn.toLowerCase()) {
            case "ltk":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_ltk_List_xPath();
                break;
            case "name":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_name_List_xPath();
                break;
            case "effective date":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_effDt_List_xPath();
                break;
            case "cancel date":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_cancDt_List_xPath();
                break;
            case "cancel reason code":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_cancReasCd_List_xPath();
                break;
            case "last updated date":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_lastUpdateDt_List_xPath();
                break;
            case "last updated user":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_lastUpdateUser_List_xPath();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }
        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

       if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
       else  {
           Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                   "Sorting didn't happen properly for column: " + sortedColumn);
       }
    }

    public static void sortColumn_Validate_HcoSpSummary_AltOthIds(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String sortListXpath;

        switch (sortedColumn.toLowerCase()) {
            case "identifier type":
                sortListXpath = pageRepo.getAlternateOtherIdentifiers_idType_List_xPath();
                break;
            case "identifier value":
                sortListXpath = pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath();
                break;
            case "effective date":
                sortListXpath = pageRepo.getAlternateOtherIdentifiers_effDate_List_xPath();
                break;
            case "cancel date":
                sortListXpath = pageRepo.getAlternateOtherIdentifiers_cancDate_List_xPath();
                break;
            case "cancel reason":
                sortListXpath = pageRepo.getAlternateOtherIdentifiers_cancReason_List_xPath();
                break;
            case "last update date":
                sortListXpath = pageRepo.getAlternateOtherIdentifiers_lastUpdateDate_List_xPath();
                break;
            case "last update user":
                sortListXpath = pageRepo.getAlternateOtherIdentifiers_lastUpdateUser_List_xPath();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

       if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
       else  {
           Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                   "Sorting didn't happen properly for column: " + sortedColumn);
       }
    }

    public static void sortColumn_Validate_HcoSpSummary_AddrssDetails_Section_Level1(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String sortListXpath;

        switch (sortedColumn.toLowerCase()) {
            case "address usage type":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_AddressUsageType_List_xPath();
                break;
            case "effective date":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_effDate_xPath();
                break;
            case "cancel date":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_cancDate_List_xPath();
                break;
            case "primary indicator":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_primaryIndicator_List_xPath();
                break;
            case "address line one":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_AddressLineOne_List_xPath();
                break;
            case "address line two":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_AddressLineTwo_List_xPath();
                break;
            case "city":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_City_List_xPath();
                break;
            case "zip postal code":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_postalZip_List_xPath();
                break;
            case "province state type":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_proviceStateType_List_xPath();
                break;
            case "country name":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_CountryName_List_xPath();
                break;
            case "handicap accessible indicator":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_handicapAccessInd_List_xPath();
                break;
            case "site survey score":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_SiteSurveyScore_List_xPath();
                break;
            case "address std status":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_AddressStdStatus_List_xPath();
                break;
            case "pmdmaid":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_pmdmMaid_List_xPath();
                break;
            case "last update date":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_lastUpdateDate_List_xPath();
                break;
            case "last update user":
                sortListXpath = pageRepo.getHcoSp_AddressDetails_lastUpdateUser_List_xPath();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

       if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }
       else  {
           Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                   "Sorting didn't happen properly for column: " + sortedColumn);
       }
    }

    public static void sortColumn_Validate_HcoSpSummary_HCO_HCP_Affiliation(String sortedColumn, String order) {
        Assertions.assertTrue(sortedColumn != null && !sortedColumn.isBlank(), "Sorted column must not be null or empty");
        Assertions.assertTrue(order != null && !order.isBlank(), "Order must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        String sortListXpath;

        switch (sortedColumn.toLowerCase()) {
            case "hcp ltk":
                sortListXpath = pageRepo.getHCOHCPAffiliation_hcpLtk();
                break;
            case "hcp mpin":
                sortListXpath = pageRepo.getHCOHCPAffiliation_hcpMpin();
                break;
            case "hcp pulse code":
                sortListXpath = pageRepo.getHCOHCPAffiliation_hcpPulsCode();
                break;
            case "hcp name":
                sortListXpath = pageRepo.getHCOHCPAffiliation_hcpName();
                break;
            case "effective date":
                sortListXpath = pageRepo.getHCOHCPAffiliation_effDate();
                break;
            case "cancel date":
                sortListXpath = pageRepo.getHCOHCPAffiliation_cancDate();
                break;
            case "cancel reason":
                sortListXpath = pageRepo.getHCOHCPAffiliation_cancReason();
                break;
            case "last updated date":
                sortListXpath = pageRepo.getHCOHCPAffiliation_lastUpDt();
                break;
            case "last updated user":
                sortListXpath = pageRepo.getHCOHCPAffiliation_lasUpUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        List<WebElement> sortedList = driver.findElements(By.xpath(sortListXpath));

        if (!sortedColumn.toLowerCase().contains(" date")) {
            Assertions.assertTrue(SortingUtilities.isSortedStrings(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }

        else  {
            Assertions.assertTrue(SortingUtilities.isSortedDateTime(sortedList, order),
                    "Sorting didn't happen properly for column: " + sortedColumn);
        }

    }

    public static void sortColumn_HcoSpSummary_Accreditation(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn;

        switch (sortColumn.toLowerCase()) {
            case "accreditation type":
                sortBtn = pageRepo.getAccreditation_sortButton_accType();
                break;
            case "accreditation description":
                sortBtn = pageRepo.getAccreditation_sortButton_accDesc();
                break;
            case "accreditation sub type":
                sortBtn = pageRepo.getAccreditation_sortButton_accSubTp();
                break;
            case "accreditation effective date":
                sortBtn = pageRepo.getAccreditation_sortButton_accEffDt();
                break;
            case "accreditation cancel date":
                sortBtn = pageRepo.getAccreditation_sortButton_accCancDt();
                break;
            case "source system":
                sortBtn = pageRepo.getAccreditation_sortButton_srcSys();
                break;
            case "last update date":
                sortBtn = pageRepo.getAccreditation_sortButton_lastUpdateDt();
                break;
            case "last update user":
                sortBtn = pageRepo.getAccreditation_sortButton_lastUpdateUser();
                break;
            default:
                Assertions.fail("No such column exists");
                return;
        }

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            Assertions.fail("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_NiceIds(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn;

        switch (sortColumn.toLowerCase()) {
            case "group id":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_grpId();
                break;
            case "facility id":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_facId();
                break;
            case "group type":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_grpTp();
                break;
            case "group name":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_grpName();
                break;
            case "facility name":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_facName();
                break;
            case "effective date":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_effDt();
                break;
            case "cancel date":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_canDt();
                break;
            case "cancel reason":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_canRes();
                break;
            case "last update date":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_lastUpdateDt();
                break;
            case "last update user":
                sortBtn = pageRepo.getHcoSp_AddressDetails_NiceIdLevel_sortBtn_lastUpdateUser();
                break;
            default:
                Assertions.fail("No such column exists");
                return;
        }

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            Assertions.fail("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_HcpPracRel_AltId(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn;

        switch (sortColumn.toLowerCase()) {
            case "identifier value":
                sortBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_sortBtn_idVal();
                break;
            case "identifier type":
                sortBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_sortBtn_idTp();
                break;
            case "effective date":
                sortBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_sortBtn_effDt();
                break;
            case "cancel date":
                sortBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_sortBtn_canDt();
                break;
            case "cancel reason code":
                sortBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_sortBtn_canRes();
                break;
            default:
                Assertions.fail("No such column exists");
                return;
        }

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            Assertions.fail("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_billingLocations_contactDetails(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn;

        switch (sortColumn.toLowerCase()) {
            case "contact method usage value":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_sortBtn_ContactMethodUsageValue();
                break;
            case "preferred contact method indicator":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_sortBtn_PreferredContactMethodIndicator();
                break;
            case "source system":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_sortBtn_SourceSystem();
                break;
            case "contact":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_sortBtn_Contact();
                break;
            case "contact method value":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_sortBtn_ContactMethodValue();
                break;
            case "last update date":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_sortBtn_LastUpdateDate();
                break;
            case "last update user":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_sortBtn_LastUpdateUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            Assertions.fail("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_billingLocations(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn;

        switch (sortColumn.toLowerCase()) {
            case "address line one":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_addrL1();
                break;
            case "address line two":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_addrL2();
                break;
            case "city":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_city();
                break;
            case "zip postal code":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_postalZip();
                break;
            case "province state type":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_provinceStateType();
                break;
            case "country name":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_countryName();
                break;
            case "pmdmaid":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_pmdmmaid();
                break;
            case "last update date":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_lastUpdateDt();
                break;
            case "last update user":
                sortBtn = pageRepo.getSpAddressDetails_billingLocations_sortBtn_lastUpdateUser();
                break;
            default:
                Assertions.fail("No such column exists");
                return;
        }

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            Assertions.fail("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_cliaCertDet(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn;

        switch (sortColumn.toLowerCase()) {
            case "clia number":
                sortBtn = pageRepo.getAdddetails_CLIA_Cert_sortBtn_CLIANum();
                break;
            case "clia effective date":
                sortBtn = pageRepo.getAdddetails_CLIA_Cert_sortBtn_CLIAEffDate();
                break;
            case "clia level type code":
                sortBtn = pageRepo.getAdddetails_CLIA_Cert_sortBtn_CLIALvlTpCd();
                break;
            case "clia level type description":
                sortBtn = pageRepo.getAdddetails_CLIA_Cert_sortBtn_CLIALevelTpDesc();
                break;
            case "clia expiration/termination date":
                sortBtn = pageRepo.getAdddetails_CLIA_Cert_sortBtn_CLIAExpDate();
                break;
            case "clia term type":
                sortBtn = pageRepo.getAdddetails_CLIA_Cert_sortBtn_CLIATermType();
                break;
            case "clia term type description":
                sortBtn = pageRepo.getAdddetails_CLIA_Cert_sortBtn_CLIATermTypeDesc();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            Assertions.fail("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_provLim(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn;

        switch (sortColumn.toLowerCase()) {
            case "patient begin age":
                sortBtn = pageRepo.getAdddetails_ProvLim_sortBtn_patientBeginAge();
                break;
            case "patient end age":
                sortBtn = pageRepo.getAdddetails_ProvLim_sortBtn_patientEndAge();
                break;
            case "gender":
                sortBtn = pageRepo.getAdddetails_ProvLim_sortBtn_gender();
                break;
            case "last update date":
                sortBtn = pageRepo.getAdddetails_ProvLim_sortBtn_lastUpdateDate();
                break;
            case "last update user":
                sortBtn = pageRepo.getAdddetails_ProvLim_sortBtn_lastUpdateUser();
                break;
            default:
                Assertions.fail("Invalid column! This column doesn't exist...");
                return;
        }

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            Assertions.fail("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_provSchedDet(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn;

        switch (sortColumn.toLowerCase()) {
            case "day of week":
                sortBtn = pageRepo.getAdddetails_ProvSchedDet_sortBtn_dayOfWeek();
                break;
            case "start time":
                sortBtn = pageRepo.getAdddetails_ProvSchedDet_sortBtn_startDate();
                break;
            case "end time":
                sortBtn = pageRepo.getAdddetails_ProvSchedDet_sortBtn_endDate();
                break;
            case "status value":
                sortBtn = pageRepo.getAdddetails_ProvSchedDet_sortBtn_satusValue();
                break;
            case "last update date":
                sortBtn = pageRepo.getAdddetails_ProvSchedDet_sortBtn_lastUpdateDate();
                break;
            case "last update user":
                sortBtn = pageRepo.getAdddetails_ProvSchedDet_sortBtn_lastUpdateUser();
                break;
            default:
                Assertions.fail("No such column exists");
                return;
        }

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            Assertions.fail("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_locLangs(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        WebElement sortBtn = getWebElement(sortColumn);

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click")|| clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            throw new IllegalArgumentException("Invalid click type");
        }
    }

    private static WebElement getWebElement(String sortColumn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        return switch (sortColumn.toLowerCase()) {
            case "location language" -> pageRepo.getAddDetailsLocLang_sortBtn_LocationLanguage();
            case "location language spoken by value" -> pageRepo.getAddDetailsLocLang_sortBtn_LocationLanguageSpokenByValue();
            case "location language written by value" -> pageRepo.getAddDetailsLocLang_sortBtn_LocationLanguageWrittenByValue();
            case "last update date" -> pageRepo.getAddDetailsLocLang_sortBtn_LastUpdateDate();
            case "last update user" -> pageRepo.getAddDetailsLocLang_sortBtn_LastUpdateUser();
            default -> throw new IllegalArgumentException("No Such Column Exists");
        };
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_contactDetails(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn = switch (sortColumn.toLowerCase()) {
            case "contact method usage value" -> pageRepo.getSpAddressDetails_contactDetails_sortBtn_contactMethodUsageValue();
            case "primary indicator" -> pageRepo.getSpAddressDetails_contactDetails_sortBtn_primaryIndicator();
            case "admin system type" -> pageRepo.getSpAddressDetails_contactDetails_sortBtn_adminSysTp();
            case "contact" -> pageRepo.getSpAddressDetails_contactDetails_sortBtn_contact();
            case "contact method value" -> pageRepo.getSpAddressDetails_contactDetails_sortBtn_contactMethodValue();
            case "last update date" -> pageRepo.getSpAddressDetails_contactDetails_sortBtn_lastUpdateDate();
            case "last update user" -> pageRepo.getSpAddressDetails_contactDetails_sortBtn_lastUpdateUser();
            default -> throw new IllegalArgumentException("No Such Column Exists");
        };

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click")|| clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            throw new IllegalArgumentException("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_AddrDetailsL2_HCP_Prac_Rel(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        WebElement sortBtn = getElement(sortColumn);

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click")|| clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            throw new IllegalArgumentException("Invalid click type");
        }
    }

    private static WebElement getElement(String sortColumn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        return switch (sortColumn.toLowerCase()) {
            case "ltk" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_SortBtn_Ltk();
            case "name" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_SortBtn_Name();
            case "effective date" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_SortBtn_effDt();
            case "cancel date" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_SortBtn_cancDt();
            case "cancel reason code" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_SortBtn_cancReasCd();
            case "last updated date" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_SortBtn_lastUpdateDt();
            case "last updated user" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_SortBtn_lastUpdateUser();
            default -> throw new IllegalArgumentException("No Such Column Exists");
        };
    }

    public static void sortColumn_HcoSpSummary_AltOthId(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        WebElement sortBtn = getSortBtn(sortColumn);

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click")|| clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            throw new IllegalArgumentException("Invalid click type");
        }
    }

    private static WebElement getSortBtn(String sortColumn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        return switch (sortColumn.toLowerCase()) {
            case "identifier type" -> pageRepo.getAlternateOtherIdentifiers_sortButton_idType();
            case "identifier value" -> pageRepo.getAlternateOtherIdentifiers_sortButton_idValue();
            case "effective date" -> pageRepo.getAlternateOtherIdentifiers_sortButton_effDate();
            case "cancel date" -> pageRepo.getAlternateOtherIdentifiers_sortButton_cancDate();
            case "cancel reason" -> pageRepo.getAlternateOtherIdentifiers_sortButton_cancReason();
            case "last update date" -> pageRepo.getAlternateOtherIdentifiers_sortButton_lastUpdateDate();
            case "last update user" -> pageRepo.getAlternateOtherIdentifiers_sortButton_lastUpdateUser();
            default -> throw new IllegalArgumentException("No Such Column Exists");
        };
    }

    public static void sortColumn_HcoSpSummary_AddresDetailsL1(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn = switch (sortColumn.toLowerCase()) {
            case "address usage type" -> pageRepo.getSpAddressDetailsL1_sortButton_addressUsageTp();
            case "effective date" -> pageRepo.getSpAddressDetailsL1_sortButton_effDate();
            case "cancel date" -> pageRepo.getSpAddressDetailsL1_sortButton_cancDate();
            case "primary indicator" -> pageRepo.getSpAddressDetailsL1_sortButton_primaryIndicator();
            case "address line one" -> pageRepo.getSpAddressDetailsL1_sortButton_addressLineOne();
            case "address line two" -> pageRepo.getSpAddressDetailsL1_sortButton_addresslineTwo();
            case "city" -> pageRepo.getSpAddressDetailsL1_sortButton_city();
            case "zip postal code" -> pageRepo.getSpAddressDetailsL1_sortButton_postalZip();
            case "province state type" -> pageRepo.getSpAddressDetailsL1_sortButton_provinceStateType();
            case "country name" -> pageRepo.getSpAddressDetailsL1_sortButton_countryName();
            case "handicap accessible indicator" -> pageRepo.getSpAddressDetailsL1_sortButton_handicapAccessibleIndicator();
            case "site survey score" -> pageRepo.getSpAddressDetailsL1_sortButton_siteSurveyScore();
            case "address std status" -> pageRepo.getSpAddressDetailsL1_sortButton_addressStdStatus();
            case "pmdmaid" -> pageRepo.getSpAddressDetailsL1_sortButton_pmdmMaid();
            case "last update date" -> pageRepo.getSpAddressDetailsL1_sortButton_lastUpdateDate();
            case "last update user" -> pageRepo.getSpAddressDetailsL1_sortButton_lastUpdateUser();
            default -> throw new IllegalArgumentException("No Such Column Exists");
        };

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click")|| clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            throw new IllegalArgumentException("Invalid click type");
        }
    }

    public static void sortColumn_HcoSpSummary_HCO_HCP_Affiliation(String clickType, String sortColumn) {
        Assertions.assertTrue(sortColumn != null && !sortColumn.isBlank(), "Sort column must not be null or empty");
        Assertions.assertTrue(clickType != null && !clickType.isBlank(), "Click type must not be null or empty");

        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sortBtn = switch (sortColumn.toLowerCase()) {
            case "hcp ltk" -> pageRepo.getSpHcoHcpAffil_sortButton_hcpLTK();
            case "hcp mpin" -> pageRepo.getSpHcoHcpAffil_sortButton_hcpMpin();
            case "hcp pulse code" -> pageRepo.getSpHcoHcpAffil_sortButton_hcpPulseCode();
            case "hcp name" -> pageRepo.getSpHcoHcpAffil_sortButton_hcpName();
            case "effective date" -> pageRepo.getSpHcoHcpAffil_sortButton_effDate();
            case "cancel date" -> pageRepo.getSpHcoHcpAffil_sortButton_cancDate();
            case "cancel reason" -> pageRepo.getSpHcoHcpAffil_sortButton_cancReason();
            case "last updated date" -> pageRepo.getSpHcoHcpAffil_sortButton_lastUpdateDate();
            case "last updated user" -> pageRepo.getSpHcoHcpAffil_sortButton_lastUpdateUser();
            default -> throw new IllegalArgumentException("No Such Column Exists");
        };

        waitUntilClickable(driver, sortBtn, 20);

        if (clickType.equalsIgnoreCase("single click") || clickType.equalsIgnoreCase("click") || clickType.equalsIgnoreCase("clicks")) {
            JS_Executor.jsClick(driver, sortBtn);
        } else if (clickType.equalsIgnoreCase("double click") || clickType.equalsIgnoreCase("double clicks")) {
            MouseActions.userDoubleClicks(sortBtn);
        } else {
            throw new IllegalArgumentException("Invalid click type : "+clickType);
        }
    }

    public static void enterFilterDataHCOHCPAffilSection(String hcpLtk,String hcpMpin,String hcpPulseCode,String hcpName,String cancReason,String lastUpdateUser) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getSpHcoHcpAffil_filterInput_hcpLtk().sendKeys(hcpLtk);
        pageRepo.getSpHcoHcpAffil_filterInput_hcpMpin().sendKeys(hcpMpin);
        pageRepo.getSpHcoHcpAffil_filterInput_hcpPulseCode().sendKeys(hcpPulseCode);
        pageRepo.getSpHcoHcpAffil_filterInput_hcpName().sendKeys(hcpName);
        pageRepo.getSpHcoHcpAffil_filterInput_cancReason().sendKeys(cancReason);
        pageRepo.getSpHcoHcpAffil_filterInput_lastUpdateUser().sendKeys(lastUpdateUser);
    }

    public static void verifyFilterDataAddressDetailsL1()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getAddressDetails_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        System.out.println(expectedRows);
        for(String ar[]:expectedRows)
        {
            System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]+" "+ar[4]+" "+ar[5]+" "+ar[6]+" "+ar[7]+" "
                    +ar[8]+" "+ar[9]+" "+ar[10]+" "+ar[11] );
            String exp_AddressUsageType_=ar[0],exp_PrimaryIndicator_=ar[1], exp_AddressLineOne_=ar[2],exp_AddressLineTwo_=ar[3],
                    exp_city=ar[4],exp_zipPostalCode=ar[5],exp_provinceStateType=ar[6],
                    exp_countryName=ar[7],  exp_handicapAccessibleIndicator=ar[8],exp_siteSurveyScore =ar[9], exp_AddressStdStatus=ar[10],
                    exp_PMDMAID =ar[11];

            int listSize;
            boolean searchRec=true;

            List<WebElement> addressUsageTypeList;
            List<WebElement> primaryIndicatorList;
            List<WebElement> addressLineOneList ;
            List<WebElement> addressLineTwoList ;
            List<WebElement> cityList ;
            List<WebElement> zipPostalCodeList ;
            List<WebElement> provinceStateTypeList;
            List<WebElement> countryNameList;
            List<WebElement> handicapAccessibleIndicatorList ;
            List<WebElement> siteSurveyScoreList ;
            List<WebElement> AddressStdStatusList ;
            List<WebElement> PMDMAIDList ;
            //declare list of records according to flow

            WebElement setPageLimit100Btn = pageRepo.getSpAddressDetailsL1_nextPage_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {

                addressUsageTypeList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AddressUsageType_List_xPath());
                primaryIndicatorList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_primaryIndicator_List_xPath());
                addressLineOneList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AddressLineOne_List_xPath());
                addressLineTwoList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AddressLineTwo_List_xPath());
                cityList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_City_List_xPath());
                zipPostalCodeList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_postalZip_List_xPath());
                provinceStateTypeList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_proviceStateType_List_xPath());
                countryNameList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_CountryName_List_xPath());
                handicapAccessibleIndicatorList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_handicapAccessInd_List_xPath());
                siteSurveyScoreList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_SiteSurveyScore_List_xPath());
                AddressStdStatusList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AddressStdStatus_List_xPath());
                PMDMAIDList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_pmdmMaid_List_xPath());

                listSize=addressUsageTypeList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(addressUsageTypeList, i, exp_AddressUsageType_) &&
                            isListElementTxtEqualExpected.test(primaryIndicatorList, i, exp_PrimaryIndicator_) &&
                            isListElementTxtEqualExpected.test(addressLineOneList, i, exp_AddressLineOne_) &&
                            isListElementTxtEqualExpected.test(addressLineTwoList, i, exp_AddressLineTwo_) &&
                            isListElementTxtEqualExpected.test(cityList, i, exp_city) &&
                            isListElementTxtEqualExpected.test(zipPostalCodeList, i, exp_zipPostalCode) &&
                            isListElementTxtEqualExpected.test(provinceStateTypeList, i, exp_provinceStateType) &&
                            isListElementTxtEqualExpected.test(countryNameList, i, exp_countryName) &&
                            isListElementTxtEqualExpected.test(handicapAccessibleIndicatorList, i, exp_handicapAccessibleIndicator) &&
                            isListElementTxtEqualExpected.test(siteSurveyScoreList, i, exp_siteSurveyScore) &&
                            isListElementTxtEqualExpected.test(AddressStdStatusList, i, exp_AddressStdStatus) &&
                            isListElementTxtEqualExpected.test(PMDMAIDList, i, exp_PMDMAID))

                    {
                        System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getSpAddressDetailsL1_nextPage_Btn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetailsL1_noNextPage_errMsg(); //get no next page error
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

           List<WebElement> addressUsageTypeList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AddressUsageType_List_xPath());
            List<WebElement> primaryIndicatorList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_primaryIndicator_List_xPath());
            List<WebElement>  addressLineOneList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AddressLineOne_List_xPath());
            List<WebElement>  addressLineTwoList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AddressLineTwo_List_xPath());
            List<WebElement>  cityList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_City_List_xPath());
            List<WebElement> zipPostalCodeList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_postalZip_List_xPath());
            List<WebElement> provinceStateTypeList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_proviceStateType_List_xPath());
            List<WebElement> countryNameList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_proviceStateType_List_xPath());
            List<WebElement> handicapAccessibleIndicatorList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_handicapAccessInd_List_xPath());
            List<WebElement>  siteSurveyScoreList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_SiteSurveyScore_List_xPath());
            List<WebElement> AddressStdStatusList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AddressStdStatus_List_xPath());
            List<WebElement> PMDMAIDList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_pmdmMaid_List_xPath());


            int listSize=addressUsageTypeList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String act_addUsageTp = getNthWebElementText.apply(addressUsageTypeList, i),
                        act_primaryInd = getNthWebElementText.apply(primaryIndicatorList, i),
                        act_addLine1 = getNthWebElementText.apply(addressLineOneList, i),
                        act_addline2 = getNthWebElementText.apply(addressLineTwoList, i),
                        act_city = getNthWebElementText.apply(cityList, i),
                        act_zip = getNthWebElementText.apply(zipPostalCodeList, i),
                        act_stateTp = getNthWebElementText.apply(provinceStateTypeList, i),
                        act_countryName = getNthWebElementText.apply(countryNameList, i),
                        act_handAccInd = getNthWebElementText.apply(handicapAccessibleIndicatorList, i),
                        act_siteSurveyScore = getNthWebElementText.apply(siteSurveyScoreList, i),
                        act_AddrStdStatus = getNthWebElementText.apply(AddressStdStatusList, i),
                        act_pmdmMaid = getNthWebElementText.apply(PMDMAIDList, i);


                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]+" "+ar[4]+" "+ar[5]+" "+ar[6]+" "+ar[7]+" "
                            +ar[8]+" "+ar[9]+" "+ar[10]+" "+ar[11] );

                    if(ar[0].equals(act_addUsageTp) && ar[1].equals(act_primaryInd) && ar[2].equals(act_addLine1)
                            && ar[3].equals(act_addline2) && ar[4].equals(act_city) && ar[5].equals(act_zip)
                            && ar[6].equals(act_stateTp) && ar[7].equals(act_countryName) && ar[8].equals(act_handAccInd)
                            && ar[9].equals(act_siteSurveyScore) && ar[10].equals(act_AddrStdStatus) && ar[11].equals(act_pmdmMaid))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getSpAddressDetailsL1_nextPage_Btn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetailsL1_noNextPage_errMsg() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void  verifyFilterAccreditation()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getAccreditation_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String exp_accTp=ar[0],exp_accDes=ar[1],
                    exp_accSubTp=ar[2],exp_srcSys=ar[3],exp_lastUpdUsr=ar[4] ;

            int listSize;
            boolean searchRec=true;

            List<WebElement> accTpList;
            List<WebElement> accDescList;
            List<WebElement> accSubTpList ;
            List<WebElement> srcSysList ;
            List<WebElement> lastUpdateUserList ;//declare list of records according to flow


            WebElement setPageLimit100Btn = pageRepo.getAccreditation_setPageLimit_100_btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {

                accTpList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_AccreditationType_List_xPath());
                accDescList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_AccreditationDesc_List_xPath());
                accSubTpList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_AccreditationSubType_List_xPath());
                srcSysList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_sourceSystem_List_xPath());
                lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_LastUpdateUser_List_xPath());


                listSize=accTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if ( isListElementTxtEqualExpected.test(accTpList, i, exp_accTp) &&
                            isListElementTxtEqualExpected.test(accDescList, i, exp_accDes) &&
                            isListElementTxtEqualExpected.test(accSubTpList, i, exp_accSubTp) &&
                            isListElementTxtEqualExpected.test(srcSysList, i, exp_srcSys) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, exp_lastUpdUsr)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getAccreditation_nextBtn();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpAccreditation_noNextPage_errMsg(); //get no next page error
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

            List<WebElement> accTpList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_AccreditationType_List_xPath());
            List<WebElement> accDescList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_AccreditationDesc_List_xPath());
            List<WebElement>  accSubTpList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_AccreditationSubType_List_xPath());
            List<WebElement>  srcSysList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_sourceSystem_List_xPath());
            List<WebElement>  lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getHcoSp_Accreditation_LastUpdateUser_List_xPath());


            int listSize=accTpList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actAccTp=getNthWebElementText.apply(accTpList, i),
                        actAccDesc=getNthWebElementText.apply(accDescList, i),
                        actAccSubTp=getNthWebElementText.apply(accSubTpList, i),
                        actSrcSys=getNthWebElementText.apply(srcSysList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actAccTp) && ar[1].equals(actAccDesc)
                            && ar[2].equals(actAccSubTp) && ar[3].equals(actSrcSys)
                            && ar[4].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getAccreditation_nextBtn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAccreditation_noNextPage_errMsg() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetailsL3_hcpPracRel_Altids() {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getAlternateIDs_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            String exp_idVal=ar[0],exp_idTp=ar[1],
                    exp_effDt=ar[2],exp_canDt=ar[3],exp_canRes=ar[4] ;

            boolean searchRec=true;
            WebElement pageBtn100 = pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_100() ;//get page limit 100 button
            Assertions.assertNotNull(pageBtn100, "page button 100 should not be null");
            waitUntilClickable(driver, pageBtn100, 20);
            pageBtn100.click();

            WebElement nextPageBtn;
            while(searchRec) {

                List<WebElement> idValList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_idVal().toString());
                List<WebElement> idTpList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_idTp().toString());
                List<WebElement> effDtList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_effDt().toString());
                List<WebElement> canDtList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_canDt().toString());
                List<WebElement> cancReasonCdList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_canRes().toString());


                for (int i = 0; i < idValList.size() ; i++) {
                    if (idValList.get(i).getText().equals(exp_idVal)
                            && idTpList.get(i).getText().equals(exp_idTp)
                            && effDtList.get(i).getText().equals(exp_effDt)
                            && canDtList.get(i).getText().equals(exp_canDt)
                            && cancReasonCdList.get(i).getText().equals(exp_canRes)) {

                        searchRec = false;
                        break;
                    }
                }
                if(searchRec) {
                    waitUntilClickable(driver,pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_nextPage(),20);
                    pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_nextPage().click();
                    //goto next page;
                    try {
                        if (pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_errorMsg_NoNextPage().isDisplayed()) {
                            Assertions.fail("There is no next page available");
                        }
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows

        boolean search=true;
        while(search){

            List<WebElement> idValList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_idVal().toString());
            List<WebElement> idTpList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_idTp().toString());
            List<WebElement> effDtList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_effDt().toString());
            List<WebElement> canDtList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_canDt().toString());
            List<WebElement> cancReasonCdList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_canRes().toString());


            for (int i = 0; i < idValList.size() ; i++)
            {
                String actIdVal=getNthWebElementText.apply(idValList, i),
                        actIdTp=getNthWebElementText.apply(idTpList, i),
                        actEffDt=getNthWebElementText.apply(effDtList, i),
                        actCanDt=getNthWebElementText.apply(canDtList, i),
                        actCanRes=getNthWebElementText.apply(cancReasonCdList, i);
                boolean matchFound=false;

                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actIdVal) && ar[1].equals(actIdTp)
                            && ar[2].equals(actEffDt) && ar[3].equals(actCanDt)
                            && ar[4].equals(actCanRes))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_nextPage() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_errorMsg_NoNextPage() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetailsL2_Niceids(){
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getNiceIdentifiers_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            String exp_grpId=ar[0],exp_facId=ar[1],
                    exp_grpTp=ar[2],exp_grpName=ar[3],exp_facName=ar[4],
                    exp_canReas=ar[5],exp_lastUpdUsr=ar[6] ;

            int listSize;
            boolean searchRec=true;

            List<WebElement> grpIdList;
            List<WebElement> facIdList;
            List<WebElement> grpTpList ;
            List<WebElement> grpNameList;
            List<WebElement> facNameList;
            List<WebElement> cancResList ;
            List<WebElement> lastUpdateUserList ;//declare list of records according to flow

            WebElement setPageLimit100Btn = pageRepo.getSpAddressDetails_NiceIdLevel_setPageLimit_100_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                grpIdList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_groupId_List_xPath());
                facIdList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facId_List_xPath());
                grpTpList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_grpTp_List_xPath());
                grpNameList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_grpName_List_xPath());
                facNameList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facName_List_xPath());
                cancResList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_canRes_List_xPath());
                lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_lastUpdUsr_List_xPath());


                listSize=grpIdList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(grpIdList, i, exp_grpId) &&
                            isListElementTxtEqualExpected.test(facIdList, i, exp_facId) &&
                            isListElementTxtEqualExpected.test(grpTpList, i, exp_grpTp) &&
                            isListElementTxtEqualExpected.test(grpNameList, i, exp_grpName) &&
                            isListElementTxtEqualExpected.test(facNameList, i, exp_facName) &&
                            isListElementTxtEqualExpected.test(cancResList, i, exp_canReas) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, exp_lastUpdUsr)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getSpAddressDetails_NiceIdLevel_nextPage_Btn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_NiceIdLevel_noNextPage_errMsg(); //get no next page error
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

            List<WebElement>  grpIdList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_groupId_List_xPath());
            List<WebElement> facIdList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facId_List_xPath());
            List<WebElement>  grpTpList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_grpTp_List_xPath());
            List<WebElement>  grpNameList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_grpName_List_xPath());
            List<WebElement> facNameList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facName_List_xPath());
            List<WebElement>  cancResList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_canRes_List_xPath());
            List<WebElement> lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_lastUpdUsr_List_xPath());


            int listSize=grpIdList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actGrpId=getNthWebElementText.apply(grpIdList, i),
                        actFacId=getNthWebElementText.apply(facIdList, i),
                        actGrpTp=getNthWebElementText.apply(grpTpList, i),
                        actGrpName=getNthWebElementText.apply(grpNameList, i),
                        actFacName=getNthWebElementText.apply(facNameList, i),
                        actCanReason=getNthWebElementText.apply(cancResList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actGrpId) && ar[1].equals(actFacId) && ar[2].equals(actGrpTp) &&
                            ar[3].equals(actGrpName) && ar[4].equals(actFacName)
                            && ar[5].equals(actCanReason) &&ar[6].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getSpAddressDetails_NiceIdLevel_nextPage_Btn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_NiceIdLevel_noNextPage_errMsg() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetails_provLim()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getProviderLimitations_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }

        for(String[] ar :expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String exp_begAge=ar[0],exp_endAge=ar[1],
                    exp_gen=ar[2],exp_lastUpdUsr=ar[3] ;

            boolean searchRec=true;
            WebElement pageBtn100 = pageRepo.getAdddetails_ProvLim_pageBtn_100();//get page limit 100 button
            Assertions.assertNotNull(pageBtn100, "page button 100 should not be null");
            waitUntilClickable(driver,pageBtn100,20);
            pageBtn100.click();

            while(searchRec) {

                List<WebElement> begageList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvLim_dataList_patientBeginAge().toString());
                List<WebElement> endAgeList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvLim_dataList_patientEndAge().toString());
                List<WebElement> genList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvLim_dataList_gender().toString());
                List<WebElement> lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvLim_dataList_lastUpdateUser().toString());

                for (int i = 0; i < begageList.size() ; i++)
                {
                    if (isListElementTxtEqualExpected.test(begageList, i, exp_begAge) &&
                            isListElementTxtEqualExpected.test(endAgeList, i, exp_endAge) &&
                            isListElementTxtEqualExpected.test(genList, i, exp_gen) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, exp_lastUpdUsr)
                            )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {
                    WebElement nextPageBtn = pageRepo.getAdddetails_ProvLim_pageBtn_next();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getAdddetails_ProvLim_pageErrMsg_noNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("There is no next page available");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement> begageList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvLim_dataList_patientBeginAge().toString());
            List<WebElement> endAgeList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvLim_dataList_patientEndAge().toString());
            List<WebElement> genList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvLim_dataList_gender().toString());
            List<WebElement> lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvLim_dataList_lastUpdateUser().toString());


            for (int i = 0; i < begageList.size() ; i++)
            {
                String actBA=getNthWebElementText.apply(begageList, i),
                        actEA=getNthWebElementText.apply(endAgeList, i),
                        actGen=getNthWebElementText.apply(genList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;

                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actBA) && ar[1].equals(actEA)
                            && ar[2].equals(actGen) && ar[3].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getAdddetails_ProvLim_pageBtn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAdddetails_ProvLim_pageErrMsg_noNextPage() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetails_billingDetContactDetails()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getBillingLocationsContactDetails_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //CLIA Number
            String exp_contMethUsgVal=ar[0],exp_prefContMethInd=ar[1],
                    exp_srcSysTp=ar[2],exp_cont=ar[3],
                    exp_contMethVal=ar[4],exp_lastUpdUsr=ar[5] ;

            boolean searchRec=true;

            //declare list of records according to flow
            WebElement setPageLimit100Btn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_100();//get page limit 100 button
            Assertions.assertNotNull(setPageLimit100Btn, "page button 100 should not be null");
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();

            while(searchRec)
            {
                List<WebElement> contMethUsgValList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_ContactMethodUsageValue().toString());
                List<WebElement> prefContMethIndList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_PreferredContactMethodIndicator().toString());
                List<WebElement> srcSysTpList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_SourceSystem().toString());
                List<WebElement> contList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_Contact().toString());
                List<WebElement> contMethValList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_ContactMethodValue().toString());
                List<WebElement> lastUpdUserList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_LastUpdateUser().toString());

                for (int i = 0; i < contMethUsgValList.size() ; i++)
                {
                    if (isListElementTxtEqualExpected.test(contMethUsgValList, i, exp_contMethUsgVal) &&
                            isListElementTxtEqualExpected.test(prefContMethIndList, i, exp_prefContMethInd) &&
                            isListElementTxtEqualExpected.test(srcSysTpList, i, exp_srcSysTp) &&
                            isListElementTxtEqualExpected.test(contList, i, exp_cont) &&
                            isListElementTxtEqualExpected.test(contMethValList, i, exp_contMethVal) &&
                            isListElementTxtEqualExpected.test(lastUpdUserList, i, exp_lastUpdUsr))
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    WebElement nextPageBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_btn_next();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_errMsg_noNextpage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("There is no next page available");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement>  contMethUsgValList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_ContactMethodUsageValue().toString());
            List<WebElement> prefContMethIndList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_PreferredContactMethodIndicator().toString());
            List<WebElement> srcSysTpList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_SourceSystem().toString());
            List<WebElement> contList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_Contact().toString());
            List<WebElement> contMethValList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_ContactMethodValue().toString());
            List<WebElement> lastUpdUserList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_LastUpdateUser().toString());


            for (int i = 0; i < contMethUsgValList.size() ; i++)
            {
                String act1=getNthWebElementText.apply(contMethUsgValList, i),
                        act2=getNthWebElementText.apply(prefContMethIndList, i),
                        act3=getNthWebElementText.apply(srcSysTpList, i),
                        act4=getNthWebElementText.apply(contList, i),
                        act5=getNthWebElementText.apply(contMethValList, i),
                        act6=getNthWebElementText.apply(lastUpdUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(act1) && ar[1].equals(act2)
                            && ar[2].equals(act3) && ar[3].equals(act4)
                            && ar[4].equals(act5)&& ar[5].equals(act6))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_btn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_errMsg_noNextpage() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetails_billingLoc()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getBillingLocations_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //CLIA Number
            String exp_addL1=ar[0],exp_addL2=ar[1],
                    exp_city=ar[2],exp_zip=ar[3],
                    exp_provStTp=ar[4],exp_countryName=ar[5] ,
                    exp_pmdmaid=ar[6],exp_lastUpdUsr=ar[7] ;

            boolean searchRec=true;

            //declare list of records according to flow
            WebElement setPageLimit100Btn = pageRepo.getSpAddressDetails_billingLocations_pagination_Btn_setLimit_100();//get page limit 100 button
            Assertions.assertNotNull(setPageLimit100Btn, "page button 100 should not be null");
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                List<WebElement> addL1List=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_addrLine1().toString());
                List<WebElement> addL2List=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_addrLine2().toString());
                List<WebElement> cityList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_city().toString());
                List<WebElement> zipList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_postalZip().toString());
                List<WebElement> provStTpList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_provinceStateType().toString());
                List<WebElement> countryNameList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_countryName().toString());
                List<WebElement> pmdmaidList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_pmdmmaid().toString());
                List<WebElement> lastUpdUserList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_lastUpdateUser().toString());

                for (int i = 0; i < addL1List.size() ; i++)
                {
                    if (isListElementTxtEqualExpected.test(addL1List, i, exp_addL1) &&
                            isListElementTxtEqualExpected.test(addL2List, i, exp_addL2) &&
                            isListElementTxtEqualExpected.test(cityList, i, exp_city) &&
                            isListElementTxtEqualExpected.test(zipList, i, exp_zip) &&
                            isListElementTxtEqualExpected.test(provStTpList, i, exp_provStTp) &&
                            isListElementTxtEqualExpected.test(countryNameList, i, exp_countryName) &&
                            isListElementTxtEqualExpected.test(pmdmaidList, i, exp_pmdmaid) &&
                            isListElementTxtEqualExpected.test(lastUpdUserList, i, exp_lastUpdUsr)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getSpAddressDetails_billingLocations_pagination_Btn_Next();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_billingLocations_pagination_errMsg_noNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("There is no next page available");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement> addL1List=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_addrLine1().toString());
            List<WebElement> addL2List=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_addrLine2().toString());
            List<WebElement> cityList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_city().toString());
            List<WebElement> zipList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_postalZip().toString());
            List<WebElement> provStTpList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_provinceStateType().toString());
            List<WebElement> countryNameList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_countryName().toString());
            List<WebElement> pmdmaidList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_pmdmmaid().toString());
            List<WebElement> lastUpdUserList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_billingLocations_List_lastUpdateUser().toString());

            for (int i = 0; i < addL1List.size() ; i++)
            {
                String act1=getNthWebElementText.apply(addL1List, i),
                        act2=getNthWebElementText.apply(addL2List, i),
                        act3=getNthWebElementText.apply(cityList, i),
                        act4=getNthWebElementText.apply(zipList, i),
                        act5=getNthWebElementText.apply(provStTpList, i),
                        act6=getNthWebElementText.apply(countryNameList, i),
                        act7=getNthWebElementText.apply(pmdmaidList, i),
                        act8=getNthWebElementText.apply(lastUpdUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(act1) && ar[1].equals(act2)
                            && ar[2].equals(act3) && ar[3].equals(act4)
                            && ar[4].equals(act5)&& ar[5].equals(act6)
                            && ar[6].equals(act7)&& ar[7].equals(act8))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getSpAddressDetails_billingLocations_pagination_Btn_Next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_billingLocations_pagination_errMsg_noNextPage() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetails_contactDetails()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getContactDetails_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //CLIA Number
            String exp_contMethUsgVal=ar[0],exp_primInd=ar[1],
                    exp_adSysTp=ar[2],exp_cont=ar[3],
                    exp_contMethVal=ar[4],exp_lastUpdUsr=ar[5] ;

            boolean searchRec=true;

            WebElement setPageLimit100Btn = pageRepo.getSpAddressDetails_contactDetails_pagination_setLimit_100();//get page limit 100 button
            Assertions.assertNotNull(setPageLimit100Btn, "page button 100 should not be null");
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                List<WebElement> contMethUsgValList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_contactMethodUsageValue().toString());
                List<WebElement> primIndList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_primaryIndicator().toString());
                List<WebElement> adSysTpList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_adminSysTp().toString());
                List<WebElement> contList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_contact().toString());
                List<WebElement> contMethValList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_contactMethodValue().toString());
                List<WebElement> lastUpdUserList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_lastUpdateUser().toString());

                for (int i = 0; i < contMethUsgValList.size() ; i++)
                {
                    if (isListElementTxtEqualExpected.test(contMethUsgValList, i, exp_contMethUsgVal) &&
                            isListElementTxtEqualExpected.test(primIndList, i, exp_primInd) &&
                            isListElementTxtEqualExpected.test(adSysTpList, i, exp_adSysTp) &&
                            isListElementTxtEqualExpected.test(contList, i, exp_cont) &&
                            isListElementTxtEqualExpected.test(contMethValList, i, exp_contMethVal) &&
                            isListElementTxtEqualExpected.test(lastUpdUserList, i, exp_lastUpdUsr)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getSpAddressDetails_contactDetails_pagination_next();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_contactDetails_pagination_errorMsg_NoNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("There is no next page available");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement>  contMethUsgValList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_contactMethodUsageValue().toString());
            List<WebElement> primIndList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_primaryIndicator().toString());
            List<WebElement> adSysTpList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_adminSysTp().toString());
            List<WebElement> contList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_contact().toString());
            List<WebElement> contMethValList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_contactMethodValue().toString());
            List<WebElement> lastUpdUserList=getWebElementsByXpath.apply(pageRepo.getSpAddressDetails_contactDetails_dataList_lastUpdateUser().toString());


            for (int i = 0; i < contMethUsgValList.size() ; i++)
            {
                String act1=getNthWebElementText.apply(contMethUsgValList, i),
                        act2=getNthWebElementText.apply(primIndList, i),
                        act3=getNthWebElementText.apply(adSysTpList, i),
                        act4=getNthWebElementText.apply(contList, i),
                        act5=getNthWebElementText.apply(contMethValList, i),
                        act6=getNthWebElementText.apply(lastUpdUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(act1) && ar[1].equals(act2)
                            && ar[2].equals(act3) && ar[3].equals(act4)
                            && ar[4].equals(act5)&& ar[5].equals(act6))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getSpAddressDetails_contactDetails_pagination_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_contactDetails_pagination_errorMsg_NoNextPage() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetails_cliaCerts()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getCliaCertificationDetails_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //CLIA Number | CLIA Level Type Code | CLIA Level Type Description | CLIA Term Type | CLIA Term Type Description
            String exp_cNum=ar[0],exp_clvlTpCd=ar[1],
                    exp_clvlTpDesc=ar[2],exp_cTermTp=ar[3],
                    exp_cTermTpDesc=ar[4] ;

            boolean searchRec=true;

            WebElement setPageLimit100Btn = pageRepo.getAdddetails_CLIA_Cert_pageBtn_100();//get page limit 100 button
            Assertions.assertNotNull(setPageLimit100Btn, "page button 100 should not be null");
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {
                List<WebElement> cliaNumList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIANum().toString());
                List<WebElement> cliaLvlTpCdList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIALvlTpCd().toString());
                List<WebElement> cliaLvlTpDescList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIALevelTpDesc().toString());
                List<WebElement> cliaTermTpList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIATermType().toString());
                List<WebElement> cliaTermTpDescList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIATermTypeDesc().toString());

                for (int i = 0; i < cliaNumList.size() ; i++)
                {
                    if (isListElementTxtEqualExpected.test(cliaNumList, i, exp_cNum) &&
                            isListElementTxtEqualExpected.test(cliaLvlTpCdList, i, exp_clvlTpCd) &&
                            isListElementTxtEqualExpected.test(cliaLvlTpDescList, i, exp_clvlTpDesc) &&
                            isListElementTxtEqualExpected.test(cliaTermTpList, i, exp_cTermTp) &&
                            isListElementTxtEqualExpected.test(cliaTermTpDescList, i, exp_cTermTpDesc)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getAdddetails_CLIA_Cert_pageBtn_next();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getAdddetails_CLIA_Cert_pageErrMsg_noNextPage(); //get no next page error
                        if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                            Assertions.fail("There is no next page available");
                    }
                    catch (NoSuchElementException e) {
                        TakeUIScreenshot.capture(driver);
                    }//handeling NoSuchElement Exception if error msg doesnt appear
                }
            }

        }//end of loop ar[]:expectedRows
        boolean search=true;
        while(search){

            List<WebElement>  cliaNumList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIANum().toString());
            List<WebElement> cliaLvlTpCdList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIALvlTpCd().toString());
            List<WebElement> cliaLvlTpDescList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIALevelTpDesc().toString());
            List<WebElement> cliaTermTpList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIATermType().toString());
            List<WebElement> cliaTermTpDescList=getWebElementsByXpath.apply(pageRepo.getAdddetails_CLIA_Cert_dataList_CLIATermTypeDesc().toString());

            for (int i = 0; i < cliaNumList.size() ; i++)
            {
                String actCN=getNthWebElementText.apply(cliaNumList, i),
                        actCLTpCd=getNthWebElementText.apply(cliaLvlTpCdList, i),
                        actCLTpDesc=getNthWebElementText.apply(cliaLvlTpDescList, i),
                        actCTrTp=getNthWebElementText.apply(cliaTermTpList, i),
                        actCTrTpDesc=getNthWebElementText.apply(cliaTermTpDescList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actCN) && ar[1].equals(actCLTpCd)
                            && ar[2].equals(actCLTpDesc) && ar[3].equals(actCTrTp)
                            && ar[4].equals(actCTrTpDesc))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getAdddetails_CLIA_Cert_pageBtn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAdddetails_CLIA_Cert_pageErrMsg_noNextPage() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetails_provSched()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getProviderScheduleDetails_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String exp_dow=ar[0],exp_statusVal=ar[1],
                    exp_lastUpdUsr=ar[2] ;

            int listSize;
            boolean searchRec=true;

            List<WebElement> dayOfWeekList;
            List<WebElement> statusValList;
            List<WebElement> lastUpdateUserList ;//declare list of records according to flow


            WebElement setPageLimit100Btn = pageRepo.getAdddetails_ProvSchedDet_pageBtn_100();//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {

                dayOfWeekList= getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvSchedDet_dataList_dayOfWeek().toString());
                statusValList= getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvSchedDet_dataList_statusValue().toString());
                lastUpdateUserList= getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvSchedDet_dataList_lastUpdateUser().toString());


                listSize=dayOfWeekList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(dayOfWeekList, i, exp_dow) &&
                            isListElementTxtEqualExpected.test(statusValList, i, exp_statusVal) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, exp_lastUpdUsr)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getAdddetails_ProvSchedDet_pageBtn_next();//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getAdddetails_ProvSchedDet_pageErrMsg_noNextPage(); //get no next page error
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

            List<WebElement>   dayOfWeekList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvSchedDet_dataList_dayOfWeek().toString());
            List<WebElement>   statusValList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvSchedDet_dataList_statusValue().toString());
            List<WebElement>   lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getAdddetails_ProvSchedDet_dataList_lastUpdateUser().toString());


            int listSize=dayOfWeekList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actDow=getNthWebElementText.apply(dayOfWeekList, i),
                        actSV=getNthWebElementText.apply(statusValList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actDow) && ar[1].equals(actSV)
                            && ar[2].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getAdddetails_ProvSchedDet_pageBtn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAdddetails_ProvSchedDet_pageErrMsg_noNextPage() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetailsLocLang()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getLocationLanguages_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String exp_locLang=ar[0],exp_locLangSpkVal=ar[1],
                    exp_locLangWrtVal=ar[2],exp_lastUpdUsr=ar[3] ;

            int listSize;
            boolean searchRec=true;

            List<WebElement> locLangList;
            List<WebElement> locLangSpkValList;
            List<WebElement> locLangWrtValList ;
            List<WebElement> lastUpdateUserList ;//declare list of records according to flow


            WebElement setPageLimit100Btn = pageRepo.getAddDetailsLocLang_pageBtn_setLimit_100();//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {

                locLangList=getWebElementsByXpath.apply(pageRepo.getAddDetailsLocLang_dataList_LocationLanguage().toString());
                locLangSpkValList=getWebElementsByXpath.apply(pageRepo.getAddDetailsLocLang_dataList_LocationLanguageSpokenByValue().toString());
                locLangWrtValList=getWebElementsByXpath.apply(pageRepo.getAddDetailsLocLang_dataList_LocationLanguageWrittenByValue().toString());
                lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getAddDetailsLocLang_dataList_LastUpdateUser().toString());


                listSize=locLangList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(locLangList, i, exp_locLang) &&
                            isListElementTxtEqualExpected.test(locLangSpkValList, i, exp_locLangSpkVal) &&
                            isListElementTxtEqualExpected.test(locLangWrtValList, i, exp_locLangWrtVal) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, exp_lastUpdUsr)
                          )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getAddDetailsLocLang_pageBtn_next() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getAddDetailsLocLang_pageErrMsg_noNextPage(); //get no next page error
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

            List<WebElement>  locLangList=getWebElementsByXpath.apply(pageRepo.getAddDetailsLocLang_dataList_LocationLanguage().toString());
            List<WebElement> locLangSpkValList=getWebElementsByXpath.apply(pageRepo.getAddDetailsLocLang_dataList_LocationLanguageSpokenByValue().toString());
            List<WebElement> locLangWrtValList=getWebElementsByXpath.apply(pageRepo.getAddDetailsLocLang_dataList_LocationLanguageWrittenByValue().toString());
            List<WebElement> lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getAddDetailsLocLang_dataList_LastUpdateUser().toString());


            int listSize=locLangList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actLocLang=getNthWebElementText.apply(locLangList, i),
                        actLocLangSpkVal=getNthWebElementText.apply(locLangSpkValList, i),
                        actLocLangWrtVal=getNthWebElementText.apply(locLangWrtValList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actLocLang) && ar[1].equals(actLocLangSpkVal)
                            && ar[2].equals(actLocLangWrtVal) && ar[3].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getAddDetailsLocLang_pageBtn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAddDetailsLocLang_pageErrMsg_noNextPage() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAddDetailsL2HcpPracRel()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {
                WebElement noRecFoundMsg = pageRepo.getHcpPracticeRelationships_NoRecordFoundErrorMsg() ;
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String exp_ltk=ar[0],exp_name=ar[1],
                    exp_canReasCd=ar[2],exp_lastUpdUsr=ar[3] ;

            int listSize;
            boolean searchRec=true;

            List<WebElement> ltkList;
            List<WebElement> nameList;
            List<WebElement> cancReasonCdList ;
            List<WebElement> lastUpdateUserList ;//declare list of records according to flow


            WebElement setPageLimit100Btn = pageRepo.getSpAddressDetails_HCPPracRelLevel_setPageLimit_100_Btn();//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {

                ltkList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_ltk_List_xPath());
                nameList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_name_List_xPath());
                cancReasonCdList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_cancReasCd_List_xPath());
                lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_lastUpdateUser_List_xPath());


                listSize=ltkList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (ltkList.get(i).getText().equals(exp_ltk)
                            && nameList.get(i).getText().equals(exp_name)
                            && cancReasonCdList.get(i).getText().equals(exp_canReasCd)
                            && lastUpdateUserList.get(i).getText().equals(exp_lastUpdUsr)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getSpAddressDetails_HCPPracRelLevel_nextPage_Btn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_HCPPracRelLevel_noNextPage_errMsg(); //get no next page error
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

            List<WebElement> ltkList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_ltk_List_xPath());
            List<WebElement>  nameList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_name_List_xPath());
            List<WebElement>  cancReasonCdList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_cancReasCd_List_xPath());
            List<WebElement>  lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_lastUpdateUser_List_xPath());


            int listSize=ltkList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actLtk=getNthWebElementText.apply(ltkList, i),
                        actName=getNthWebElementText.apply(nameList, i),
                        actCanReasonCd=getNthWebElementText.apply(cancReasonCdList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actLtk) && ar[1].equals(actName)
                            && ar[2].equals(actCanReasonCd) && ar[3].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getSpAddressDetails_HCPPracRelLevel_nextPage_Btn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_HCPPracRelLevel_noNextPage_errMsg() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterAltOthIds()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getAlternateOtherIdentifiers_NoRecordFoundErrorMsg() ;
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }
        for(String[] ar :expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String exp_idTp=ar[0],exp_idVal=ar[1],
                    exp_canReas=ar[2],exp_lastUpdUsr=ar[3] ;

            int listSize;
            boolean searchRec=true;

            List<WebElement> idTpList;
            List<WebElement> idValList;
            List<WebElement> cancReasonList ;
            List<WebElement> lastUpdateUserList ;//declare list of records according to flow


            WebElement setPageLimit100Btn = pageRepo.getSpAlternateOtherIdentifiers_nextPage_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {

                idTpList=getWebElementsByXpath.apply(pageRepo.getAlternateOtherIdentifiers_idType_List_xPath());
                idValList=getWebElementsByXpath.apply(pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath());
                cancReasonList=getWebElementsByXpath.apply(pageRepo.getAlternateOtherIdentifiers_cancReason_List_xPath());
                lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getAlternateOtherIdentifiers_lastUpdateUser_List_xPath());


                listSize=idTpList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(idTpList, i, exp_idTp) &&
                            isListElementTxtEqualExpected.test(idValList, i, exp_idVal) &&
                            isListElementTxtEqualExpected.test(cancReasonList, i, exp_canReas) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, exp_lastUpdUsr)

                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getSpAlternateOtherIdentifiers_nextPage_Btn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpAlternateOtherIdentifiers_noNextPage_errMsg(); //get no next page error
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

            List<WebElement> idTpList=getWebElementsByXpath.apply(pageRepo.getAlternateOtherIdentifiers_idType_List_xPath());
            List<WebElement> idValList=getWebElementsByXpath.apply(pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath());
            List<WebElement> cancReasonList=getWebElementsByXpath.apply(pageRepo.getAlternateOtherIdentifiers_cancReason_List_xPath());
            List<WebElement> lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getAlternateOtherIdentifiers_lastUpdateUser_List_xPath());


            int listSize=idTpList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String actIdTp=getNthWebElementText.apply(idTpList, i),
                        actIdVal=getNthWebElementText.apply(idValList, i),
                        actcanReason=getNthWebElementText.apply(cancReasonList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(actIdTp) && ar[1].equals(actIdVal)
                            && ar[2].equals(actcanReason) && ar[3].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getSpAlternateOtherIdentifiers_nextPage_Btn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAlternateOtherIdentifiers_noNextPage_errMsg() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void verifyFilterDataHCOHCPAffilSection()
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        if (expectedRows.isEmpty()) {
            try {

                WebElement noRecFoundMsg = pageRepo.getHcoHcpAffiliations_NoRecordFoundErrorMsg();
                Assertions.assertTrue(noRecFoundMsg.isDisplayed(), "No Proper Message Appear for Empty Search");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }

        for(String[] ar :expectedRows)
        {
            //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]);
            String exphcpLtk=ar[0],exphcpMpin=ar[1],
                    exphcpPulseCode=ar[2],exphcpName=ar[3],
            expcancReason=ar[4],expectedLastUpdateUser=ar[5];

            int listSize;
            boolean searchRec=true;

            List<WebElement> hcpLtkList;
            List<WebElement> hcpMpinList;
            List<WebElement> hcpPulseCodeList ;
            List<WebElement> hcpNameList ;
            List<WebElement> cancReasonList ;
            List<WebElement> lastUpdateUserList ;//declare list of records according to flow


            WebElement setPageLimit100Btn = pageRepo.getSpHcoHcpAffil_nextPage_Btn() ;//get page limit 100 button
            waitUntilClickable(driver,setPageLimit100Btn,20);
            setPageLimit100Btn.click();
            WebElement nextPageBtn;
            while(searchRec)
            {

                hcpLtkList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_hcpLtk());
                hcpMpinList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_hcpMpin());
                hcpPulseCodeList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_hcpPulsCode());
                hcpNameList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_hcpName());
                cancReasonList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_cancReason());
                lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_lasUpUser());


                listSize=hcpLtkList.size();
                for (int i = 0; i < listSize ; i++)
                {
                    if (isListElementTxtEqualExpected.test(hcpLtkList, i, exphcpLtk) &&
                            isListElementTxtEqualExpected.test(hcpMpinList, i, exphcpMpin) &&
                            isListElementTxtEqualExpected.test(hcpPulseCodeList, i, exphcpPulseCode) &&
                            isListElementTxtEqualExpected.test(hcpNameList, i, exphcpName) &&
                            isListElementTxtEqualExpected.test(cancReasonList, i, expcancReason) &&
                            isListElementTxtEqualExpected.test(lastUpdateUserList, i, expectedLastUpdateUser)
                    )
                    {
                        //System.out.println("check 1 passed");
                        searchRec=false;
                        break;
                    }
                }
                if(searchRec) {

                    nextPageBtn = pageRepo.getSpHcoHcpAffil_nextPage_Btn() ;//get next page button
                    waitUntilClickable(driver,nextPageBtn,20);
                    nextPageBtn.click();
                    //goto next page;
                    try
                    {
                        WebElement noNextPageErrorMsg=pageRepo.getSpHcoHcpAffil_noNextPage_errMsg(); //get no next page error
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

            List<WebElement> hcpLtkList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_hcpLtk());
            List<WebElement>  hcpMpinList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_hcpMpin());
            List<WebElement>  hcpPulseCodeList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_hcpPulsCode());
            List<WebElement> hcpNameList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_hcpName());
            List<WebElement> cancReasonList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_cancReason());
            List<WebElement> lastUpdateUserList=getWebElementsByXpath.apply(pageRepo.getHCOHCPAffiliation_lasUpUser());


            int listSize=hcpLtkList.size();

            for (int i = 0; i < listSize ; i++)
            {
                String acthcpLtk=getNthWebElementText.apply(hcpLtkList, i),
                        acthcpMpin=getNthWebElementText.apply(hcpMpinList, i),
                        acthcpPulseCode=getNthWebElementText.apply(hcpPulseCodeList, i),
                        acthcpName=getNthWebElementText.apply(hcpNameList, i),
                        actcanReason=getNthWebElementText.apply(cancReasonList, i),
                        actLastUpdateUser=getNthWebElementText.apply(lastUpdateUserList, i);
                boolean matchFound=false;
                for(String[] ar :expectedRows)
                {
                    //System.out.println(ar[0]+" "+ar[1]+" "+ar[2]+" "+ar[3]);
                    if(ar[0].equals(acthcpLtk) && ar[1].equals(acthcpMpin) && ar[2].equals(acthcpPulseCode)
                    && ar[3].equals(acthcpName) && ar[4].equals(actcanReason) && ar[5].equals(actLastUpdateUser))
                    {
                        // System.out.println("check 2 passed");
                        matchFound=true;
                        break;
                    }
                }
                if(!matchFound)
                    Assertions.fail("Unexpected Record Appears after filter!");
            }


            WebElement nextPageBtn = pageRepo.getSpHcoHcpAffil_nextPage_Btn() ;//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpHcoHcpAffil_noNextPage_errMsg() ; //get no next page error
                waitUntilVisible(driver,noNextPageErrorMsg,20);
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    search=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear


        }
    }

    public static void enterFilterDataAcc(String accTp,String accDesc,String accSubTp,String srcSys,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getAccreditationTypeFilterInput().sendKeys(accTp);
        pageRepo.getAccreditationDescFilterInput().sendKeys(accDesc);
        pageRepo.getAccreditationSubDescFilterInput().sendKeys(accSubTp);
        pageRepo.getAccreditationSourceSystemFilterInput().sendKeys(srcSys);
        pageRepo.getAccreditationLastUpdateUserFilterInput().sendKeys(lastUpdateUser);
    }

    public static void enterFilterDataAddrDetails_cliaCerts
            (String cliaNum,String cliaLvlTpCd,String cliaLvlTpDesc,String cliaTermTp,String cliaTermTpDesc)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getAdddetails_CLIA_Cert_filterInput_CLIANum().sendKeys(cliaNum);
        pageRepo.getAdddetails_CLIA_Cert_filterInput_CLIATpCd().sendKeys(cliaLvlTpCd);
        pageRepo.getAdddetails_CLIA_Cert_filterInput_CLIALevelTpDesc().sendKeys(cliaLvlTpDesc);
        pageRepo.getAdddetails_CLIA_Cert_filterInput_CLIATermType().sendKeys(cliaTermTp);
        pageRepo.getAdddetails_CLIA_Cert_filterInput_CLIATermTypeDesc().sendKeys(cliaTermTpDesc);
    }

    public static void enterFilterDataAddrDetails_billingLoc
            (String addL1,String addL2,String city,String zip,String provStTp,String countryName,String pmdmaid,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getSpAddressDetails_billingLocations_filter_input_addrLine1().sendKeys(addL1);
        pageRepo.getSpAddressDetails_billingLocations_filter_input_addrLine2().sendKeys(addL2);
        pageRepo.getSpAddressDetails_billingLocations_filter_input_city().sendKeys(city);
        pageRepo.getSpAddressDetails_billingLocations_filter_input_zipCd().sendKeys(zip);
        pageRepo.getSpAddressDetails_billingLocations_filter_input_provStateTp().sendKeys(provStTp);
        pageRepo.getSpAddressDetails_billingLocations_filter_input_countryName().sendKeys(countryName);
        pageRepo.getSpAddressDetails_billingLocations_filter_input_pmdmmaid().sendKeys(pmdmaid);
        pageRepo.getSpAddressDetails_billingLocations_filter_input_lastUpdateUser().sendKeys(lastUpdUser);
    }

    public static void enterFilterDataAddrDetails_billingLocContDetails
     (String contMethUsgVal,String prefContMethInd,String srcSysTp,String cont,String contMethVal,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getSpAddressDetails_billingLocations_contactDetails_input_ContactMethodUsageValue().sendKeys(contMethUsgVal);
        pageRepo.getSpAddressDetails_billingLocations_contactDetails_input_PreferredContactMethodIndicator().sendKeys(prefContMethInd);
        pageRepo.getSpAddressDetails_billingLocations_contactDetails_input_SourceSystem().sendKeys(srcSysTp);
        pageRepo.getSpAddressDetails_billingLocations_contactDetails_input_Contact().sendKeys(cont);
        pageRepo.getSpAddressDetails_billingLocations_contactDetails_input_ContactMethodValue().sendKeys(contMethVal);
        pageRepo.getSpAddressDetails_billingLocations_contactDetails_input_LastUpdateUser().sendKeys(lastUpdUser);
    }

    public static void enterFilterDataAddrDetails_contDetails
            (String contMethUsgVal,String primInd,String adSysTp,String cont,String contMethVal,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getSpAddressDetails_contactDetails_filter_input_contactMethodUsageValue().sendKeys(contMethUsgVal);
        pageRepo.getSpAddressDetails_contactDetails_filter_input_primaryIndicator().sendKeys(primInd);
        pageRepo.getSpAddressDetails_contactDetails_filter_input_adminSysTp().sendKeys(adSysTp);
        pageRepo.getSpAddressDetails_contactDetails_filter_input_contact().sendKeys(cont);
        pageRepo.getSpAddressDetails_contactDetails_filter_input_contactMethodValue().sendKeys(contMethVal);
        pageRepo.getSpAddressDetails_contactDetails_filter_input_lastUpdateUser().sendKeys(lastUpdUser);
    }

    public static void enterFilterDataAddrDetails_provLim(String begAge,String endAge,String gen,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getAdddetails_ProvLim_filterInput_beginAge().sendKeys(begAge);
        pageRepo.getAdddetails_ProvLim_filterInput_endAge().sendKeys(endAge);
        pageRepo.getAdddetails_ProvLim_filterInput_gender().sendKeys(gen);
        pageRepo.getAdddetails_ProvLim_filterInput_lastUpdateUser().sendKeys(lastUpdateUser);
    }

    public static void enterFilterDataAddrDetails_provSched(String dayOfWeek,String statusVal,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getAdddetails_ProvSchedDet_filterInput_dayOfWeek().sendKeys(dayOfWeek);
        pageRepo.getAdddetails_ProvSchedDet_filterInput_statusValue().sendKeys(statusVal);
        pageRepo.getAdddetails_ProvSchedDet_filterInput_lastUpdateUser().sendKeys(lastUpdateUser);
    }

    public static void enterFilterDataAddrDetails_LocLang(String locLang,String locLangSpokenVal,String locLangWrittenVal,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getAddDetailsLocLang_filterInput_LocationLanguage().sendKeys(locLang);
        pageRepo.getAddDetailsLocLang_filterInput_LocationLanguageSpokenByValue().sendKeys(locLangSpokenVal);
        pageRepo.getAddDetailsLocLang_filterInput_LocationLanguageWrittenByValue().sendKeys(locLangWrittenVal);
        pageRepo.getAddDetailsLocLang_filterInput_LastUpdateUser().sendKeys(lastUpdateUser);
    }

    public static void enterFilterDataAddrDetailsL2_HcpPracRel(String ltk,String name,String cancReasonCd,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_filterInput_Ltk().sendKeys(ltk);
        pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_filterInput_Name().sendKeys(name);
        pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_filterInput_canResCd().sendKeys(cancReasonCd);
        pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_filterInput_lastUpdateUser().sendKeys(lastUpdateUser);
    }

    public static void enterFilterDataHcpPracRelAltId(String idTp,String idVal,String effDt,String canDt,String cancRes)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getHcoSp_AddressDetails_AltIds_Level_filter_Input_idVal().sendKeys(idVal);
        pageRepo.getHcoSp_AddressDetails_AltIds_Level_filter_Input_idTp().sendKeys(idTp);
        pageRepo.getHcoSp_AddressDetails_AltIds_Level_filter_Input_effDt().sendKeys(effDt);
        pageRepo.getHcoSp_AddressDetails_AltIds_Level_filter_Input_canDt().sendKeys(canDt);
        pageRepo.getHcoSp_AddressDetails_AltIds_Level_filter_Input_canRes().sendKeys(cancRes);
    }

    public static void enterFilterDataAltOthId(String idTp,String idVal,String cancReason,String lastUpdateUser)

    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getSpAltOthIds_filterInput_IdentifierType().sendKeys(idTp);
        pageRepo.getSpAltOthIds_filterInput_IdentifierValue().sendKeys(idVal);
        pageRepo.getSpAltOthIds_filterInput_CancelReasonCode().sendKeys(cancReason);
        pageRepo.getSpAltOthIds_filterInput_LastUpdateUser().sendKeys(lastUpdateUser);
    }

    public static void enterFilterDataAddDetailsL2NiceIds
            (String grpId,String facId,String grpTp,String grpName,
     String facName,String cancReason,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getSpAddDetails_NiceIdentifiers_filterInput_grpId().sendKeys(grpId);
        pageRepo.getSpAddDetails_NiceIdentifiers_filterInput_facId().sendKeys(facId);
        pageRepo.getSpAddDetails_NiceIdentifiers_filterInput_grpTp().sendKeys(grpTp);
        pageRepo.getSpAddDetails_NiceIdentifiers_filterInput_grpName().sendKeys(grpName);
        pageRepo.getSpAddDetails_NiceIdentifiers_filterInput_facName().sendKeys(facName);
        pageRepo.getSpAddDetails_NiceIdentifiers_filterInput_cancRes().sendKeys(cancReason);
        pageRepo.getSpAddDetails_NiceIdentifiers_filterInput_lastUpdateUser().sendKeys(lastUpdateUser);
    }

    public static void enterFilterDataAddressDetailsL1(String addressUsageType,String primaryIndicator,
        String addressLineOne,String addressLineTwo,String city,String zipPostalCode,
        String provinceStateType,String countryName,String handicapAccessibleIndicator,
        String siteSurveyScore,String AddressStdStatus,String PMDMAID)
    {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        pageRepo.getSpAddressDetailsL1_filterInput_AddressUsageType().sendKeys(addressUsageType);
        pageRepo.getSpAddressDetailsL1_filterInput_PreferredIndicator().sendKeys(primaryIndicator);
        pageRepo.getSpAddressDetailsL1_filterInput_AddressLineOne().sendKeys(addressLineOne);
        pageRepo.getSpAddressDetailsL1_filterInput_AddressLineTwo().sendKeys(addressLineTwo);
        pageRepo.getSpAddressDetailsL1_filterInput_City().sendKeys(city);
        pageRepo.getSpAddressDetailsL1_filterInput_ZipPostalCode().sendKeys(zipPostalCode);
        pageRepo.getSpAddressDetailsL1_filterInput_ProvinceStateType().sendKeys(provinceStateType);
        pageRepo.getSpAddressDetailsL1_filterInput_CountryName().sendKeys(countryName);
        pageRepo.getSpAddressDetailsL1_filterInput_HandicapAccessibleIndicator().sendKeys(handicapAccessibleIndicator);
        pageRepo.getSpAddressDetailsL1_filterInput_SiteSurveyScoreAmount().sendKeys(siteSurveyScore);
        pageRepo.getSpAddressDetailsL1_filterInput_AddressStdStatus().sendKeys(AddressStdStatus);
        pageRepo.getSpAddressDetailsL1_filterInput_PMDMAID().sendKeys(PMDMAID);
    }

    public static void setFilterDataAddressDetailsL1(String addressUsageType,String primaryIndicator,
        String addressLineOne,String addressLineTwo,String city,String zipPostalCode,String provinceStateType,
        String countryName,String handicapAccessibleIndicator,String siteSurveyScore,String addressStdStatus,
                                                     String PMDMAID)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> addressUsageTypeList;
        List<WebElement> primaryIndicatorList;
        List<WebElement> addressLineOneList ;
        List<WebElement> addressLineTwoList ;
        List<WebElement> cityList ;
        List<WebElement> zipPostalCodeList ;
        List<WebElement> provinceStateTypeList;
        List<WebElement> countryNameList;
        List<WebElement> handicapAccessibleIndicatorList ;
        List<WebElement> siteSurveyScoreList ;
        List<WebElement> AddressStdStatusList ;
        List<WebElement> PMDMAIDList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            addressUsageTypeList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_AddressUsageType_List_xPath() ));
            primaryIndicatorList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_primaryIndicator_List_xPath() ));
            addressLineOneList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_AddressLineOne_List_xPath() ));
            addressLineTwoList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_AddressLineTwo_List_xPath() ));
            cityList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_City_List_xPath() ));
            zipPostalCodeList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_postalZip_List_xPath() ));
            provinceStateTypeList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_proviceStateType_List_xPath() ));
            countryNameList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_CountryName_List_xPath() ));
            handicapAccessibleIndicatorList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_handicapAccessInd_List_xPath() ));
            siteSurveyScoreList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_SiteSurveyScore_List_xPath() ));
            AddressStdStatusList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_AddressStdStatus_List_xPath() ));
            PMDMAIDList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_pmdmMaid_List_xPath() ));

            listSize=addressUsageTypeList.size();
            for (int i = 0; i < listSize ; i++)
            {

                if (
                        isListElementTxtContainsExpectedOrBlank.test(addressUsageTypeList,i,addressUsageType) &&
                                isListElementTxtContainsExpectedOrBlank.test(primaryIndicatorList,i,primaryIndicator) &&
                                isListElementTxtContainsExpectedOrBlank.test(addressLineOneList,i,addressLineOne) &&
                                isListElementTxtContainsExpectedOrBlank.test(addressLineTwoList,i,addressLineTwo) &&
                                isListElementTxtContainsExpectedOrBlank.test(cityList,i,city) &&
                                isListElementTxtContainsExpectedOrBlank.test(zipPostalCodeList,i,zipPostalCode) &&
                                isListElementTxtContainsExpectedOrBlank.test(provinceStateTypeList,i,provinceStateType) &&
                                isListElementTxtContainsExpectedOrBlank.test(countryNameList,i,countryName) &&
                                isListElementTxtContainsExpectedOrBlank.test(handicapAccessibleIndicatorList,i,handicapAccessibleIndicator) &&
                                isListElementTxtContainsExpectedOrBlank.test(siteSurveyScoreList,i,siteSurveyScore) &&
                                isListElementTxtContainsExpectedOrBlank.test(AddressStdStatusList,i,addressStdStatus) &&
                                isListElementTxtContainsExpectedOrBlank.test(PMDMAIDList,i,PMDMAID)
                        )
                {
                    String[] s ={
                            addressUsageTypeList.get(i).getText(),
                    primaryIndicatorList.get(i).getText(),
                        addressLineOneList.get(i).getText(),
                        addressLineTwoList.get(i).getText(),
                        cityList.get(i).getText(),
                        zipPostalCodeList.get(i).getText(),
                        provinceStateTypeList.get(i).getText(),
                        countryNameList.get(i).getText(),
                        handicapAccessibleIndicatorList.get(i).getText(),
                        siteSurveyScoreList.get(i).getText(),
                        AddressStdStatusList.get(i).getText(),
                        PMDMAIDList.get(i).getText()
                    };
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpAddressDetailsL1_nextPage_Btn();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetailsL1_noNextPage_errMsg() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void setFilterDataAccreditation(String accTp,String accDesc,String accSubTp,String srcSys ,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> accTpList;
        List<WebElement> accDescList;
        List<WebElement> accSubTpList;
        List<WebElement> srcSysList ;
        List<WebElement> lastUpdateUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            accTpList=driver.findElements(By.xpath(pageRepo.getHcoSp_Accreditation_AccreditationType_List_xPath() ));
            accDescList=driver.findElements(By.xpath(pageRepo.getHcoSp_Accreditation_AccreditationDesc_List_xPath() ));
            accSubTpList=driver.findElements(By.xpath(pageRepo.getHcoSp_Accreditation_AccreditationSubType_List_xPath() ));
            srcSysList=driver.findElements(By.xpath(pageRepo.getHcoSp_Accreditation_sourceSystem_List_xPath()));
            lastUpdateUserList=driver.findElements(By.xpath(pageRepo.getHcoSp_Accreditation_LastUpdateUser_List_xPath() ));

            listSize=accTpList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(accTpList,i,accTp) &&
                                isListElementTxtContainsExpectedOrBlank.test(accDescList,i,accDesc) &&
                                isListElementTxtContainsExpectedOrBlank.test(accSubTpList,i,accSubTp) &&
                                isListElementTxtContainsExpectedOrBlank.test(srcSysList,i,srcSys) &&
                                isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                )
                {
                    String[] s ={accTpList.get(i).getText(),
                            accDescList.get(i).getText(),
                            accSubTpList.get(i).getText(),
                            srcSysList.get(i).getText(),
                            lastUpdateUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpAccreditation_nextPage_Btn();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAccreditation_noNextPage_errMsg() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }
    }

    public static void setFilterDataAddDetailsL2NiceId(String grpId,String facId,String grpTp,String grpName,String facName,String cancRes,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> grpIdList;
        List<WebElement> facIdList;
        List<WebElement> grpTpList;
        List<WebElement> grpNameList;
        List<WebElement> facNameList;
        List<WebElement> cancResList ;
        List<WebElement> lastUpdateUserList ;

        WebElement nextPageBtn;
        while(searchRec)
        {
            grpIdList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_groupId_List_xPath() ));
            facIdList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facId_List_xPath() ));
            grpTpList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_grpTp_List_xPath() ));
            grpNameList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_grpName_List_xPath() ));
            facNameList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_facName_List_xPath() ));
            cancResList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_canRes_List_xPath() ));
            lastUpdateUserList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_NiceIdLevel_lastUpdUsr_List_xPath() ));

            listSize=grpIdList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(grpIdList,i,grpId) &&
                                isListElementTxtContainsExpectedOrBlank.test(facIdList,i,facId) &&
                                isListElementTxtContainsExpectedOrBlank.test(grpTpList,i,grpTp) &&
                                isListElementTxtContainsExpectedOrBlank.test(grpNameList,i,grpName) &&
                                isListElementTxtContainsExpectedOrBlank.test(facNameList,i,facName) &&
                                isListElementTxtContainsExpectedOrBlank.test(cancResList,i,cancRes) &&
                                isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                )
                {
                    String[] s ={grpIdList.get(i).getText(),
                            facIdList.get(i).getText(),
                            grpTpList.get(i).getText(),
                            grpNameList.get(i).getText(),
                            facNameList.get(i).getText(),
                            cancResList.get(i).getText(),
                            lastUpdateUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpAddressDetails_NiceIdLevel_nextPage_Btn();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_NiceIdLevel_noNextPage_errMsg() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void setFilterDatahcpPracRel_AltIds(String idVal,String idTp,String effDt,String canDt,String cancReasonCd)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> idValList;
        List<WebElement> idTpList;
        List<WebElement> effDtList;
        List<WebElement> canDtList;
        List<WebElement> cancReasonCdList ;

        WebElement nextPageBtn;
        while(searchRec)
        {
            idValList=pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_idVal() ;
            idTpList=pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_idTp() ;
            effDtList=pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_effDt() ;
            canDtList=pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_canDt() ;
            cancReasonCdList=pageRepo.getHcoSp_AddressDetails_AltIds_Level_tableDataList_canRes();

            listSize=idValList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(idValList,i,idVal) &&
                                isListElementTxtContainsExpectedOrBlank.test(idTpList,i,idTp) &&
                                isListElementTxtContainsExpectedOrBlank.test(effDtList,i,effDt) &&
                                isListElementTxtContainsExpectedOrBlank.test(canDtList,i,canDt) &&
                                isListElementTxtContainsExpectedOrBlank.test(cancReasonCdList,i,cancReasonCd)
                       )
                {
                    String[] s ={idValList.get(i).getText(),
                            idTpList.get(i).getText(),
                            effDtList.get(i).getText(),
                            canDtList.get(i).getText(),
                            cancReasonCdList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_nextPage();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_errorMsg_NoNextPage() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }
    }

    public static void setFilterDataAddressDetails_provSched(String dayOfWeek,String statusVal,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> dayOfWeekList;
        List<WebElement> statusValList;
        List<WebElement> lastUpdateUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            dayOfWeekList=pageRepo.getAdddetails_ProvSchedDet_dataList_dayOfWeek() ;
            statusValList=pageRepo.getAdddetails_ProvSchedDet_dataList_statusValue() ;
            lastUpdateUserList=pageRepo.getAdddetails_ProvSchedDet_dataList_lastUpdateUser();

            listSize=dayOfWeekList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(dayOfWeekList,i,dayOfWeek) &&
                                isListElementTxtContainsExpectedOrBlank.test(statusValList,i,statusVal) &&
                                isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdUser)
                     )
                {
                    String[] s ={dayOfWeekList.get(i).getText(),
                            statusValList.get(i).getText(),
                            lastUpdateUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getAdddetails_ProvSchedDet_pageBtn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAdddetails_ProvSchedDet_pageErrMsg_noNextPage() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }
    }

    public static void setFilterDataAddressDetailsBilLocContDet
            (String contMethUsgVal,String prefContMethInd,String srcSysTp,String cont,String contMethVal,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> contMethUsgValList;
        List<WebElement> prefContMethIndList;
        List<WebElement> srcSysTpList ;
        List<WebElement> contList ;
        List<WebElement> contMethValList ;
        List<WebElement> lastUpdUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            contMethUsgValList=pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_ContactMethodUsageValue() ;
            prefContMethIndList=pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_PreferredContactMethodIndicator() ;
            srcSysTpList=pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_SourceSystem() ;
            contList=pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_Contact() ;
            contMethValList=pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_ContactMethodValue() ;
            lastUpdUserList=pageRepo.getSpAddressDetails_billingLocations_contactDetails_dataList_LastUpdateUser() ;

            listSize=contMethUsgValList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(contMethUsgValList,i,contMethUsgVal) &&
                                isListElementTxtContainsExpectedOrBlank.test(prefContMethIndList,i,prefContMethInd) &&
                                isListElementTxtContainsExpectedOrBlank.test(srcSysTpList,i,srcSysTp) &&
                                isListElementTxtContainsExpectedOrBlank.test(contList,i,cont) &&
                                isListElementTxtContainsExpectedOrBlank.test(contMethValList,i,contMethVal) &&
                                isListElementTxtContainsExpectedOrBlank.test(lastUpdUserList,i,lastUpdUser)
                )
                {
                    String[] s ={contMethUsgValList.get(i).getText(),
                            prefContMethIndList.get(i).getText(),
                            srcSysTpList.get(i).getText(),
                            contList.get(i).getText(),
                            contMethValList.get(i).getText(),
                            lastUpdUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_btn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=
                        pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_errMsg_noNextpage() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void setFilterDataAddressDetails_billingLoc
            (String addL1,String addL2,String city,String zip,String provStTp,String countryName,String pmdmaid,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> addL1List;
        List<WebElement> addL2List;
        List<WebElement> cityList ;
        List<WebElement> zipList ;
        List<WebElement> provStTpList ;
        List<WebElement> countryNameList ;
        List<WebElement> pmdmaidList ;
        List<WebElement> lastUpdUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            addL1List=pageRepo.getSpAddressDetails_billingLocations_List_addrLine1() ;
            addL2List=pageRepo.getSpAddressDetails_billingLocations_List_addrLine2() ;
            cityList=pageRepo.getSpAddressDetails_billingLocations_List_city() ;
            zipList=pageRepo.getSpAddressDetails_billingLocations_List_postalZip() ;
            provStTpList=pageRepo.getSpAddressDetails_billingLocations_List_provinceStateType() ;
            countryNameList=pageRepo.getSpAddressDetails_billingLocations_List_countryName() ;
            pmdmaidList=pageRepo.getSpAddressDetails_billingLocations_List_pmdmmaid() ;
            lastUpdUserList=pageRepo.getSpAddressDetails_billingLocations_List_lastUpdateUser() ;

            listSize=addL1List.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(addL1List,i,addL1) &&
                                isListElementTxtContainsExpectedOrBlank.test(addL2List,i,addL2) &&
                                isListElementTxtContainsExpectedOrBlank.test(cityList,i,city) &&
                                isListElementTxtContainsExpectedOrBlank.test(zipList,i,zip) &&
                                isListElementTxtContainsExpectedOrBlank.test(provStTpList,i,provStTp) &&
                                isListElementTxtContainsExpectedOrBlank.test(countryNameList,i,countryName) &&
                                isListElementTxtContainsExpectedOrBlank.test(pmdmaidList,i,pmdmaid) &&
                                isListElementTxtContainsExpectedOrBlank.test(lastUpdUserList,i,lastUpdUser)
                )
                {
                    String[] s ={addL1List.get(i).getText(),
                            addL2List.get(i).getText(),
                            cityList.get(i).getText(),
                            zipList.get(i).getText(),
                            provStTpList.get(i).getText(),
                            countryNameList.get(i).getText(),
                            pmdmaidList.get(i).getText(),
                            lastUpdUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpAddressDetails_billingLocations_pagination_Btn_Next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_billingLocations_pagination_errMsg_noNextPage() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }


    public static void setFilterDataAddressDetailsContDet
    (String contMethUsgVal,String primInd,String adSysTp,String cont,String contMethVal,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> contMethUsgValList;
        List<WebElement> primIndList;
        List<WebElement> adSysTpList ;
        List<WebElement> contList ;
        List<WebElement> contMethValList ;
        List<WebElement> lastUpdUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            contMethUsgValList=pageRepo.getSpAddressDetails_contactDetails_dataList_contactMethodUsageValue() ;
            primIndList=pageRepo.getSpAddressDetails_contactDetails_dataList_primaryIndicator() ;
            adSysTpList=pageRepo.getSpAddressDetails_contactDetails_dataList_adminSysTp() ;
            contList=pageRepo.getSpAddressDetails_contactDetails_dataList_contact() ;
            contMethValList=pageRepo.getSpAddressDetails_contactDetails_dataList_contactMethodValue() ;
            lastUpdUserList=pageRepo.getSpAddressDetails_contactDetails_dataList_lastUpdateUser() ;

            listSize=contMethUsgValList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (

                        isListElementTxtContainsExpectedOrBlank.test(contMethUsgValList,i,contMethUsgVal) &&
                                isListElementTxtContainsExpectedOrBlank.test(primIndList,i,primInd) &&
                                isListElementTxtContainsExpectedOrBlank.test(adSysTpList,i,adSysTp) &&
                                isListElementTxtContainsExpectedOrBlank.test(contList,i,cont) &&
                                isListElementTxtContainsExpectedOrBlank.test(contMethValList,i,contMethVal) &&
                                isListElementTxtContainsExpectedOrBlank.test(lastUpdUserList,i,lastUpdUser)
                )
                {
                    String[] s ={contMethUsgValList.get(i).getText(),
                            primIndList.get(i).getText(),
                            adSysTpList.get(i).getText(),
                            contList.get(i).getText(),
                            contMethValList.get(i).getText(),
                            lastUpdUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpAddressDetails_contactDetails_pagination_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_contactDetails_pagination_errorMsg_NoNextPage() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }


    public static void setFilterDataAddressDetailsCliaCerts
            (String cliaNum,String cliaLvlTpCd,String cliaLvlTpDesc,String cliaTermTp,String cliaTermTpDesc)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> cliaNumList;
        List<WebElement> cliaLvlTpCdList;
        List<WebElement> cliaLvlTpDescList ;
        List<WebElement> cliaTermTpList ;
        List<WebElement> cliaTermTpDescList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            cliaNumList=pageRepo.getAdddetails_CLIA_Cert_dataList_CLIANum() ;
            cliaLvlTpCdList=pageRepo.getAdddetails_CLIA_Cert_dataList_CLIALvlTpCd() ;
            cliaLvlTpDescList=pageRepo.getAdddetails_CLIA_Cert_dataList_CLIALevelTpDesc() ;
            cliaTermTpList=pageRepo.getAdddetails_CLIA_Cert_dataList_CLIATermType() ;
            cliaTermTpDescList=pageRepo.getAdddetails_CLIA_Cert_dataList_CLIATermTypeDesc() ;

            listSize=cliaNumList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(cliaNumList,i,cliaNum) &&
                                isListElementTxtContainsExpectedOrBlank.test(cliaLvlTpCdList,i,cliaLvlTpCd) &&
                                isListElementTxtContainsExpectedOrBlank.test(cliaLvlTpDescList,i,cliaLvlTpDesc) &&
                                isListElementTxtContainsExpectedOrBlank.test(cliaTermTpList,i,cliaTermTp) &&
                                isListElementTxtContainsExpectedOrBlank.test(cliaTermTpDescList,i,cliaTermTpDesc)
                )
                {
                    String[] s ={cliaNumList.get(i).getText(),
                            cliaLvlTpCdList.get(i).getText(),
                            cliaLvlTpDescList.get(i).getText(),
                            cliaTermTpList.get(i).getText(),
                            cliaTermTpDescList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getAdddetails_CLIA_Cert_pageBtn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAdddetails_CLIA_Cert_pageErrMsg_noNextPage() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void setFilterDataAddressDetailsProvLim(String begage,String endAge,String gen,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> begageList;
        List<WebElement> endAgeList;
        List<WebElement> genList ;
        List<WebElement> lastUpdateUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            begageList=pageRepo.getAdddetails_ProvLim_dataList_patientBeginAge() ;
            endAgeList=pageRepo.getAdddetails_ProvLim_dataList_patientEndAge() ;
            genList=pageRepo.getAdddetails_ProvLim_dataList_gender() ;
            lastUpdateUserList=pageRepo.getAdddetails_ProvLim_dataList_lastUpdateUser() ;

            listSize=begageList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(begageList,i,begage) &&
                                isListElementTxtContainsExpectedOrBlank.test(endAgeList,i,endAge) &&
                                isListElementTxtContainsExpectedOrBlank.test(genList,i,gen) &&
                                isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdUser)
                       )
                {
                    String[] s ={begageList.get(i).getText(),
                            endAgeList.get(i).getText(),
                            genList.get(i).getText(),
                            lastUpdateUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getAdddetails_ProvLim_pageBtn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAdddetails_ProvLim_pageErrMsg_noNextPage() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void  setFilterDataAddressDetailsLocLang(String locLang,String locLangSpokenVal,String locLangWrittenVal,String lastUpdUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> locLangList;
        List<WebElement> locLangSpokenValList;
        List<WebElement> locLangWrittenValList ;
        List<WebElement> lastUpdateUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            locLangList=pageRepo.getAddDetailsLocLang_dataList_LocationLanguage() ;
            locLangSpokenValList=pageRepo.getAddDetailsLocLang_dataList_LocationLanguageSpokenByValue() ;
            locLangWrittenValList=pageRepo.getAddDetailsLocLang_dataList_LocationLanguageWrittenByValue() ;
            lastUpdateUserList=pageRepo.getAddDetailsLocLang_dataList_LastUpdateUser() ;

            listSize=locLangList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (
                        isListElementTxtContainsExpectedOrBlank.test(locLangList,i,locLang) &&
                                isListElementTxtContainsExpectedOrBlank.test(locLangSpokenValList,i,locLangSpokenVal) &&
                                isListElementTxtContainsExpectedOrBlank.test(locLangWrittenValList,i,locLangWrittenVal) &&
                                isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdUser))

                {
                    String[] s ={locLangList.get(i).getText(),
                            locLangSpokenValList.get(i).getText(),
                            locLangWrittenValList.get(i).getText(),
                            lastUpdateUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getAddDetailsLocLang_pageBtn_next();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getAddDetailsLocLang_pageErrMsg_noNextPage() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void setFilterDataAddDetailsHcpPracRel(String ltk,String name,String cancReasonCd,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> ltkList;
        List<WebElement> nameList;
        List<WebElement> cancReasonCdList ;
        List<WebElement> lastUpdateUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            ltkList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_ltk_List_xPath() ));
            nameList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_name_List_xPath() ));
            cancReasonCdList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_cancReasCd_List_xPath() ));
            lastUpdateUserList=driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_lastUpdateUser_List_xPath() ));

            listSize=ltkList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (isListElementTxtContainsExpectedOrBlank.test(ltkList,i,ltk) &&
                        isListElementTxtContainsExpectedOrBlank.test(nameList,i,name) &&
                        isListElementTxtContainsExpectedOrBlank.test(cancReasonCdList,i,cancReasonCd) &&
                        isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                )
                {
                    String[] s ={ltkList.get(i).getText(),
                            nameList.get(i).getText(),
                            cancReasonCdList.get(i).getText(),
                            lastUpdateUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpAddressDetails_HCPPracRelLevel_nextPage_Btn();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetails_HCPPracRelLevel_noNextPage_errMsg() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void setFilterDataAltOthIds(String idTp,String idVal,String cancReason,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> idTpList;
        List<WebElement> idValList;
        List<WebElement> cancReasonList ;
        List<WebElement> lastUpdateUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            idTpList=driver.findElements(By.xpath(pageRepo.getAlternateOtherIdentifiers_idType_List_xPath() ));
            idValList=driver.findElements(By.xpath(pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath() ));
           cancReasonList=driver.findElements(By.xpath(pageRepo.getAlternateOtherIdentifiers_cancReason_List_xPath() ));
            lastUpdateUserList=driver.findElements(By.xpath(pageRepo.getAlternateOtherIdentifiers_lastUpdateUser_List_xPath() ));

            listSize=idTpList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (isListElementTxtContainsExpectedOrBlank.test(idTpList,i,idTp) &&
                        isListElementTxtContainsExpectedOrBlank.test(idValList,i,idVal) &&
                        isListElementTxtContainsExpectedOrBlank.test(cancReasonList,i,cancReason) &&
                        isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                     )
                {
                    String[] s ={idTpList.get(i).getText(),
                            idValList.get(i).getText(),
                            cancReasonList.get(i).getText(),
                            lastUpdateUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpAlternateOtherIdentifiers_nextPage_Btn();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpAlternateOtherIdentifiers_noNextPage_errMsg() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void setFilterDataHCOHCPAffilSection(String hcpLtk,String hcpMpin,String hcpPulseCode,String hcpName,String cancReason,String lastUpdateUser)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        int listSize;
        boolean searchRec=true;

        List<WebElement> hcpLtkList;
        List<WebElement> hcpMpinList;
        List<WebElement> hcpPulseCodeList ;
        List<WebElement> hcpNameList ;
        List<WebElement> cancReasonList ;
        List<WebElement> lastUpdateUserList ;


        WebElement nextPageBtn;
        while(searchRec)
        {
            hcpLtkList=driver.findElements(By.xpath(pageRepo.getHCOHCPAffiliation_hcpLtk()));
            hcpMpinList=driver.findElements(By.xpath(pageRepo.getHCOHCPAffiliation_hcpMpin()));
            hcpPulseCodeList=driver.findElements(By.xpath(pageRepo.getHCOHCPAffiliation_hcpPulsCode()));
            hcpNameList=driver.findElements(By.xpath(pageRepo.getHCOHCPAffiliation_hcpName()));
            cancReasonList=driver.findElements(By.xpath(pageRepo.getHCOHCPAffiliation_cancReason()));
            lastUpdateUserList=driver.findElements(By.xpath(pageRepo.getHCOHCPAffiliation_lasUpUser()));

            listSize=hcpLtkList.size();
            for (int i = 0; i < listSize ; i++)
            {
                if (isListElementTxtContainsExpectedOrBlank.test(hcpLtkList,i,hcpLtk) &&
                        isListElementTxtContainsExpectedOrBlank.test(hcpMpinList,i,hcpMpin) &&
                        isListElementTxtContainsExpectedOrBlank.test(hcpPulseCodeList,i,hcpPulseCode) &&
                        isListElementTxtContainsExpectedOrBlank.test(hcpNameList,i,hcpName) &&
                        isListElementTxtContainsExpectedOrBlank.test(cancReasonList,i,cancReason) &&
                        isListElementTxtContainsExpectedOrBlank.test(lastUpdateUserList,i,lastUpdateUser)
                )
                {
                    String[] s ={hcpLtkList.get(i).getText(),
                            hcpMpinList.get(i).getText(),
                            hcpPulseCodeList.get(i).getText(),
                            hcpNameList.get(i).getText(),
                            cancReasonList.get(i).getText(),
                            lastUpdateUserList.get(i).getText()};
                    expectedRows.add(s);
                }
            }
            nextPageBtn = pageRepo.getSpHcoHcpAffil_nextPage_Btn();//get next page button
            waitUntilClickable(driver,nextPageBtn,20);
            nextPageBtn.click();
            //goto next page;
            try
            {
                WebElement noNextPageErrorMsg=pageRepo.getSpHcoHcpAffil_noNextPage_errMsg() ; //get no next page error
                if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                    searchRec=false;
            }
            catch (NoSuchElementException e) {
                TakeUIScreenshot.capture(driver);
            }//handeling NoSuchElement Exception if error msg doesnt appear
        }


    }

    public static void clickBtnAccreditation(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getAccreditationShowFilters();
            case "Apply Filters" -> pageRepo.getAccreditationApplyFilters();
            case "Clear Filters" -> pageRepo.getAccreditationClearFilters();
            case "Hide Filters" -> pageRepo.getAccreditationHideFilters();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsBillLocContDet(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getSpAddressDetails_billingLocations_contactDetails_Btn_showFilter();
            case "Apply Filters" -> pageRepo.getSpAddressDetails_billingLocations_contactDetails_Btn_applyFilter();
            case "Clear Filters" -> pageRepo.getSpAddressDetails_billingLocations_contactDetails_Btn_clearFilter();
            case "Hide Filters" -> pageRepo.getSpAddressDetails_billingLocations_contactDetails_Btn_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsBillLoc(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getSpAddressDetails_billingLocations_filtrBtn_showFilter();
            case "Apply Filters" -> pageRepo.getSpAddressDetails_billingLocations_filtrBtn_applyFilter();
            case "Clear Filters" -> pageRepo.getSpAddressDetails_billingLocations_filtrBtn_clearFilter();
            case "Hide Filters" -> pageRepo.getSpAddressDetails_billingLocations_filtrBtn_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsContDet(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getSpAddressDetails_contactDetails_filter_Btn_showFilter();
            case "Apply Filters" -> pageRepo.getSpAddressDetails_contactDetails_filter_Btn_applyFilter();
            case "Clear Filters" -> pageRepo.getSpAddressDetails_contactDetails_filter_Btn_clearFilter();
            case "Hide Filters" -> pageRepo.getSpAddressDetails_contactDetails_filter_Btn_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsCliaCerts(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getAdddetails_CLIA_Cert_filterBtn_show();
            case "Apply Filters" -> pageRepo.getAdddetails_CLIA_Cert_filterBtn_apply();
            case "Clear Filters" -> pageRepo.getAdddetails_CLIA_Cert_filterBtn_clear();
            case "Hide Filters" -> pageRepo.getAdddetails_CLIA_Cert_filterBtn_hide();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsProcLim(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getAdddetails_ProvLim_filterBtn_show();
            case "Apply Filters" -> pageRepo.getAdddetails_ProvLim_filterBtn_apply();
            case "Clear Filters" -> pageRepo.getAdddetails_ProvLim_filterBtn_clear();
            case "Hide Filters" -> pageRepo.getAdddetails_ProvLim_filterBtn_hide();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsProcSched(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getAdddetails_ProvSchedDet_filterBtn_show();
            case "Apply Filters" -> pageRepo.getAdddetails_ProvSchedDet_filterBtn_apply();
            case "Clear Filters" -> pageRepo.getAdddetails_ProvSchedDet_filterBtn_clear();
            case "Hide Filters" -> pageRepo.getAdddetails_ProvSchedDet_filterBtn_hide();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsLocLang(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getAddDetailsLocLang_filterBtn_showFilter();
            case "Apply Filters" -> pageRepo.getAddDetailsLocLang_filterBtn_applyFilter();
            case "Clear Filters" -> pageRepo.getAddDetailsLocLang_filterBtn_clearFilter();
            case "Hide Filters" -> pageRepo.getAddDetailsLocLang_filterBtn_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsHcpPracRel(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_Button_showFilter();
            case "Apply Filters" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_Button_applyFilter();
            case "Clear Filters" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_Button_clearFilter();
            case "Hide Filters" -> pageRepo.getHcoSp_AddressDetails_HCPPracRelLevel_Button_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnHCPPracRelAltIds(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getHcoSp_AddressDetails_AltIds_Level_Btn_ShowFilter();
            case "Apply Filters" -> pageRepo.getHcoSp_AddressDetails_AltIds_Level_Btn_ApplyFilter();
            case "Clear Filters" -> pageRepo.getHcoSp_AddressDetails_AltIds_Level_Btn_ClearFilter();
            case "Hide Filters" -> pageRepo.getHcoSp_AddressDetails_AltIds_Level_Btn_HideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddDetailsNiceIds(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getSpAddDetails_NiceIdentifiers_Button_showFilter();
            case "Apply Filters" -> pageRepo.getSpAddDetails_NiceIdentifiers_Button_applyFilter();
            case "Clear Filters" -> pageRepo.getSpAddDetails_NiceIdentifiers_Button_clearFilter();
            case "Hide Filters" -> pageRepo.getSpAddDetails_NiceIdentifiers_Button_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAltOthIds(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getSpAltOthIds_Button_showFilter();
            case "Apply Filters" -> pageRepo.getSpAltOthIds_Button_applyFilter();
            case "Clear Filters" -> pageRepo.getSpAltOthIds_Button_clearFilter();
            case "Hide Filters" -> pageRepo.getSpAltOthIds_Button_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnAddressDetailsLevel1(String btn) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button = switch (btn) {
            case "Show Filters" -> pageRepo.getSpAddressDetailsL1_Button_showFilter();
            case "Apply Filters" -> pageRepo.getSpAddressDetailsL1_Button_applyFilter();
            case "Clear Filters" -> pageRepo.getSpAddressDetailsL1_Button_clearFilter();
            case "Hide Filters" -> pageRepo.getSpAddressDetailsL1_Button_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        };
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
    }

    public static void clickBtnHCOHCPAffilSection(String btn) {
     hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement button;
        switch (btn) {
            case "Show Filters" -> button = pageRepo.getSpHcoHcpAffil_Button_showFilter();
            case "Apply Filters" -> button = pageRepo.getSpHcoHcpAffil_Button_applyFilter();
            case "Clear Filters" -> button = pageRepo.getSpHcoHcpAffil_Button_clearFilter();
            case "Hide Filters" -> button = pageRepo.getSpHcoHcpAffil_Button_hideFilter();
            default -> throw new IllegalArgumentException("Invalid Button Chosen!...there's no such operation as " + btn);
        }
        Assertions.assertNotNull(button, "Button element is null");
        waitUntilClickable(driver, button, 20);
        button.click();
 }

    public static void setSizeSPSummaryAccresditation(String size)
     {
         hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
         WebElement sizeBtn;
         sizeBtn=pageRepo.getSpAccreditation_setPageLimit_100_Btn();
         Assertions.assertNotNull(sizeBtn, "Size button is null");
         waitUntilClickable(driver,sizeBtn,20);
         sizeBtn.click();
     }

    public static void setSizeSPSummaryAltOthIds(String size)
     {
         hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
         WebElement sizeBtn;
         if(size.equals("100"))
             sizeBtn=pageRepo.getSpAlternateOtherIdentifiers_setPageLimit_100_Btn();
    //        else if(size.equals("50"))
    //            sizeBtn=pageRepo.getAlternateId_Pagination_setLimit_50_Btn();
    //        else if(size.equals("25"))
    //            sizeBtn=pageRepo.getAlternateId_Pagination_setLimit_25_Btn();
         else
             sizeBtn=pageRepo.getSpHcoHcpAffil_setPageLimit_100_Btn();
         Assertions.assertNotNull(sizeBtn, "Size button is null");
         waitUntilClickable(driver,sizeBtn,20);
         sizeBtn.click();
     }

     public static void setSizeSPSummaryAddressDetailsL2_niceId(String size)
     {
         hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
         WebElement sizeBtn;
         sizeBtn=pageRepo.getSpAddressDetails_NiceIdLevel_setPageLimit_100_Btn() ;
         Assertions.assertNotNull(sizeBtn, "Size button is null");
         waitUntilClickable(driver,sizeBtn,20);
         sizeBtn.click();
     }

    public static void setSizeSPSummaryAddressDetailsL3_hcpPracRel_altIds(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_100();
            case "50" -> sizeBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_50();
            case "25" -> sizeBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_25();
            default -> sizeBtn = pageRepo.getHcoSp_AddressDetails_AltIds_Level_Pagination_Btn_setPagelimit_10();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void setSizeSPSummaryAddressDetailsL2_billingLocations_contactDetails(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_100();
            case "50" -> sizeBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_50();
            case "25" -> sizeBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_25();
            default -> sizeBtn = pageRepo.getSpAddressDetails_billingLocations_contactDetails_pagination_btn_setPageLimt_10();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }


    public static void setSizeSPSummaryAddressDetailsL2_billingLocations(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getSpAddressDetails_billingLocations_pagination_Btn_setLimit_100();
            case "50" -> sizeBtn = pageRepo.getSpAddressDetails_billingLocations_pagination_Btn_setLimit_50();
            case "25" -> sizeBtn = pageRepo.getSpAddressDetails_billingLocations_pagination_Btn_setLimit_25();
            default -> sizeBtn = pageRepo.getSpAddressDetails_billingLocations_pagination_Btn_setLimit_10();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void setSizeSPSummaryAddressDetailsL2_CLIA_certDet(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getAdddetails_CLIA_Cert_pageBtn_100();
            case "50" -> sizeBtn = pageRepo.getAdddetails_CLIA_Cert_pageBtn_50();
            case "25" -> sizeBtn = pageRepo.getAdddetails_CLIA_Cert_pageBtn_25();
            default -> sizeBtn = pageRepo.getAdddetails_CLIA_Cert_pageBtn_10();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void setSizeSPSummaryAddressDetailsL2_provLim(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getAdddetails_ProvLim_pageBtn_100();
            case "50" -> sizeBtn = pageRepo.getAdddetails_ProvLim_pageBtn_50();
            case "25" -> sizeBtn = pageRepo.getAdddetails_ProvLim_pageBtn_25();
            default -> sizeBtn = pageRepo.getAdddetails_ProvLim_pageBtn_10();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void setSizeSPSummaryAddressDetailsL2_provSched(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getAdddetails_ProvSchedDet_pageBtn_100();
            case "50" -> sizeBtn = pageRepo.getAdddetails_ProvSchedDet_pageBtn_50();
            case "25" -> sizeBtn = pageRepo.getAdddetails_ProvSchedDet_pageBtn_25();
            default -> sizeBtn = pageRepo.getAdddetails_ProvSchedDet_pageBtn_10();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void setSizeSPSummaryAddressDetailsL2_locLang(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getAddDetailsLocLang_pageBtn_setLimit_100();
            case "50" -> sizeBtn = pageRepo.getAddDetailsLocLang_pageBtn_setLimit_50();
            case "25" -> sizeBtn = pageRepo.getAddDetailsLocLang_pageBtn_setLimit_25();
            default -> sizeBtn = pageRepo.getAddDetailsLocLang_pageBtn_setLimit_10();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void setSizeSPSummaryAddressDetailsL2_contactDetails(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getSpAddressDetails_contactDetails_pagination_setLimit_100();
            case "50" -> sizeBtn = pageRepo.getSpAddressDetails_contactDetails_pagination_setLimit_50();
            case "25" -> sizeBtn = pageRepo.getSpAddressDetails_contactDetails_pagination_setLimit_25();
            default -> sizeBtn = pageRepo.getSpAddressDetails_contactDetails_pagination_setLimit_10();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void setSizeSPSummaryAddressDetailsL2_hcpPracRel(String size)
 {
     hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
     WebElement sizeBtn;
     sizeBtn=pageRepo.getSpAddressDetails_HCPPracRelLevel_setPageLimit_100_Btn() ;
     Assertions.assertNotNull(sizeBtn, "Size button is null");
     waitUntilClickable(driver,sizeBtn,20);
     sizeBtn.click();
 }

    public static void setSizeSPSummaryAddressDetailsL1(String size)
    {
        hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        sizeBtn=pageRepo.getSpAddressDetailsL1_setPageLimit_100_Btn();
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver,sizeBtn,20);
        sizeBtn.click();
    }

    public static void setSizeSPSummaryHCOHCPAffilSection(String size) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement sizeBtn;
        switch (size) {
            case "100" -> sizeBtn = pageRepo.getSpHcoHcpAffil_setPageLimit_100_Btn();
            case "50" -> sizeBtn = pageRepo.getSpHcoHcpAffil_setPageLimit_50_Btn();
            case "25" -> sizeBtn = pageRepo.getSpHcoHcpAffil_setPageLimit_25_Btn();
            default -> sizeBtn = pageRepo.getSpHcoHcpAffil_setPageLimit_10_Btn();
        }
        Assertions.assertNotNull(sizeBtn, "Size button is null");
        waitUntilClickable(driver, sizeBtn, 20);
        sizeBtn.click();
    }

    public static void expandSPSummarySection(String section) {
        try {
            WebElement ele = getEle(section);
            Assertions.assertNotNull(ele, "Element for section " + section + " is null");
            JS_Executor.scroll(driver, ele.getLocation());
            waitUntilClickable(driver, ele, 30);
            ele.click();
        } catch (Exception e) {
            System.out.println(section + " section is not expanded");
            TakeUIScreenshot.capture(driver);
            Assertions.fail(section + " section is not expanded", e);
        }
    }

    public static void condenseSPSummarySection(String section) {
        try {
            WebElement ele = getEle(section);
            Assertions.assertNotNull(ele, "Element for section " + section + " is null");
            JS_Executor.scroll(driver, ele.getLocation());
            waitUntilClickable(driver, ele, 30);
            ele.click();
        } catch (Exception e) {
            System.out.println(section + " section is not expanded");
            TakeUIScreenshot.capture(driver);
            Assertions.fail(section + " section is not expanded", e);
        }
    }

    private static WebElement getEle(String section) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        return switch (section.toLowerCase()) {
            case "hco-hcp affiliations" -> pageRepo.getHCO_HCP_AffiliationsSection();
            case "address details" -> pageRepo.getAddressDetailsSection();
            case "contract group model code" -> pageRepo.getContractGroupModelCodeSection();
            case "alternate other identifiers" -> pageRepo.getAlternateOtherIdentifiersSection();
            case "accreditation" -> pageRepo.getAccreditationSection();
            default -> throw new IllegalArgumentException("Invalid section: " + section);
        };
    }

    public static void highlightHCOSPSummarySection(String Section,String highlightColour)
    {

        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            WebElement ele = null;
            System.out.println("|"+Section+"|");
            if (Section.equalsIgnoreCase("HCO-HCP Affiliations")) {
                ele = pageRepo.getHCO_HCP_Affiliations();
            }
            if (Section.equalsIgnoreCase("Address Details")) {
                ele = pageRepo.getAddressDetails();
            }
            if (Section.equalsIgnoreCase("Contract Group Model Code")) {
                ele = pageRepo.getContractGroupModelCode();
            }
            if (Section.equalsIgnoreCase("Alternate Other Identifiers")) {
                ele = pageRepo.getAlternateOtherIdentifiers();
            }
            if (Section.equalsIgnoreCase("Accreditation")) {
                ele = pageRepo.getAccreditation();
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

    public static void highlightsHCO_HCP_AffiliationsSectionElements(){
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getSpHcoHcpAffil_addRowButton(),
                    pageRepo.getSpHcoHcpAffil_setPageLimit_10_Btn(),
                    pageRepo.getSpHcoHcpAffil_setPageLimit_25_Btn(),
                    pageRepo.getSpHcoHcpAffil_setPageLimit_50_Btn(),
                    pageRepo.getSpHcoHcpAffil_setPageLimit_100_Btn(),
                    pageRepo.getSpHcoHcpAffil_goPage_Btn(),
                    pageRepo.getSpHcoHcpAffil_previousPage_Btn(),
                    pageRepo.getSpHcoHcpAffil_nextPage_Btn(),
                    pageRepo.getSpHcoHcpAffil_sortButton_hcpLTK(),
                    pageRepo.getSpHcoHcpAffil_sortButton_hcpMpin(),
                    pageRepo.getSpHcoHcpAffil_sortButton_hcpPulseCode(),
                    pageRepo.getSpHcoHcpAffil_sortButton_hcpName(),
                    pageRepo.getSpHcoHcpAffil_sortButton_effDate(),
                    pageRepo.getSpHcoHcpAffil_sortButton_cancDate(),
                    pageRepo.getSpHcoHcpAffil_sortButton_cancReason(),
                    pageRepo.getSpHcoHcpAffil_sortButton_lastUpdateDate(),
                    pageRepo.getSpHcoHcpAffil_sortButton_lastUpdateUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("HCO-HCP Affiliations section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("HCO-HCP Affiliations section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsAddress_DetailsSectionElements(){
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getAddressDetailsAddRow(),
                    pageRepo.getAddressDetailsShowFilters(),
                    pageRepo.getSpAddressDetailsL1_setPageLimit_10_Btn(),
                    pageRepo.getSpAddressDetailsL1_setPageLimit_25_Btn(),
                    pageRepo.getSpAddressDetailsL1_setPageLimit_50_Btn(),
                    pageRepo.getSpAddressDetailsL1_setPageLimit_100_Btn(),
                    pageRepo.getSpAddressDetailsL1_goPage_Btn(),
                    pageRepo.getSpAddressDetailsL1_previousPage_Btn(),
                    pageRepo.getSpAddressDetailsL1_nextPage_Btn(),
                    pageRepo.getSpAddressDetailsL1_sortButton_addressUsageTp(),
                    pageRepo.getSpAddressDetailsL1_sortButton_effDate(),
                    pageRepo.getSpAddressDetailsL1_sortButton_cancDate(),
                    pageRepo.getSpAddressDetailsL1_sortButton_primaryIndicator(),
                    pageRepo.getSpAddressDetailsL1_sortButton_addressLineOne(),
                    pageRepo.getSpAddressDetailsL1_sortButton_addresslineTwo(),
                    pageRepo.getSpAddressDetailsL1_sortButton_city(),
                    pageRepo.getSpAddressDetailsL1_sortButton_postalZip(),
                    pageRepo.getSpAddressDetailsL1_sortButton_provinceStateType(),
                    pageRepo.getSpAddressDetailsL1_sortButton_countryName(),
                    pageRepo.getSpAddressDetailsL1_sortButton_handicapAccessibleIndicator(),
                    pageRepo.getSpAddressDetailsL1_sortButton_siteSurveyScore(),
                    pageRepo.getSpAddressDetailsL1_sortButton_addressStdStatus(),
                    pageRepo.getSpAddressDetailsL1_sortButton_pmdmMaid(),
                    pageRepo.getSpAddressDetailsL1_sortButton_lastUpdateDate(),
                    pageRepo.getSpAddressDetailsL1_sortButton_lastUpdateUser()

            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Address Details section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Address Details section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsContractGroupModelCodeSectionElements(){
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getContractGroupModelCodeShowFilters(),
                    pageRepo.getContractGroupModelCode_setPageLimit_10_Btn(),
                    pageRepo.getContractGroupModelCode_setPageLimit_25_Btn(),
                    pageRepo.getContractGroupModelCode_setPageLimit_50_Btn(),
                    pageRepo.getContractGroupModelCode_setPageLimit_100_Btn(),
                    pageRepo.getContractGroupModelCode_goPage_Btn(),
                    pageRepo.getContractGroupModelCode_previousPage_Btn(),
                    pageRepo.getContractGroupModelCode_nextPage_Btn(),
                    pageRepo.getContractGroupModelCode_sortButton_BusinessSegmentCode(),
                    pageRepo.getContractGroupModelCode_sortButton_ContractGroupModelCode(),
                    pageRepo.getContractGroupModelCode_sortButton_effectiveDate(),
                    pageRepo.getContractGroupModelCode_sortButton_CancelDate(),
                    pageRepo.getContractGroupModelCode_sortButton_lastUpdateDate(),
                    pageRepo.getContractGroupModelCode_sortButton_lastUpdateUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Contract Group Model Code section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Contract Group Model Code section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsAlternateOtherIdentifiersSectionElements(){
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getAlternateOtherIdentifiersAddRow(),
                    pageRepo.getAlternateOtherIdentifiersShowFilters(),
                    pageRepo.getSpAlternateOtherIdentifiers_setPageLimit_10_Btn(),
                    pageRepo.getSpAlternateOtherIdentifiers_setPageLimit_25_Btn(),
                    pageRepo.getSpAlternateOtherIdentifiers_setPageLimit_50_Btn(),
                    pageRepo.getSpAlternateOtherIdentifiers_setPageLimit_100_Btn(),
                    pageRepo.getSpAlternateOtherIdentifiers_goPage_Btn(),
                    pageRepo.getSpAlternateOtherIdentifiers_previousPage_Btn(),
                    pageRepo.getSpAlternateOtherIdentifiers_nextPage_Btn(),
                    pageRepo.getAlternateOtherIdentifiers_sortButton_idType(),
                    pageRepo.getAlternateOtherIdentifiers_sortButton_idValue(),
                    pageRepo.getAlternateOtherIdentifiers_sortButton_effDate(),
                    pageRepo.getAlternateOtherIdentifiers_sortButton_effDate(),
                    pageRepo.getAlternateOtherIdentifiers_sortButton_cancReason(),
                    pageRepo.getAlternateOtherIdentifiers_sortButton_lastUpdateDate(),
                    pageRepo.getAlternateOtherIdentifiers_sortButton_lastUpdateUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Alternate Other Identifier section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Alternate Other Identifier section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void highlightsAccreditationSectionElements(){
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            List<WebElement> elements = Arrays.asList(
                    pageRepo.getAccreditationAddRow(),
                    pageRepo.getAccreditationShowFilters(),
                    pageRepo.getSpAccreditation_setPageLimit_10_Btn(),
                    pageRepo.getSpAccreditation_setPageLimit_25_Btn(),
                    pageRepo.getSpAccreditation_setPageLimit_50_Btn(),
                    pageRepo.getSpAccreditation_setPageLimit_100_Btn(),
                    pageRepo.getSpAccreditation_goPage_Btn(),
                    pageRepo.getSpAccreditation_previousPage_Btn(),
                    pageRepo.getSpAccreditation_nextPage_Btn(),
                    pageRepo.getAccreditation_sortButton_accType(),
                    pageRepo.getAccreditation_sortButton_accDesc(),
                    pageRepo.getAccreditation_sortButton_accSubTp(),
                    pageRepo.getAccreditation_sortButton_accEffDt(),
                    pageRepo.getAccreditation_sortButton_accCancDt(),
                    pageRepo.getAccreditation_sortButton_srcSys(),
                    pageRepo.getAccreditation_sortButton_lastUpdateDt(),
                    pageRepo.getAccreditation_sortButton_lastUpdateUser()
            );

            for (WebElement ele : elements) {
                JS_Executor.highlightElement(driver, ele);
            }
        } catch (Exception e) {
            System.out.println("Alternate Other Identifier section elements are not highlighted");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Alternate Other Identifier section elements are not highlighted", e);
            e.printStackTrace();
        }
    }

    public static void bordersHCOSPSummarySection
            (String Section, String colour,String thickness,String type)
    {
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            WebElement ele = null;
            System.out.println("|"+Section+"|");
            if (Section.equalsIgnoreCase("HCO-HCP Affiliations")) {
                ele = pageRepo.getHCO_HCP_Affiliations();
            }
            if (Section.equalsIgnoreCase("Address Details")) {
                ele = pageRepo.getAddressDetails();
            }
            if (Section.equalsIgnoreCase("Contract Group Model Code")) {
                ele = pageRepo.getContractGroupModelCode();
            }
            if (Section.equalsIgnoreCase("Alternate Other Identifiers")) {
                ele = pageRepo.getAlternateOtherIdentifiers();
            }
            if (Section.equalsIgnoreCase("Accreditation")) {
                ele = pageRepo.getAccreditation();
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


    public static void Accreditation_Section() {
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            Assertions.assertTrue(pageRepo.getAccreditationShowFilters().isDisplayed(), "Show Filters button is not displayed");
            Assertions.assertTrue(pageRepo.getAccreditationAddRow().isDisplayed(), "Add Row button is not displayed");
            System.out.println("In Accreditation Section all buttons are present");
            ExtentCucumberAdapter.addTestStepLog("In Accreditation section all buttons are present");
        } catch (Exception e) {
            System.out.println("In Accreditation section all buttons are not present");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Accreditation section all buttons are not present", e);
        }
    }

    public static void HCO_HCP_Affiliations_Section() {
        try{
            hcoSPSummary_webElements pageRepo=new hcoSPSummary_webElements(driver);
            if(pageRepo.getAccreditationShowFilters().isDisplayed() && pageRepo.getAccreditationAddRow().isDisplayed()){
                System.out.println("In Accreditation Section all buttons are present");
                ExtentCucumberAdapter.addTestStepLog("In Accreditation section all buttons are present");
            }

        }
        catch (Exception e) {
            System.out.println("In Accreditation section all buttons are not present");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In HCO-HCP Affiliations section all buttons are not present", e);
        }
    }

    public static void Alternate_Other_Identifiers_Section() {
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            Assertions.assertTrue(pageRepo.getAlternateOtherIdentifiersShowFilters().isDisplayed(), "Show Filters button is not displayed");
            Assertions.assertTrue(pageRepo.getAlternateOtherIdentifiersAddRow().isDisplayed(), "Add Row button is not displayed");
            System.out.println("In Alternate Other Identifiers Section all buttons are present");
            ExtentCucumberAdapter.addTestStepLog("In Alternate Other Identifiers section all buttons are present");
        } catch (Exception e) {
            System.out.println("In Alternate Other Identifiers section all buttons are not present");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Alternate Other Identifiers section all buttons are not present", e);
        }
    }

    public static void Address_Details_Section() {
        try {
            hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
            Assertions.assertTrue(pageRepo.getAddressDetailsShowFilters().isDisplayed(), "Show Filters button is not displayed");
            Assertions.assertTrue(pageRepo.getAddressDetailsAddRow().isDisplayed(), "Add Row button is not displayed");
            System.out.println("In Address Details Section all buttons are present");
            ExtentCucumberAdapter.addTestStepLog("In Address Details section all buttons are present");
        } catch (Exception e) {
            System.out.println("In Address Details section all buttons are not present");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Address Details section all buttons are not present", e);
        }
    }

    public static void AddRecordInAccreditation(String accreditationType, String accreditationSubType, String effectiveDate) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        try {
            Assertions.assertTrue(pageRepo.getAccreditationAddRow().isDisplayed(), "Add row button is not displayed");
            pageRepo.getAccreditationAddRow().click();
            Thread.sleep(2000);
            pageRepo.getAccreditationType().click();
            selectOptionFromList(pageRepo.getAccreditationTypeList(), accreditationType);

            pageRepo.getAccreditationSubDescType().click();
            selectOptionFromList(pageRepo.getAccreditationSubDescTypeList(), accreditationSubType);

            pageRepo.getAccreditationEffectiveDate().sendKeys(effectiveDate);
            pageRepo.getHco_sp_Accreditation_saveBtn().click();
        } catch (Exception e) {
            System.out.println("In Accreditation section Creation went wrong");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Accreditation section Creation went wrong", e);
        }
    }

    public static void AddRecordInAlternateIdentifierInHcoSpPage(String identifier_type, String identifier_value, String effective_date) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        try {
            Assertions.assertTrue(pageRepo.getAlternateOtherIdentifiersAddRow().isDisplayed(), "Add row button is not displayed");
            pageRepo.getAlternateOtherIdentifiersAddRow().click();
            Thread.sleep(2000);

            pageRepo.getAlternateOtherIdentifiersIdentifierType().click();
            selectOptionFromList(pageRepo.getAlternateOtherIdentifiersIdentifierTypeList(), identifier_type);

            pageRepo.getAlternateOtherIdentifiersIdentifierValue().sendKeys(identifier_value);
            pageRepo.getAlternateOtherIdentifiersEffectiveDate().sendKeys(effective_date);
            pageRepo.getAlternateOtherIdentifiersSave().click();
        } catch (Exception e) {
            System.out.println("In Alternate Other Identifier section Creation went wrong");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Alternate Other Identifier section Creation went wrong", e);
        }
    }

    public static void AddRecordInAddressDetailsInHcoSpPage(String effectiveDate, String primaryIndicator, String addressLineOne,
                                                            String addressLineTwo, String city, String zipPostalCode,
                                                            String provinceStateType, String handicapAccessibleIndicator) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        try {
            Assertions.assertTrue(pageRepo.getAddressDetailsAddRow().isDisplayed(), "Add row button is not displayed");
            pageRepo.getAddressDetailsAddRow().click();
            Thread.sleep(2000);

            pageRepo.getAddressDetailsEffectiveDate().sendKeys(effectiveDate);

            pageRepo.getAddressDetailsPrimaryIndicator().click();
            selectOptionFromList(pageRepo.getAddressDetailsPrimaryIndicatorList(), primaryIndicator);

            pageRepo.getAddressDetailsAddressLineOne().sendKeys(addressLineOne);
            pageRepo.getAddressDetailsAddressLineTwo().sendKeys(addressLineTwo);
            pageRepo.getAddressDetailsCity().sendKeys(city);
            pageRepo.getAddressDetailsZipPostalCode().sendKeys(zipPostalCode);

            pageRepo.getAddressDetailsProvinceStateType().click();
            selectOptionFromList(pageRepo.getAddressDetailsProvinceStateTypeList(), provinceStateType);

            pageRepo.getAddressDetailsHandicapAccessibleIndicator().click();
            selectOptionFromList(pageRepo.getAddressDetailsHandicapAccessibleIndicatorList(), handicapAccessibleIndicator);

            pageRepo.getAddressDetailsSave().click();
        } catch (Exception e) {
            System.out.println("In Address Details section Creation went wrong");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("In Address Details section Creation went wrong", e);
        }
    }

    private static void selectOptionFromList(List<WebElement> options, String value) {
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(value)) {
                waitUntilClickable(driver, option, 30);
                JS_Executor.jsClick(driver, option);
                break;
            }
        }
    }

    public static void successPopUpTextValidation_HCO_SP_Summary_After_Add(String popUpText) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        try {
            WebElement successPopUp = pageRepo.getHcoSPSummaryPopupText();
            Assertions.assertNotNull(successPopUp, "Success pop-up is not found");
            Assertions.assertTrue(successPopUp.isDisplayed(), "Success pop-up is not displayed");
            Assertions.assertEquals(popUpText, successPopUp.getText(), "Success pop-up text does not match");
            System.out.println("Success pop-up text validation passed");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Success pop-up text validation failed");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Success pop-up text validation failed", e);
        }
    }

    public static void ClicksOnDeleteButtonFromRecord(String section) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement deleteButton = getWebElement(section, pageRepo);
        Assertions.assertNotNull(deleteButton, "Delete button is not found for the section: " + section);
        JS_Executor.scroll(driver, deleteButton.getLocation());
        waitUntilClickable(driver, deleteButton, 30);
        deleteButton.click();
    }

    private static WebElement getWebElement(String section, hcoSPSummary_webElements pageRepo) {
        WebElement element = switch (section.toLowerCase()) {
            case "hco-hcp affiliations" -> pageRepo.getHCO_HCPAffiliationsDelete();
            case "address details" -> pageRepo.getAddressDetailsDelete();
            case "alternate other identifiers" -> pageRepo.getAlternateOtherIdentifiersDelete();
            case "accreditation" -> pageRepo.getAccreditationDelete();
            default -> null;
        };
        Assertions.assertNotNull(element, "Element not found for section: " + section);
        return element;
    }

    public static void BeforeDeletePopUp(String header) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        try {
            String actualHeader = pageRepo.getDeletePopUpHeader().getText();
            Assertions.assertEquals(header, actualHeader, "Delete pop up header is not matching");
            Assertions.assertTrue(pageRepo.getDeletePopUpHeader().isDisplayed(), "Delete pop up header is not displayed");
            Assertions.assertTrue(pageRepo.getDeletePopUpDesc().isDisplayed(), "Delete pop up description is not displayed");
            Assertions.assertTrue(pageRepo.getDeletePopUpClose().isDisplayed(), "Delete pop up close button is not displayed");
            Assertions.assertTrue(pageRepo.getDeletePopUpDelete().isDisplayed(), "Delete pop up delete button is not displayed");
            Assertions.assertTrue(pageRepo.getDeletePopUpCancel().isDisplayed(), "Delete pop up cancel button is not displayed");
            System.out.println("Delete pop up is showing with all the buttons");
        } catch (Exception e) {
            System.out.println("Delete pop up is not showing with all the buttons");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Delete pop up is not showing with all the buttons", e);
        }
    }

    public static void clicksOnDeleteButtonFromPopUp() {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        WebElement deleteButton = pageRepo.getDeletePopUpDelete();
        Assertions.assertTrue(deleteButton.isEnabled(), "Delete button is not enabled");
        deleteButton.click();
    }

    public static void AfterDeletePopUp(String header) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        try {
            String actualHeader = pageRepo.getAfterDeletePopUpHeader().getText();
            Assertions.assertEquals(header, actualHeader, "Delete pop up header is not matching");
            System.out.println("Delete pop up header is matching");
            System.out.println("Delete pop up is showing");
        } catch (Exception e) {
            System.out.println("Delete pop up is not showing");
            TakeUIScreenshot.capture(driver);
            Assertions.fail("Delete pop up is not showing", e);
        }
    }

    public static boolean isRecordPresentInAccreditationSection(String accreditationType, String accreditationSubType, String accreditationEffectiveDate) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        boolean recordFound = false;

        do {
            List<WebElement> accreditationTypeList = driver.findElements(By.xpath(pageRepo.getHcoSp_Accreditation_AccreditationType_List_xPath()));
            List<WebElement> accreditationSubTypeList = driver.findElements(By.xpath(pageRepo.getHcoSp_Accreditation_AccreditationSubType_List_xPath()));
            List<WebElement> accreditationEffectiveDateList = driver.findElements(By.xpath(pageRepo.getHcoSp_Accreditation_AccreditationEffDate_List_xPath()));
            for (int i = 0; i < accreditationTypeList.size(); i++) {
                if (accreditationTypeList.get(i).getText().equals(accreditationType) &&
                        accreditationSubTypeList.get(i).getText().equals(accreditationSubType) &&
                        equalsDt(accreditationEffectiveDateList.get(i).getText(),accreditationEffectiveDate)
                ) {
                    recordFound = true;
                    break;
                }
            }

            if (!recordFound) {
                WebElement nextPageBtn = pageRepo.getSpAccreditation_nextPage_Btn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getSpAccreditation_noNextPage_errMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        break;
                }
                catch (NoSuchElementException e) {TakeUIScreenshot.capture(driver);}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        } while (!recordFound);

        return recordFound;
    }

    public static boolean isRecordPresentInAlternateOtherIdentifiersSection(String identifierType, String identifierValue, String effectiveDate) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        boolean recordFound = false;

        do {
            List<WebElement> identifierTypeList = driver.findElements(By.xpath(pageRepo.getAlternateOtherIdentifiers_idType_List_xPath()));
            List<WebElement> identifierValueList = driver.findElements(By.xpath(pageRepo.getAlternateOtherIdentifiers_idValue_List_xPath()));
            List<WebElement> effectiveDateList = driver.findElements(By.xpath(pageRepo.getAlternateOtherIdentifiers_effDate_List_xPath()));
            for (int i = 0; i < identifierTypeList.size(); i++) {
                if (identifierTypeList.get(i).getText().equals(identifierType) &&
                        identifierValueList.get(i).getText().equals(identifierValue) &&
                        equalsDt(effectiveDateList.get(i).getText(),effectiveDate)
                ) {
                    recordFound = true;
                    break;
                }
            }

            if (!recordFound) {
                WebElement nextPageBtn = pageRepo.getSpAlternateOtherIdentifiers_nextPage_Btn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getSpAlternateOtherIdentifiers_noNextPage_errMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        break;
                }
                catch (NoSuchElementException e) {TakeUIScreenshot.capture(driver);}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        } while (!recordFound);

        return recordFound;
    }

    public static boolean isRecordPresentInAddressDetailsSection(String effectiveDate,String primaryIndicator, String addressLineOne,
                                                                 String addressLineTwo,String city,String zipPostalCode,
                                                                 String provinceStateType,String handicapAccessibleIndicator) {
        hcoSPSummary_webElements pageRepo = new hcoSPSummary_webElements(driver);
        boolean recordFound = false;

        do {
            List<WebElement> effectiveDateList = driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_effDate_xPath()));
            List<WebElement> primaryIndicatorList = driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_primaryIndicator_List_xPath()));
            List<WebElement> addressLineOneList = driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_AddressLineOne_List_xPath()));
            List<WebElement> addressLineTwoList = driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_AddressLineTwo_List_xPath()));
            List<WebElement> cityList = driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_City_List_xPath()));
            List<WebElement> zipPostalCodeList = driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_postalZip_List_xPath()));
            List<WebElement> provinceStateTypeList = driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_proviceStateType_List_xPath()));
            List<WebElement> handicapAccessibleIndicatorList = driver.findElements(By.xpath(pageRepo.getHcoSp_AddressDetails_handicapAccessInd_List_xPath()));
            for (int i = 0; i < effectiveDateList.size(); i++) {
                if (equalsDt(effectiveDateList.get(i).getText(),effectiveDate) &&
                        primaryIndicatorList.get(i).getText().equals(primaryIndicator) &&
                        addressLineOneList.get(i).getText().equals(addressLineOne) &&
                        addressLineTwoList.get(i).getText().equals(addressLineTwo) &&
                        cityList.get(i).getText().equals(city) &&
                        zipPostalCodeList.get(i).getText().equals(zipPostalCode) &&
                        provinceStateTypeList.get(i).getText().equals(provinceStateType) &&
                        handicapAccessibleIndicatorList.get(i).getText().equals(handicapAccessibleIndicator)) {
                    recordFound = true;
                    break;
                }
            }

            if (!recordFound) {
                WebElement nextPageBtn = pageRepo.getSpAddressDetailsL1_nextPage_Btn();
                waitUntilClickable(driver,nextPageBtn,20);
                nextPageBtn.click();
                //goto next page;
                try
                {
                    WebElement noNextPageErrorMsg=pageRepo.getSpAddressDetailsL1_noNextPage_errMsg();
                    if(noNextPageErrorMsg.isDisplayed()) //checking for no next page error msg
                        break;
                }
                catch (NoSuchElementException e) {TakeUIScreenshot.capture(driver);}//handeling NoSuchElement Exception if error msg doesnt appear
            }
        } while (!recordFound);

        return recordFound;
    }

}
