package com.zebrunner.carina.demo.gui.pages.onliner;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.stream.Collectors;

import java.util.List;
import java.util.stream.Collectors;

public class ComparePage extends AbstractPage {

    public ComparePage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageOpened() {
        return getDriver().getCurrentUrl().contains("/compare/");
    }

    public List<String> getComparedProductTitles() {

        List<ExtendedWebElement> titles =
                findExtendedWebElements(By.xpath("//a[contains(@href,'/mobile/')]"));

        System.out.println("Found titles: " + titles.size());

        return titles.stream()
                .map(ExtendedWebElement::getText)
                .peek(System.out::println)
                .collect(Collectors.toList());
    }
}