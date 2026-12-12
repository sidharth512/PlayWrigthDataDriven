package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendReportManger {
    public ExtentSparkReporter htmlReporter;
    public ExtentReports extent;
    public ExtentTest test;

   public ExtentSparkReporter setUpReport(String path){
       htmlReporter=new ExtentSparkReporter(path);
       htmlReporter.config().setEncoding("utf-8");
       htmlReporter.config().setDocumentTitle("Automation Report");
         htmlReporter.config().setReportName("Automation Test Results");
         htmlReporter.config().setTheme(Theme.STANDARD);

         return htmlReporter;


   }
}
