package com.zebrunner.carina.demo.gui.pages.onliner;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MobileCatalogPage extends AbstractPage {

    @FindBy(xpath = "//h1[contains(@class,'catalog-form__title')]")
    private ExtendedWebElement pageTitle;

    @FindBy(xpath = "//div[contains(@class,'catalog-form__offers-unit') and .//h3]")
    private List<ExtendedWebElement> products;

    @FindBy(xpath = "//span[text()='Apple']")
    private ExtendedWebElement appleCheckbox;

    @FindBy(xpath = "//li[contains(@class,'catalog-form__checkbox-item_active')]//span[text()='Apple']")
    private ExtendedWebElement activeAppleFilter;

    @FindBy(xpath = "//a[contains(text(),'iPhone 17')]")
    private ExtendedWebElement iphone17Link;

    @FindBy(xpath = "//a[contains(text(),'iPhone 17')]")
    private ExtendedWebElement iphone17Title;

    @FindBy(xpath = "(//span[contains(@class,'catalog-form__description')])[1]")
    private ExtendedWebElement iphone17Price;

    public MobileCatalogPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageOpened() {
        return pageTitle.isVisible();
    }

    public boolean allProductsHaveSameTemplate() {
        for (WebElement product : products) {
            boolean hasTitle =
                    !product.findElements(By.xpath(".//h3")).isEmpty();
            boolean hasImage =
                    !product.findElements(By.xpath(".//img")).isEmpty();
            boolean hasPrice =
                    !product.findElements(
                                    By.xpath(".//*[contains(@class,'huge-additional')]"))
                            .isEmpty();
            if (!(hasTitle && hasImage && hasPrice)) {
                return false;
            }
        }
        return true;
    }

    public void selectApple() {
        appleCheckbox.scrollTo();
        appleCheckbox.click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isAppleFilterApplied() {
        return activeAppleFilter.isVisible();
    }

    public ProductDetailsPage openIphone17() {
        iphone17Link.click();
        return new ProductDetailsPage(getDriver());
    }

    public ProductSummary getIphone17Summary() {
        return new ProductSummary(
                iphone17Title.getText(),
                iphone17Price.getText()
        );
    }
}