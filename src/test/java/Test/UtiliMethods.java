package Test;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Page;
import com.aventstack.extentreports.ExtentTest;
import utils.ExtendListeners;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.Properties;
import java.util.logging.SimpleFormatter;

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
    // Take Screenshot
    public String TakeScreenshot() {

        try {

            String formattedDate =
                    new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss_SSS")
                            .format(new Date());

//            // Keep screenshots inside the reports directory
//            Path screenshotDir =
//                    Paths.get(System.getProperty("user.dir"),
//                            "reports", "screenshots");
//
//            Files.createDirectories(screenshotDir);

            String fileName = "screenshot_"
                    + formattedDate + "_"
                    + Thread.currentThread().getId() + ".png";

           // Path screenshotPath = screenshotDir.resolve(fileName);

            page.screenshot(
                    new Page.ScreenshotOptions()
                            .setPath(Paths.get(System.getProperty("user.dir"), "reports", "screenshots/", fileName))
                            .setFullPage(true)
            );

            // Return relative path for Extent Report
            return "screenshots/" + fileName;

        } catch (Exception e) {

            System.out.println(
                    "Error while taking screenshot: " + e.getMessage()
            );

            return null;
        }
    }
    private void logPass(ExtentTest test, String message) {

        String screenshotPath = TakeScreenshot();

        try {

            if (screenshotPath != null) {


                test.pass(
                        message,
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(screenshotPath)
                                .build()
                );



            } else {

                test.pass(message);
            }

        } catch (Exception e) {

            test.warning("Screenshot attachment failed: " + e.getMessage());
            test.pass(message);
        }
    }

    private void logFail(ExtentTest test, String message) {

        String screenshotPath = TakeScreenshot();

        try {

            if (screenshotPath != null) {

                test.fail(
                        message,
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(screenshotPath)
                                .build()
                );

            } else {

                test.fail(message);
            }

        } catch (Exception e) {

            test.warning("Screenshot attachment failed: " + e.getMessage());
            test.fail(message);
        }
    }

    public void isElementPresent(String key) {
        ExtentTest test = currentTest();
        try {
            //get the selector from the properties file using the key
            String selector = getlocator.getProperty(key);
            //check if the element is visible on the page using the selector
            if (page.isVisible(selector)) {
                System.out.println("Element is present: " + key);
               logPass(test, "Element is present: " + key);
            } else {
                System.out.println("Element is not present: " + key);
                logFail(test, "Element is not present: " + key);
            }
        } catch (Exception e) {
            System.out.println("Error while checking element presence: " + e.getMessage());
            logFail(test, "Error while checking element presence: " + e.getMessage());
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
            logPass(test, "Clicked on element: " + elementName);;
        } catch (Exception e) {
            System.out.println("Error while clicking on element: " + e.getMessage());
            logFail(test,
                    "Error while clicking on element: "
                            + elementName + " | " + e.getMessage());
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
            logPass(test, "Entered text '" + text + "' into element: " + elementName);
        } catch (Exception e) {
            System.out.println("Error while entering text into element: " + e.getMessage());
            logFail(test, "Error while entering text into element: " + e.getMessage());
        }


    }

    public void fileUpload(String key, String filePath, String elementName) {
        ExtentTest test = currentTest();
        try {
            FileChooser chooser = page.waitForFileChooser(() -> page.click(getlocator.getProperty(key)));
            chooser.setFiles(Paths.get(filePath));
            logPass(test, "File uploaded successfully to element: " + elementName);

        } catch (Exception e) {
            System.out.println("Error while uploading file to element: " + elementName + ". Error: " + e.getMessage());
            logFail(test, "Error while uploading file to element: " + elementName + ". Error: " + e.getMessage());

        }
    }



}
