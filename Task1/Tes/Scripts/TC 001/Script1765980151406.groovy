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
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
JsonSlurper parse=new JsonSlurper()


def response_list_user = WS.sendRequest (findTestObject('Object Repository/GET list users'))
WS.verifyResponseStatusCode(response_list_user, 200)

def parse_response_list_user = parse.parseText(response_list_user.getResponseBodyContent())


def response_single_user = WS.sendRequest (findTestObject('Object Repository/GET single user'))
WS.verifyResponseStatusCode(response_single_user, 200)

def parse_response_single_user = parse.parseText(response_single_user.getResponseBodyContent())


def name = "Agil"
def job = "Gamer"

def response_update = WS.sendRequest(findTestObject('Object Repository/PUT update', [('name') : name, ('job') : job]))
WS.verifyResponseStatusCode(response_update, 200)

def parse_response_update = parse.parseText(response_update.getResponseBodyContent())
WS.verifyMatch(parse_response_update.name, name, false)
WS.verifyMatch(parse_response_update.job, job, false)

def email = parse_response_single_user.data.email
def response_register_success = WS.sendRequest(findTestObject('Object Repository/POST register successful', [('email') : email]))
WS.verifyResponseStatusCode(response_register_success, 200)

def parse_register_success = parse.parseText(response_register_success.getResponseBodyContent())
WS.verifyNotEqual(parse_register_success.token, null)