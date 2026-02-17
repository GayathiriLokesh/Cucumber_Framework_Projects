package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class DashboardPage extends CommonMethods {
    @FindBy(xpath = "//h6[normalize-space()='Dashboard']")
    public WebElement dashboardHeader;

    @FindBy(xpath = "//span[normalize-space()='PIM']")
    public WebElement pimMenu;

    @FindBy(xpath = "//a[normalize-space()='Add Employee']")
    public WebElement addEmployeeTab;

    @FindBy(xpath = "//a[normalize-space()='Employee List']")
    public WebElement employeeListTab;

    public DashboardPage() {
        PageFactory.initElements(driver, this);
    }
    public void navigateToAddEmployee() {
        click(pimMenu);
        click(addEmployeeTab);
    }

    public void navigateToEmployeeList() {
        click(pimMenu);
        click(employeeListTab);
    }
}
