package com.lexisnexis.risk.a1.pages;

import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class MapPage extends BasePage {

    public MapPage(WebDriver pDriver, ExtentReport plogger){
        driver=pDriver;
        logger=plogger;
        PageFactory.initElements(driver, this);
    }

/***************************************************************
     * Start element locators
     *******************************************************************/

@FindBy(xpath = "//div[contains(@class,'map-container')]")
private WebElement mapContainer;





/*******************************************************
     * End element locators
     *******************************************************************/


    public boolean isMapContainerDisplayed(){
        waitForElementToAppearEle(mapContainer,15);
        boolean isMapDisplayed = isElementDisplayed(mapContainer, "Map Container");
        if (isMapDisplayed) {
            logPass("Map is displayed.");
            return true;
        } else {
            logFail("Map is not displayed.");
            return false;
        }
    }

    public boolean areEventLayersDisplayed() {
        String[] expectedItems = {
                "Homicide / Manslaughter", "Attempted Homicide", "Death Investigation", "Sexual Assault", "Sexual Offense",
                "Robbery - Commercial", "Robbery - Individual", "Assault - Aggravated", "Assault - Simple", "Burglary - Commercial" ,
                "Burglary - Residential","Theft","Fraud / Forgery","Shoplifting","Theft - Other","Motor Vehicle Theft","Burglary from Motor Vehicle",
                "Arson","Driving Under the Influence (DUI)","Alcohol Violation","Drugs / Narcotics Violation","Disorderly Conduct","Traffic Incident",
                "Vandalism","Weapons Violation","All Other - Non-Criminal","All Other - Criminal","Family Offense","Field Interview","Harassment / Intimidation",
                "Kidnapping / Human Trafficking","Missing Person / Runaway","Trespassing","Civil / Court Violation","Citation / Summons"};

        boolean allDisplayed = true;

        for (String item : expectedItems) {
            List<WebElement> elements = driver.findElements(By.xpath(
                    "//label[contains(@class,'label') and contains(text(),'"+item+"')]"
            ));
            boolean isDisplayed = elements.stream().anyMatch(WebElement::isDisplayed);
            if (isDisplayed) {
                logPass(item + " is displayed");
            } else {
                logFail(item + " is NOT displayed");
                allDisplayed = false;
            }
        }
        return allDisplayed;
    }

    public boolean areCFSLayersDisplayed() {
        String[] expectedItems = {
                "Robbery", "Assault / Battery", "Burglary of Structure", "911 Hang-Up / Open Line", "Theft",
                "Burglary of Vehicle", "Motor Vehicle Theft", "Arson", "Fraud / Forgery", "Suspicious Activity",
                "Alarm Call", "Animal Call", "Vandalism", "Disturbance", "Domestic Dispute", "Shots Fired",
                "Harassment", "Indecent Activity / Sex Offense", "Building or Area Check", "Accident - Fatality",
                "Accident - Injury", "Accident - Non-Injury", "Recovered Property", "Drug / Narcotic Violation",
                "Weapons Violation", "Field interview", "Traffic Stop", "Noise Complaint", "Fire or Fireworks",
                "Ordinance or Code Violation", "Motorist Assist", "Civil / Court", "Medical / Check Welfare",
                "All Other", "Abuse / Neglect", "Alcohol Violation", "Assist Other Agency", "Death Investigation",
                "Kidnap / Trafficking", "Missing Person / Runaway", "Parking Complaint", "Shoplifting",
                "Traffic Accident", "Traffic Incident", "Trespassing"
        };

        boolean allDisplayed = true;

        for (String item : expectedItems) {
            List<WebElement> elements = driver.findElements(By.xpath(
                    "//label[contains(@class,'label') and contains(text(),'"+item+"')]"
            ));
            boolean isDisplayed = elements.stream().anyMatch(WebElement::isDisplayed);
            if (isDisplayed) {
                logPass(item + " is displayed");
            } else {
                logFail(item + " is NOT displayed");
                allDisplayed = false;
            }
        }
        return allDisplayed;
    }

    public boolean areOffendersLayersDisplayed() {
        String[] expectedItems = {
                "Sex Offender", "Gang Member", "Other Offender", "Prolific Offender",
                "Warrant / Wanted", "Probationer / Parolee", "Arrestee / Inmate"
        };

        boolean allDisplayed = true;

        for (String item : expectedItems) {
            List<WebElement> elements = driver.findElements(By.xpath(
                    "//label[contains(@class,'label') and contains(text(),'"+item+"')]"
            ));
            boolean isDisplayed = elements.stream().anyMatch(WebElement::isDisplayed);
            if (isDisplayed) {
                logPass(item + " is displayed");
            } else {
                logFail(item + " is NOT displayed");
                allDisplayed = false;
            }
        }
        return allDisplayed;
    }

    public boolean areMapTabsDisplayed(){
        String[] expectedItems = {
                "Map filter", "Map options", "External layers"
        };

        boolean allDisplayed = true;

        for (String item : expectedItems) {
            List<WebElement> elements = driver.findElements(By.xpath(
                    "//div[@role='tab']//span[@class='mdc-tab__text-label' and contains(text(),'"+item+"')]"
            ));
            boolean isDisplayed = elements.stream().anyMatch(WebElement::isDisplayed);
            if (isDisplayed) {
                logPass(item + " tab is displayed");
            } else {
                logFail(item + " tab is NOT displayed");
                allDisplayed = false;
            }
        }
        return allDisplayed;
    }




}
