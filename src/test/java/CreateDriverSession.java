import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class CreateDriverSession {
    public static void main (String[] args) throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName","iOS");
        caps.setCapability("appium:automationName","XCUITest");
        caps.setCapability("appium:deviceName","iPhone Anh");
        caps.setCapability("appium:udid","00008120-0001092E0CD8C01E");
        //caps.setCapability("appium:bundleId","com.org.anh622.UICatalog");
        String appUrl = System.getProperty("user.dir")+ File.separator+"src"+File.separator+"main"
                +File.separator+"resources"+File.separator+"UIKitCatalog.app";
        caps.setCapability("appium:app",appUrl);

        IOSDriver driver = new IOSDriver(new URL("http://192.168.59.97:4723"), caps);

        System.out.println("Session created: " + driver.getSessionId());
    }


}

