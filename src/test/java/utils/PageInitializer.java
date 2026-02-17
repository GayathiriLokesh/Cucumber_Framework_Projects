package utils;

import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.EmployeeListPage;
import pages.LoginPage;

public class PageInitializer {
    public static AddEmployeePage addEmployeePage;
    public static DashboardPage dashboardPage;
    public static LoginPage loginPage;
    public static EmployeeListPage employeeListPage;

    public static void initializePageObjects(){
        addEmployeePage=new AddEmployeePage();
        dashboardPage=new DashboardPage();
        loginPage=new LoginPage();
        employeeListPage=new EmployeeListPage();
    }
}
