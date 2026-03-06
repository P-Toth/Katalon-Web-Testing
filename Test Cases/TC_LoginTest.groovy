import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling

// Test Case: Prihlasenie na CURA Healthcare demo stranku
// URL: https://katalon-demo-cura.herokuapp.com

// 1. Otvor prehliadac a nacitaj stranku
WebUI.openBrowser('https://katalon-demo-cura.herokuapp.com')
WebUI.maximizeWindow()

// 2. Over, ze sa stránka správne načítala
WebUI.verifyElementPresent(findTestObject('Page_Home/btn_MakeAppointment'), 10)

// 3. Klikni na tlacidlo Make Appointment
WebUI.click(findTestObject('Page_Home/btn_MakeAppointment'))

// 4. Prihlasenie - zadaj username a heslo
WebUI.setText(findTestObject('Page_Login/txt_Username'), 'John Doe')
WebUI.setText(findTestObject('Page_Login/txt_Password'), 'ThisIsNotAPassword')
WebUI.click(findTestObject('Page_Login/btn_Login'))

// 5. Over, ze sme prihlaseni a sme na stranke Make Appointment
WebUI.verifyElementPresent(findTestObject('Page_Appointment/lbl_Appointment'), 10)
WebUI.verifyTextPresent('Make Appointment', false)

// 6. Vyplnenie formulara
WebUI.selectOptionByValue(findTestObject('Page_Appointment/select_Facility'), 'Hongkong CURA Healthcare Center', false)
WebUI.check(findTestObject('Page_Appointment/chk_Medicaid'))
WebUI.click(findTestObject('Page_Appointment/txt_VisitDate'))
WebUI.setText(findTestObject('Page_Appointment/txt_VisitDate'), '27/07/2025')
WebUI.setText(findTestObject('Page_Appointment/txt_Comment'), 'Testovaci komentar - automatizovany test')

// 7. Potvrdenie rezervacie
WebUI.click(findTestObject('Page_Appointment/btn_BookAppointment'))

// 8. Over uspesne potvrdenie
WebUI.verifyTextPresent('Appointment Confirmation', false)

// 9. Zatvor prehliadac
WebUI.closeBrowser()
