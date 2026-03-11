import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.URL;

public class FetchElementAttribute {
    public static void main(String[] args) throws Exception {
        String appUrl = System.getProperty("user.dir")+ File.separator+"src"+File.separator+"main"
                +File.separator+"resources"+File.separator+"UIKitCatalog.app";
        XCUITestOptions options= new XCUITestOptions()
                .setApp(appUrl);
        AppiumDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);

        By accessibility = AppiumBy.accessibilityId("Activity Indicators");
        System.out.println("text: "+ driver.findElement(accessibility).getText());
        System.out.println("label: "+ driver.findElement(accessibility).getAttribute("label"));
        //System.out.println(driver.findElement(accessibility).getAttribute("checked"));
        System.out.println("enabled: "+driver.findElement(accessibility).getAttribute("enabled"));
        System.out.println("selected: "+driver.findElement(accessibility).getAttribute("selected"));
        System.out.println("visible: "+driver.findElement(accessibility).getAttribute("visible"));

        System.out.println("enabled: "+driver.findElement(accessibility).isEnabled());
        System.out.println("selected: "+driver.findElement(accessibility).isSelected());
        System.out.println("displayed: "+driver.findElement(accessibility).isDisplayed());

        driver.quit();
    }
}
