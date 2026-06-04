package com.zebrunner.carina.demo.gui.pages.onliner;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class HomePage extends AbstractPage {

    @FindBy(xpath = "//a[contains(@class,'b-main-navigation__link')]//span[text()='Каталог']")
    private ExtendedWebElement catalogButton;

    public HomePage(WebDriver driver) {
        super(driver);
        setPageAbsoluteURL("https://www.onliner.by");
    }

    public boolean isPageOpened() {
        return catalogButton.isVisible();
    }

    public CatalogPage openCatalog() {
        catalogButton.click();
        return new CatalogPage(getDriver());
    }
}