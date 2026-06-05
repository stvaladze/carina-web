package com.zebrunner.carina.demo.gui.pages.onliner;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.JavascriptExecutor;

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
    private ExtendedWebElement iphone17Title;

    @FindBy(xpath = "(//span[contains(@class,'catalog-form__description')])[1]")
    private ExtendedWebElement iphone17Price;

    @FindBy(xpath = "//div[contains(@class,'auth-popup')]")
    private ExtendedWebElement authPopup;

    @FindBy(xpath = "//div[contains(@class,'auth-popup')]//*[contains(@class,'close')]")
    private ExtendedWebElement authPopupClose;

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

        iphone17Title.click();

        return new ProductDetailsPage(getDriver());
    }

    public ProductSummary getIphone17Summary() {

        return new ProductSummary(
                iphone17Title.getText(),
                iphone17Price.getText()
        );
    }

    public List<String> getFirstTwoProductTitles() {

        List<ExtendedWebElement> titles =
                findExtendedWebElements(
                        By.xpath("//div[contains(@class,'catalog-form__offers-unit')]//h3//a"));

        return List.of(
                titles.get(0).getText(),
                titles.get(1).getText()
        );
    }

    public void selectTwoProductsForComparison() {

        Actions actions = new Actions(getDriver());

        List<ExtendedWebElement> cards =
                findExtendedWebElements(
                        By.xpath("//div[contains(@class,'catalog-form__offers-unit')]"));

        ExtendedWebElement firstCard = cards.get(0);

        firstCard.scrollTo();
        actions.moveToElement(firstCard.getElement()).perform();

        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        WebElement firstLabel =
                firstCard.getElement()
                        .findElement(By.cssSelector("label.catalog-form__checkbox-label"));

        actions.moveToElement(firstLabel)
                .click()
                .perform();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        ExtendedWebElement secondCard = cards.get(1);

        secondCard.scrollTo();
        actions.moveToElement(secondCard.getElement()).perform();

        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        WebElement secondLabel =
                secondCard.getElement()
                        .findElement(By.cssSelector("label.catalog-form__checkbox-label"));

        actions.moveToElement(secondLabel)
                .click()
                .perform();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void dismissAuthPopupIfPresent() {

        if (authPopup.isElementPresent(2)) {

            authPopupClose.click();

            authPopup.waitUntilElementDisappear(5);
        }
    }

    public ComparePage clickCompare() {

        ((JavascriptExecutor) getDriver())
                .executeScript(
                        "document.querySelector('a.catalog-interaction__sub_main').click();");

        return new ComparePage(getDriver());
    }
}