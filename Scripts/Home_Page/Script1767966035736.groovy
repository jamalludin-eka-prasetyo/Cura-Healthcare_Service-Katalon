import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.helper.screenshot.WebUIScreenCaptor
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.builtin.VerifyElementVisibleKeyword
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable

import org.junit.runner.notification.Failure
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.util.KeywordUtil
import newPackage.newKeyword as newKeyword

WebUI.comment("Home Page")
TestData getData = findTestData("Data Files/Login_Data")
int getRows = getData.getRowNumbers()

for (int i = 1; i<=getRows; i++) {
	String username = getData.getValue('username', i)
	String password = getData.getValue('password', i)
	
	WebUI.openBrowser('')
	WebUI.navigateToUrl(GlobalVariable.base_url)

	// flow login
	CustomKeywords.'newPackage.newKeyword.loginFromHomePage'(username, password)
	
	if(WebUI.waitForElementVisible(findTestObject("Page_CURA Healthcare Service/p-txt-danger"), 10, FailureHandling.OPTIONAL)) {
		WebUI.comment("Login Gagal menggunakan username : ${username} dan password : ${password}")
		WebUI.closeBrowser()
	} else {
		WebUI.verifyElementPresent(findTestObject("Page Make Appointment/h2-make_appointment"), 5)
		WebUI.comment("Login Berhasil dengan username : ${username} dan password : ${password}")
	}

}

