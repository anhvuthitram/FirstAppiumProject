import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.io.File;
import java.net.URL;


public class ElementBasicActions {

    public static void main(String[] args) throws Exception {
        String appUrl = System.getProperty("user.dir")+ File.separator+"src"+File.separator+"main"
                +File.separator+"resources"+File.separator+"UIKitCatalog.app";
        XCUITestOptions options= new XCUITestOptions()
                .setApp(appUrl);
        AppiumDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);

        By textFields = AppiumBy.accessibilityId("Text Fields");
        driver.findElement(textFields).click();

        By editText = AppiumBy.xpath("(//XCUIElementTypeTextField)[1]");

        WebElement el = driver.findElement(editText);
        el.sendKeys("my text");
        Thread.sleep(3000);
        el.clear();
        Thread.sleep(3000);

        driver.quit();
    }
}

// click, sendKeys, clear
