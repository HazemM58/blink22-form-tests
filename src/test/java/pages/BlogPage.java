package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BlogPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // نفس اللواقط اللي استخدمتها في كودك
    private final By FORM      = By.tagName("form");
    private final By FULLNAME  = By.id("fullname");
    private final By EMAIL     = By.id("email");
    private final By SUBMIT    = By.id("_form_5_submit");

    // رسائل مطابقة "حرفيًا" زي ما عامل
    private final By REQUIRED_ERR = By.xpath("//*[text()='This field is required.']");
    private final By INVALID_ERR  = By.xpath("//*[text()='Enter a valid email address.']");

    // في TC-04 أنت بتستخدم contains + translate لكلمة thanks (case-insensitive)
    private final By THANKS_ANY =
            By.xpath("//*[contains(translate(text(),'THANK','thank'),'thanks')]");

    public BlogPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait   = wait;
    }

    public void open() {
        driver.get("https://blink22.com/blog");
        wait.until(ExpectedConditions.presenceOfElementLocated(FORM));
    }

    // =========== عناصر الحقول ===========
    public String getNamePlaceholder() {
        WebElement name = driver.findElement(FULLNAME);
        return name.getAttribute("placeholder");
    }

    public String getEmailPlaceholder() {
        WebElement email = driver.findElement(EMAIL);
        return email.getAttribute("placeholder");
    }

    public boolean isEmailDisplayed() {
        try {
            return driver.findElement(EMAIL).isDisplayed();
        } catch (NoSuchElementException ex) {
            return false;
        }
    }

    public void typeName(String text) {
        WebElement name = driver.findElement(FULLNAME);
        name.clear();
        name.sendKeys(text);
    }

    public void typeEmail(String text) {
        WebElement email = driver.findElement(EMAIL);
        email.clear();
        email.sendKeys(text);
    }

    public void clickSubmit() {
        driver.findElement(SUBMIT).click();
    }

    // =========== رسائل الحالة ===========
    public String waitRequiredErrorExact() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(REQUIRED_ERR));
        return el.getText();
    }

    public String waitInvalidEmailErrorExact() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(INVALID_ERR));
        return el.getText();
    }

    public String waitAnyThanksMessageContainsThanks() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(THANKS_ANY));
        return el.getText();
    }
}
