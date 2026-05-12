package tests;

import base.BaseTest;

import listeners.TestListener;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utils.BrokenLinkUtil;

import java.util.List;

@Listeners(TestListener.class)

public class BrokenLinkTest extends BaseTest {

    @Test
    public void checkBrokenLinks() {

        // Get all links
        List<WebElement> links =
                driver.findElements(
                        By.tagName("a")
                );

        System.out.println(
                "Total Links Found: "
                        + links.size()
        );

        for(WebElement link : links) {

            String url =
                    link.getAttribute("href");

            // Skip null links
            if(url == null ||
                    url.isEmpty()) {

                continue;
            }

            // Check Response Code
            int responseCode =
                    BrokenLinkUtil
                            .getResponseCode(url);

            // Print Result
            if(responseCode >= 400) {

                System.out.println(
                        "BROKEN LINK: "
                                + url
                                + " | Response Code: "
                                + responseCode
                );

            } else {

                System.out.println(
                        "VALID LINK: "
                                + url
                                + " | Response Code: "
                                + responseCode
                );
            }
        }
    }
}