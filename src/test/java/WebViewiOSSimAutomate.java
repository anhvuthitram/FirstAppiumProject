import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;

import java.util.Set;


public class WebViewiOSSimAutomate {
    public static void main(String[] args) throws Exception {
        AppiumDriver driver = CreateDriverSession.initializeDriver("iOS-Real");
        automate(driver);
    }

    public static void automate(AppiumDriver driver) throws InterruptedException {
        // Click on Web View to navigate to webview section
        driver.findElement(AppiumBy.accessibilityId("Web View")).click();

        // Wait longer for webview to load and get contexts
        Thread.sleep(3000);

        // Get available contexts
        Set<String> contextHandles = ((IOSDriver)driver).getContextHandles();
        System.out.println("Available contexts: " + contextHandles.size());
        for(String contextHandle : contextHandles){
            System.out.println("  - " + contextHandle);
        }

        // Find and switch to WEBVIEW context
        String webviewContext = null;
        for(String context : contextHandles){
            if(context.contains("WEBVIEW")){
                webviewContext = context;
                break;
            }
        }

        System.out.println("Switching to context: " + webviewContext);
        ((IOSDriver) driver).context(webviewContext);

        String h1Text = driver.findElement(By.cssSelector("body > h1")).getText();
        System.out.println("H1 text (CSS): " + h1Text);


        ((IOSDriver) driver).context("NATIVE_APP");
        System.out.println("Switched back to NATIVE_APP");

        driver.findElement(AppiumBy.className("XCUIElementTypeButton")).click();

    }



}
