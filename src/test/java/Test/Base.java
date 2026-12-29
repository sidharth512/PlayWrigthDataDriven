package Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.ITest;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import java.io.FileInputStream;
import java.util.Properties;

public class Base {

    private static final int VIEWPORT_WIDTH = 1920;
    private static final int VIEWPORT_HEIGHT = 1080;

    private Browser br;
    public Properties getlocator;
    public Properties pr;
    private FileInputStream fis;
    private Playwright playwright;
    private Page page;
    private ThreadLocal<Playwright> threadLocalPlaywright = new ThreadLocal<>();
    private ThreadLocal<Browser> threadLocalBrowser = new ThreadLocal<>();
    private ThreadLocal<Page> threadLocalPage = new ThreadLocal<>();


    public void loadLocators() {
        //load the properties file for locators
        getlocator = new Properties();

        try {
            fis = new FileInputStream("src/test/resources/locator.properties");
            getlocator.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
        //load the properties file for environment variables
        pr = new Properties();
        try {
            fis = new FileInputStream("src/test/resources/Env.properties");
            pr.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setBrowser(String browserName) {
        //initialize Playwright
        playwright = Playwright.create();
        threadLocalPlaywright.set(playwright);

        if (browserName.equalsIgnoreCase("chrome")) {
            br = getPlaywright().chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false));
//                    .setArgs(java.util.List.of("--start-maximized")));
        } else if (browserName.equalsIgnoreCase("firefox")) {
            br = getPlaywright().firefox().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false));
//                    .setArgs(java.util.List.of("--start-maximized")));
        } else {
            getPlaywright().close();
            threadLocalPlaywright.remove();
            throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }

        threadLocalBrowser.set(br);
    }

    public Playwright getPlaywright() {
        return threadLocalPlaywright.get();
    }

    public Browser getBrowser() {
        return threadLocalBrowser.get();
    }

    public Page getPage() {
        return threadLocalPage.get();
    }

    public void launchUrl(String url) {
        page = getBrowser().newContext(new Browser.NewContextOptions()
                .setViewportSize(VIEWPORT_WIDTH, VIEWPORT_HEIGHT)).newPage();
        threadLocalPage.set(page);
        getPage().navigate(url);
    }

    @BeforeClass
    public void NavigateToBrowser() {
        loadLocators();
        setBrowser(pr.getProperty("browser"));
        launchUrl(pr.getProperty("url"));
    }

    @AfterClass(alwaysRun = true)
    public void tearDownBrowser() {
        Page page = threadLocalPage.get();
        if (page != null) {
            page.context().close();
            threadLocalPage.remove();
        }


    }
}
