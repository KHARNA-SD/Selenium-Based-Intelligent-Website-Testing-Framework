package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                            "reports/AutomationReport.html"
                    );

            reporter.config().setReportName(
                    "AutoQAPro Test Report"
            );

            reporter.config().setDocumentTitle(
                    "Automation Execution Report"
            );

            extent = new ExtentReports();

            extent.attachReporter(reporter);
        }

        return extent;
    }
}