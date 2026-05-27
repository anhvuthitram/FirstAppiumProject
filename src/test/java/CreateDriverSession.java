import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

public class CreateDriverSession {
    public static AppiumDriver initializeDriver(String platformName) throws MalformedURLException, URISyntaxException {
        //DesiredCapabilities caps = new DesiredCapabilities();
        AppiumDriver driver = null;
        switch(platformName) {
            case "iOS-Sim": {
                String appUrl = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main"
                        + File.separator + "resources" + File.separator + "UIKitCatalog.app";
                XCUITestOptions options = new XCUITestOptions()
                        .setApp(appUrl).setDeviceName("iPhone 16");
                options.setCapability("includeSafariWebViews", true);  // Proper separate call

                 return new IOSDriver(new URI("http://127.0.0.1:4723").toURL(), options);
            }
            case "iOS-Real": {
                String appUrl = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main"
                        + File.separator + "resources" + File.separator + "UIKitCatalog_real.app";
                XCUITestOptions options= new XCUITestOptions()
                        .setPlatformName("iOS")
                        .setDeviceName("iPhone Anh")
                        .setAutomationName("XCUITest")
                        .setUdid("00008120-0001092E0CD8C01E")
                        .setApp(appUrl);

                options.setCapability("includeSafariWebViews", true);  // Proper separate call
                options.setCapability("appium:includeSafariWebViews", true);
                options.setCapability("appium:autoWebview", false);
                options.setCapability("appium:webviewConnectTimeout", 20000);
                return new IOSDriver(new URI("http://127.0.0.1:4723").toURL(), options);

            }
            case "iOS-GM": {
                XCUITestOptions options = new XCUITestOptions()
                        .setDeviceName("iPhone 14")
                        .setBundleId("com.apple.Maps")
                        .autoAcceptAlerts();
                return new IOSDriver(new URI("http://127.0.0.1:4723").toURL(), options);
            }
        }
        return driver;
    }
}
