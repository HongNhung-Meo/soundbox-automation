package tests;

import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;
import steps.LoginStep;
import untils.ExcelUntils;
import utils.BaseTest;

import java.util.List;
import java.util.Map;

@RunWith(SerenityRunner.class)
public class LoginTest extends BaseTest {

    @Steps
    LoginStep steps;

    @Test
    public void verifyLoginUIElementsDisplayed() {
        steps.openLoginPage();
        steps.verifyLoginUI();
    }

    @Test
    public void loginWithExcelData() {
        String excelFilePath = "DataTest.xlsx";
        String sheetName = "Login";

        List<Map<String, String>> excelData = ExcelUntils.readExcelData(excelFilePath, sheetName);

        for (Map<String, String> rowData : excelData) {
            String userName = rowData.get("UserName");
            String passWord = rowData.get("PassWord");
            String expectedResult = rowData.get("ExpectedResult");
            String errorMsg = rowData.get("ExpectedErrorMessage");

            steps.openLoginPage();
            steps.fillLoginData(userName, passWord);
            steps.clickLogin();

            if ("success".equals(expectedResult)) {
                steps.verifyLoginSuccess();
            } else if ("failure".equals(expectedResult)) {
                steps.verifyLoginFailure(errorMsg);
            } else {
                throw new RuntimeException("Dữ liệu test không hợp lệ: ExpectedResult phải là 'success' hoặc 'failure'");
            }
        }
    }
}