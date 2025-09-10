package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BlogPage;

public class BlogFormTests extends BaseTest {

    // ===== TC-01: Extract and print placeholders =====
    @Test
    public void tc01_extractPlaceholdersDirect() {
        BlogPage blog = new BlogPage(driver, wait);
        blog.open();

        String namePh  = blog.getNamePlaceholder();
        String emailPh = blog.getEmailPlaceholder();

        System.out.println("Name placeholder: "  + namePh);
        System.out.println("Email placeholder: " + emailPh);

        Assert.assertTrue(blog.isEmailDisplayed(), "Email field not found");
    }

    // ===== TC-02: Required field blocks empty submit =====
    @Test
    public void tc02_requiredBlocksEmptySubmit() {
        BlogPage blog = new BlogPage(driver, wait);
        blog.open();

        blog.clickSubmit();

        String actual = blog.waitRequiredErrorExact();
        System.out.println("Error message: " + actual);

        Assert.assertEquals(actual, "This field is required.");
    }

    // ===== TC-03: Invalid email is rejected (site message) =====
    @Test
    public void invalidEmailTest() {
        BlogPage blog = new BlogPage(driver, wait);
        blog.open();

        blog.typeName("Hazem");
        blog.typeEmail("Hazem@@gmai.com");
        blog.clickSubmit();

        String actual = blog.waitInvalidEmailErrorExact();
        System.out.println("Error message: " + actual);

        Assert.assertEquals(actual, "Enter a valid email address.");
    }

    // ===== TC-04: Valid submission shows thanks message =====
    @Test
    public void tc04_validSubmissionShowsThanks() {
        BlogPage blog = new BlogPage(driver, wait);
        blog.open();

        String uniqEmail = "Hazem" + System.currentTimeMillis() + "@gmail.com";

        blog.typeName("Hazem");
        blog.typeEmail(uniqEmail);
        blog.clickSubmit();

        String msg = blog.waitAnyThanksMessageContainsThanks(); // نفس contains(translate(...),'thanks')
        System.out.println("Thanks message: " + msg);

        Assert.assertTrue(msg.toLowerCase().contains("thank"),
                "No thanks message found after valid submission!");
    }
}
