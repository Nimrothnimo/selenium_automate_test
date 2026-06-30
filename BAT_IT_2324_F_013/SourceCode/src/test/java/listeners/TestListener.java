package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.ExtentManager;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Set;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getReport();
    ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        createReportFolder();
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();

        // This creates a simple TestNG style report inside test-output folder.
        // It is useful when IntelliJ disables TestNG default reports.
        generateIndexReport(context);
        generateEmailableReport(context);
    }

    private void createReportFolder() {
        File folder = new File("test-output");
        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    private void generateIndexReport(ITestContext context) {
        StringBuilder html = new StringBuilder();

        int passed = context.getPassedTests().size();
        int failed = context.getFailedTests().size();
        int skipped = context.getSkippedTests().size();
        int total = passed + failed + skipped;

        html.append("<!DOCTYPE html>");
        html.append("<html><head><meta charset='UTF-8'>");
        html.append("<title>TestNG Report</title>");
        html.append("<style>");
        html.append("body{font-family:Arial, sans-serif;margin:30px;background:#f7f7f7;}");
        html.append("h1{color:#222;} h2{color:#333;}");
        html.append(".box{background:white;padding:20px;border-radius:8px;margin-bottom:20px;box-shadow:0 0 8px #ddd;}");
        html.append("table{width:100%;border-collapse:collapse;background:white;}");
        html.append("th,td{border:1px solid #ccc;padding:10px;text-align:left;}");
        html.append("th{background:#333;color:white;}");
        html.append(".pass{color:green;font-weight:bold;}");
        html.append(".fail{color:red;font-weight:bold;}");
        html.append(".skip{color:orange;font-weight:bold;}");
        html.append("</style></head><body>");

        html.append("<h1>TestNG Report</h1>");
        html.append("<div class='box'>");
        html.append("<h2>Suite: ").append(escape(context.getSuite().getName())).append("</h2>");
        html.append("<p><b>Test Name:</b> ").append(escape(context.getName())).append("</p>");
        html.append("<p><b>Total Tests:</b> ").append(total).append("</p>");
        html.append("<p><b>Passed:</b> <span class='pass'>").append(passed).append("</span></p>");
        html.append("<p><b>Failed:</b> <span class='fail'>").append(failed).append("</span></p>");
        html.append("<p><b>Skipped:</b> <span class='skip'>").append(skipped).append("</span></p>");
        html.append("</div>");

        html.append("<div class='box'>");
        html.append("<h2>Test Results</h2>");
        html.append("<table>");
        html.append("<tr><th>Status</th><th>Test Method</th><th>Class</th><th>Error Message</th></tr>");

        addResults(html, context.getPassedTests().getAllResults(), "PASS");
        addResults(html, context.getFailedTests().getAllResults(), "FAIL");
        addResults(html, context.getSkippedTests().getAllResults(), "SKIP");

        html.append("</table>");
        html.append("</div>");

        html.append("<p>Generated automatically after TestNG execution.</p>");
        html.append("</body></html>");

        writeFile("test-output/index.html", html.toString());
    }

    private void generateEmailableReport(ITestContext context) {
        StringBuilder html = new StringBuilder();

        int passed = context.getPassedTests().size();
        int failed = context.getFailedTests().size();
        int skipped = context.getSkippedTests().size();
        int total = passed + failed + skipped;

        html.append("<!DOCTYPE html>");
        html.append("<html><head><meta charset='UTF-8'>");
        html.append("<title>Emailable TestNG Report</title>");
        html.append("<style>");
        html.append("body{font-family:Arial, sans-serif;margin:20px;}");
        html.append("table{border-collapse:collapse;width:100%;}");
        html.append("th,td{border:1px solid #999;padding:8px;}");
        html.append("th{background:#eeeeee;}");
        html.append("</style></head><body>");

        html.append("<h2>SauceDemo Automation Test Report</h2>");
        html.append("<table>");
        html.append("<tr><th>Total</th><th>Passed</th><th>Failed</th><th>Skipped</th></tr>");
        html.append("<tr><td>").append(total).append("</td><td>").append(passed).append("</td><td>")
                .append(failed).append("</td><td>").append(skipped).append("</td></tr>");
        html.append("</table><br>");

        html.append("<table>");
        html.append("<tr><th>Status</th><th>Test Method</th><th>Class</th></tr>");

        addSimpleResults(html, context.getPassedTests().getAllResults(), "PASS");
        addSimpleResults(html, context.getFailedTests().getAllResults(), "FAIL");
        addSimpleResults(html, context.getSkippedTests().getAllResults(), "SKIP");

        html.append("</table>");
        html.append("</body></html>");

        writeFile("test-output/emailable-report.html", html.toString());
    }

    private void addResults(StringBuilder html, Set<ITestResult> results, String status) {
        for (ITestResult result : results) {
            String statusClass = status.equals("PASS") ? "pass" : status.equals("FAIL") ? "fail" : "skip";
            String errorMessage = "";

            if (result.getThrowable() != null) {
                errorMessage = result.getThrowable().getMessage();
            }

            html.append("<tr>");
            html.append("<td class='").append(statusClass).append("'>").append(status).append("</td>");
            html.append("<td>").append(escape(result.getMethod().getMethodName())).append("</td>");
            html.append("<td>").append(escape(result.getTestClass().getName())).append("</td>");
            html.append("<td>").append(escape(errorMessage)).append("</td>");
            html.append("</tr>");
        }
    }

    private void addSimpleResults(StringBuilder html, Set<ITestResult> results, String status) {
        for (ITestResult result : results) {
            html.append("<tr>");
            html.append("<td>").append(status).append("</td>");
            html.append("<td>").append(escape(result.getMethod().getMethodName())).append("</td>");
            html.append("<td>").append(escape(result.getTestClass().getName())).append("</td>");
            html.append("</tr>");
        }
    }

    private void writeFile(String filePath, String content) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String escape(String text) {
        if (text == null) {
            return "";
        }

        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
