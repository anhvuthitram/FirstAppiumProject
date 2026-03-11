import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class CreateDriverSessionUsingOptions {
    public static void main (String[] args) throws MalformedURLException {
        String appUrl = System.getProperty("user.dir")+ File.separator+"src"+File.separator+"main"
                +File.separator+"resources"+File.separator+"UIKitCatalog.app";
        XCUITestOptions options= new XCUITestOptions()
                //.setPlatformName("iOS")
                //.setDeviceName("iPhone Anh")
                //.setAutomationName("XCUITest")
                //.setUdid("00008120-0001092E0CD8C01E")
                .setApp(appUrl);

        AppiumDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);

        System.out.println("Session created: " + driver.getSessionId());

    }
}

