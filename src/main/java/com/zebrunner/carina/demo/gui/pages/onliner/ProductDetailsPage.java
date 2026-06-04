package com.zebrunner.carina.demo.gui.pages.onliner;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends AbstractPage {

    @FindBy(xpath = "//h1[contains(text(),'iPhone 17')]")
    private ExtendedWebElement productTitle;

    @FindBy(xpath = "//h1")
    private ExtendedWebElement title;

    @FindBy(xpath = "//a[contains(@class,'offers-description')]")
    private ExtendedWebElement price;

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageOpened() {
        return productTitle.isVisible();
    }

    public String getTitleText() {
        return title.getText();
    }

    public String getPriceText() {
        return price.getText();
    }
}