import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class iOSGesture {
    public static void main(String[] args) throws Exception {
        AppiumDriver driver = CreateDriverSession.initializeDriver("iOS");
        sliderGesture(driver);
    }

    public static void swipeGesture(AppiumDriver driver) throws Exception {
        driver.executeScript("mobile: swipe", ImmutableMap.of(
                "direction", "down",
                "velocity", 2500  // Optional: adjust speed as needed
        ));
    }
    public static void swipeGesture1(AppiumDriver driver) throws Exception {
        Map<String, Object> params = new HashMap<>();
        params.put("direction", "up");
        params.put("velocity", 2500); // Optional: adjust speed as needed
        driver.executeScript("mobile: swipe", params);
    }

    public static void swipeGesture2(AppiumDriver driver) throws Exception {
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Activity Indicators"));
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((RemoteWebElement) element).getId());
        params.put("direction", "up");
        params.put("velocity", 2500); // Optional: adjust speed as needed
        driver.executeScript("mobile: swipe", params);
    }

    public static void scrollGesture(AppiumDriver driver) throws Exception {
        // Perform a scroll down gesture using mobile: scroll
        driver.executeScript("mobile: scroll", ImmutableMap.of(
                "direction", "down",
                "velocity", 2500  // Optional: adjust speed as needed
        ));
    }
//https://appium.github.io/appium-xcuitest-driver/latest/reference/execute-methods/
    public static void scrollGesture1(AppiumDriver driver) throws Exception {
        // Scroll to make "Web View" visible (end of page)
        WebElement webViewElement = driver.findElement(AppiumBy.accessibilityId("Web View"));
        driver.executeScript("mobile: scroll", ImmutableMap.of(
                "elementId", ((RemoteWebElement) webViewElement).getId(),
                "toVisible", true,
                "velocity",2500

        ));

        // Scroll to make "Activity Indicators" visible (top of page)
        WebElement activityElement = driver.findElement(AppiumBy.accessibilityId("Activity Indicators"));
        driver.executeScript("mobile: scroll", ImmutableMap.of(
                "elementId", ((RemoteWebElement) activityElement).getId(),
                "toVisible", true,
                "velocity",2500
        ));
    }
    public static void pinchGesture(AppiumDriver driver){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement notNowBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//XCUIElementTypeButton[@name='Not Now']")));
        notNowBtn.click();
        driver.executeScript("mobile: pinch", ImmutableMap.of(
                "scale", 20,
                "velocity", 2.2
                //"elementId", ((RemoteWebElement) e).getId()
        ));

        WebElement element = driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == \"ControlContainerViewController.OverlayView\"`]"));
        driver.executeScript("mobile: pinch", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "scale", 0.05,
                "velocity", -2.2
                //"elementId", ((RemoteWebElement) e).getId()
        ));
    }
    public static void touchAndHold(AppiumDriver driver){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement stepperBtn = driver.findElement(AppiumBy.accessibilityId("Steppers"));
        stepperBtn.click();
        WebElement increaseBtn = driver.findElement(By.xpath("(//XCUIElementTypeButton[@name=\"Increment\"])[1]"));
        driver.executeScript("mobile: touchAndHold", ImmutableMap.of(
                "elementId", ((RemoteWebElement)increaseBtn).getId(),
                "duration", 2.0
        ));
        WebElement decreaseBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//XCUIElementTypeButton[@name=\"Decrement\"])[1]")));
        driver.executeScript("mobile: touchAndHold", ImmutableMap.of(
                "elementId", ((RemoteWebElement)decreaseBtn).getId(),
                "duration", 2.0
        ));
    }
    public static void tapGesture(AppiumDriver driver){
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Steppers"));
        driver.executeScript("mobile: tap", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "x", 0, // Optional: specify x-coordinate for tap
                "y", 0  // Optional: specify y-coordinate for tap
        ));
    }
    public static void pickerWheel(AppiumDriver driver) {
        driver.findElement(AppiumBy.accessibilityId("Picker View")).click();
        WebElement redPickerView = driver.findElement(AppiumBy.iOSNsPredicateString("label == \"Red color component value\""));
        while (!redPickerView.getAttribute("value").equals("95")) {
            driver.executeScript("mobile: selectPickerWheelValue", ImmutableMap.of(
                    "elementId", ((RemoteWebElement) redPickerView).getId(),
                    "order", "next",
                    "offset", 0.15
            ));
        }
        WebElement greenPickerView = driver.findElement(AppiumBy.iOSNsPredicateString("label == \"Green color component value\""));
        while (!greenPickerView.getAttribute("value").equals("150")) {
            driver.executeScript("mobile: selectPickerWheelValue", ImmutableMap.of(
                    "elementId", ((RemoteWebElement) greenPickerView).getId(),
                    "order", "previous",
                    "offset", 0.15
            ));
        }
        WebElement bluePickerView = driver.findElement(AppiumBy.iOSNsPredicateString("label == \"Blue color component value\""));
        while (!bluePickerView.getAttribute("value").equals("135")) {
            driver.executeScript("mobile: selectPickerWheelValue", ImmutableMap.of(
                    "elementId", ((RemoteWebElement) bluePickerView).getId(),
                    "order", "next",
                    "offset", 0.15
            ));
        }
    }
    public static void sliderGesture(AppiumDriver driver) {
        driver.findElement(AppiumBy.accessibilityId("Sliders")).click();

        // Debug: print all sliders found
/*        List<WebElement> sliders = driver.findElements(By.xpath("//XCUIElementTypeSlider"));
        System.out.println("Number of sliders found: " + sliders.size());
        for (int i = 0; i < sliders.size(); i++) {
            System.out.println("Slider " + i + " value: " + sliders.get(i).getAttribute("value"));
        }*/
        WebElement defaultSlider = driver.findElement(
                By.xpath("//XCUIElementTypeOther[1]//following-sibling::XCUIElementTypeCell/XCUIElementTypeSlider")
        );

       System.out.println (defaultSlider.isEnabled());

        WebElement tintedSlider = driver.findElement(
                By.xpath("//XCUIElementTypeOther[2]//following-sibling::XCUIElementTypeCell/XCUIElementTypeSlider")
        );
        tintedSlider.sendKeys("1");

        WebElement customSlider = driver.findElement(
                By.xpath("//XCUIElementTypeOther[3]//following-sibling::XCUIElementTypeCell/XCUIElementTypeSlider")
        );
        customSlider.sendKeys("0.3");

        WebElement minMaxSlider = driver.findElement(
                By.xpath("//XCUIElementTypeOther[4]//following-sibling::XCUIElementTypeCell/XCUIElementTypeSlider")
        );
        minMaxSlider.sendKeys("0.5");

/*        if (!sliders.isEmpty()) {
            sliders.get(0).sendKeys("0");
        } else {
            throw new RuntimeException("No sliders found on the screen!");
        }*/    }
}