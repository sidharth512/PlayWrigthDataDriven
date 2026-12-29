package Test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;




@Listeners(utils.ExtendListeners.class)
public class CreateUser extends Base {
    public UtiliMethods methods;

    @BeforeClass
    public void setUpMethods() {
        methods = new UtiliMethods(getPage(), getlocator);
    }

  //  @Test(dependsOnMethods = {"setUpMethods"})
    @Test
    public void validateloginPage() {

        methods.isElementPresent("loginText");
    }

    @Test(dependsOnMethods = {"validateloginPage"})
    public void login() {
        methods.EnterText("username", pr.getProperty("username"), "Username");
        methods.EnterText("password", pr.getProperty("password"), "Password");
        methods.clickElement("loginButton", "Login Button");
    }

    @Test(dependsOnMethods = {"login"})
    public void uploadFile() {
        methods.clickElement("Buzz", "Buzz");
        methods.clickElement("sharePhotos", "Share Photos");
  //      methods.clickElement("Addphoto", "Add Photo");
        methods.fileUpload("Addphoto", "C:\\Users\\User 1\\Downloads\\Test.png", "File Upload");
    }

    @Test(dependsOnMethods = "uploadFile")
    public void validateShareButton() {
        methods.isElementPresent("ShareButton");
    }
}
