package Test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(utils.ExtendListeners.class)

public class AdminSerach extends Base {

public UtiliMethods methods;


    @BeforeClass
    public void setUpMethods() {
        methods = new UtiliMethods(getPage(), getlocator);
    }

 //   @Test(dependsOnMethods = {"setUpMethods"})
 @Test
    public void validateloginPage() {

        methods.isElementPresent("loginText");
    }
    @Test(dependsOnMethods = "validateloginPage")
    public void login() {
        methods.EnterText("username", pr.getProperty("username"), "Username");
        methods.EnterText("password", pr.getProperty("password"), "Password");
        methods.clickElement("loginButton", "Login Button");
    }
    @Test(dependsOnMethods = "login")
    public void adminSearch() {
        methods.clickElement("AdminTab", "Admin Tab");
    }


}