package Test;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Page;
import com.aventstack.extentreports.ExtentTest;
import utils.ExtendListeners;

import java.nio.file.Paths;
import java.util.Objects;
import java.util.Properties;

public class UtiliMethods {

    //intialize page and getlocator as final variables
    private final Page page;
    private final Properties getlocator;


    //Constructor to initialize page and getlocator
    public UtiliMethods(Page page, Properties getlocator) {
        this.page = page;
        this.getlocator = getlocator;
    }
    private ExtentTest currentTest() {
        return ExtendListeners.getTest();
    }

    public void isElementPresent(String key) {
        ExtentTest test = currentTest();
        try {
            //get the selector from the properties file using the key
            String selector = getlocator.getProperty(key);
            //check if the element is visible on the page using the selector
            if (page.isVisible(selector)) {
                System.out.println("Element is present: " + key);
                test.pass("Element is present: " + key);
            } else {
                System.out.println("Element is not present: " + key);
                test.fail("Element is not present: " + key);
            }
        } catch (Exception e) {
            System.out.println("Error while checking element presence: " + e.getMessage());
            test.fail("Error while checking element presence: " + e.getMessage());
        }
    }

    public void clickElement(String key, String elementName) {
        ExtentTest test = currentTest();
        try {
            //get the selector from the properties file using the key
            String selector = getlocator.getProperty(key);
            //click on the element using the selector
            page.click(selector);
            System.out.println("Clicked on element: " + elementName);
            test.pass("Clicked on element: " + elementName);
        } catch (Exception e) {
            System.out.println("Error while clicking on element: " + e.getMessage());
            test.fail("Error while clicking on element: " + e.getMessage());
        }

    }

    public void EnterText(String key, String text, String elementName) {
        ExtentTest test = currentTest();
        try {
            //get the selector from the properties file using the key
            String selector = getlocator.getProperty(key);
            //enter text into the element using the selector
            page.fill(selector, text);
            System.out.println("Entered text '" + text + "' into element: " + elementName);
            test.pass("Entered text '" + text + "' into element: " + elementName);
        } catch (Exception e) {
            System.out.println("Error while entering text into element: " + e.getMessage());
            test.fail("Error while entering text into element: " + e.getMessage());
        }


    }

    public void fileUpload(String key, String filePath, String elementName) {
        ExtentTest test = currentTest();
        try {
            FileChooser chooser = page.waitForFileChooser(() -> page.click(getlocator.getProperty(key)));
            chooser.setFiles(Paths.get(filePath));
            test.pass("File uploaded successfully to element: " + elementName);
        } catch (Exception e) {
            System.out.println("Error while uploading file to element: " + elementName + ". Error: " + e.getMessage());
            test.fail("Error while uploading file to element: " + elementName + ". Error: " + e.getMessage());
        }
    }
}
