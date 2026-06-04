package com.zebrunner.carina.demo.gui.pages.onliner;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class CatalogPage extends AbstractPage {

    @FindBy(xpath = "//h1[normalize-space()='Каталог']")
    private ExtendedWebElement title;

    @FindBy(xpath = "//div[contains(@class,'catalog-form__description') and normalize-space()='Телефоны']")
    private ExtendedWebElement mobilePhonesCategory;

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageOpened() {
        return title.isVisible();
    }

    public MobileCatalogPage openMobilePhones() {
        mobilePhonesCategory.click();
        return new MobileCatalogPage(getDriver());
    }
}