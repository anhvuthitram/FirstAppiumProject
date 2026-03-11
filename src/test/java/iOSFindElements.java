import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;


import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;


public class iOSFindElements{
    public static void main(String[] args) throws MalformedURLException {
        String appUrl = System.getProperty("user.dir")+ File.separator+"src"+File.separator+"main"
                +File.separator+"resources"+File.separator+"UIKitCatalog.app";
        XCUITestOptions options= new XCUITestOptions()
                .setApp(appUrl);

        AppiumDriver driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);

/*        WebElement myElement = driver.findElement(AppiumBy.accessibilityId("Activity Indicators"));
        System.out.println(myElement.getText());
        myElement = driver.findElement(AppiumBy.className("XCUIElementTypeStaticText"));
        System.out.println(myElement.getText());
        myElement = driver.findElement(AppiumBy.id("Activity Indicators"));
        System.out.println(myElement.getText());
        myElement = driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"Activity Indicators\"]"));
        System.out.println(myElement.getText());*/

        List<WebElement> myElement = driver.findElements(AppiumBy.iOSNsPredicateString("name == \"UIKitCatalog\"  "));
        for(int i=0 ; i< myElement.size();i++) {
            String name = myElement.get(i).getTagName();
            System.out.println(name);
        }

/*         WebElement myElement1 = driver.findElement(AppiumBy.tagName("XCUIElementTypeStaticText"));
        System.out.println(myElement1.getText());*/
        driver.quit();
    }
}
