package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

import java.util.List;

public class EmployeeListPage extends CommonMethods {
    @FindBy(xpath = "//h5[normalize-space()='Employee Information']")
    public WebElement employeeInformationHeader;

    @FindBy(xpath = "//label[normalize-space()='Employee Id']/following::input[1]")
    public WebElement employeeIdSearchField;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Search']")
    public WebElement searchButton;

    @FindBy(xpath = "//button[normalize-space()='Reset']")
    public WebElement resetButton;

    @FindBy(xpath = "(//div[@role='row'])[2]//div[@role='cell'][2]")
    public WebElement firstRowEmployeeId;

    @FindBy(xpath = "//*[normalize-space()='No Records Found']")
    public WebElement noRecordsFoundMessage;

    public EmployeeListPage() {
        PageFactory.initElements(driver, this);
    }
    public void searchByEmployeeId(String empId) {
        sendText(empId, employeeIdSearchField);
        click(searchButton);
    }

    // Check if record exists safely
    public boolean isEmployeePresent() {
        List<WebElement> noRecord =
                driver.findElements(By.xpath("//*[normalize-space()='No Records Found']"));

        return noRecord.size() == 0;
    }

    // Get employee ID from first row
    public String getFirstEmployeeId() {
        return firstRowEmployeeId.getText().trim();
    }
}
