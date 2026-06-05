package com.zebrunner.carina.demo.onliner_web;

import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.demo.gui.pages.onliner.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.zebrunner.carina.demo.gui.pages.onliner.CatalogPage;
import com.zebrunner.carina.demo.gui.pages.onliner.MobileCatalogPage;
import com.zebrunner.carina.demo.gui.pages.onliner.ProductDetailsPage;
import com.zebrunner.carina.demo.gui.pages.onliner.ProductSummary;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;
import com.zebrunner.carina.demo.gui.pages.onliner.ComparePage;
import java.util.List;

public class OnlinerCatalogTest implements IAbstractTest {

    @Test
    @MethodOwner(owner = "Suliko Tvaladze")
    public void testOpenHomePage() {

        HomePage page =
                new HomePage(getDriver());

        page.open();

        Assert.assertTrue(
                page.isPageOpened(),
                "Onliner homepage was not opened"
        );


    }

    @Test
    @MethodOwner(owner = "Suliko Tvaladze")
    public void testOpenCatalog() {

        HomePage homePage = new HomePage(getDriver());

        homePage.open();

        CatalogPage catalogPage = homePage.openCatalog();

        Assert.assertTrue(
                catalogPage.isPageOpened(),
                "Catalog page was not opened"
        );
    }

    @Test
    @MethodOwner(owner = "Suliko Tvaladze")
    public void testOpenMobilePhonesPage() {

        HomePage homePage = new HomePage(getDriver());
        homePage.open();

        CatalogPage catalogPage = homePage.openCatalog();

        MobileCatalogPage mobileCatalogPage =
                catalogPage.openMobilePhones();

        Assert.assertTrue(
                mobileCatalogPage.isPageOpened(),
                "Mobile phones page was not opened"
        );
    }

    @Test
    @MethodOwner(owner = "Suliko Tvaladze")
    public void testProductsTemplate() {

        HomePage homePage = new HomePage(getDriver());
        homePage.open();

        CatalogPage catalogPage = homePage.openCatalog();

        MobileCatalogPage mobileCatalogPage =
                catalogPage.openMobilePhones();

        Assert.assertTrue(
                mobileCatalogPage.allProductsHaveSameTemplate(),
                "Products have different template structure"
        );
    }

    @Test
    @MethodOwner(owner = "Suliko Tvaladze")
    public void testFilterApple() {

        HomePage homePage = new HomePage(getDriver());
        homePage.open();

        CatalogPage catalogPage =
                homePage.openCatalog();

        MobileCatalogPage mobileCatalogPage =
                catalogPage.openMobilePhones();

        Assert.assertTrue(
                mobileCatalogPage.isPageOpened(),
                "Mobile phones page was not opened"
        );

        mobileCatalogPage.selectApple();

        Assert.assertTrue(
                mobileCatalogPage.isAppleFilterApplied(),
                "Apple filter was not applied"
        );
    }

    @Test
    @MethodOwner(owner = "Suliko Tvaladze")
    public void testOpenIphone17() {

        HomePage homePage = new HomePage(getDriver());
        homePage.open();

        CatalogPage catalogPage =
                homePage.openCatalog();

        MobileCatalogPage mobileCatalogPage =
                catalogPage.openMobilePhones();

        mobileCatalogPage.selectApple();

        ProductDetailsPage productDetailsPage =
                mobileCatalogPage.openIphone17();

        Assert.assertTrue(
                productDetailsPage.isPageOpened(),
                "iPhone 17 details page was not opened"
        );
    }

    @Test
    @MethodOwner(owner = "Suliko Tvaladze")
    public void testIphone17DetailsMatchCatalog() {

        HomePage homePage = new HomePage(getDriver());
        homePage.open();

        CatalogPage catalogPage =
                homePage.openCatalog();

        MobileCatalogPage mobileCatalogPage =
                catalogPage.openMobilePhones();

        mobileCatalogPage.selectApple();

        ProductSummary expected =
                mobileCatalogPage.getIphone17Summary();

        ProductDetailsPage detailsPage =
                mobileCatalogPage.openIphone17();

        Assert.assertEquals(
                detailsPage.getTitleText(),
                expected.getTitle(),
                "Titles are different"
        );

        Assert.assertTrue(
                detailsPage.getPriceText().contains(expected.getPrice()),
                "Prices are different"
        );
    }

    @Test
    @MethodOwner(owner = "Suliko Tvaladze")
    public void testCompareProducts() {

        HomePage homePage = new HomePage(getDriver());
        homePage.open();

        CatalogPage catalogPage =
                homePage.openCatalog();

        MobileCatalogPage mobileCatalogPage =
                catalogPage.openMobilePhones();

        mobileCatalogPage.selectApple();

        List<String> expectedTitles =
                mobileCatalogPage.getFirstTwoProductTitles();

        mobileCatalogPage.selectTwoProductsForComparison();

        ComparePage comparePage =
                mobileCatalogPage.clickCompare();

        Assert.assertTrue(
                comparePage.isPageOpened(),
                "Compare page was not opened"
        );

        List<String> actualTitles =
                comparePage.getComparedProductTitles();

        Assert.assertTrue(
                actualTitles.stream().anyMatch(
                        t -> t.contains(expectedTitles.get(0))),
                "First product is missing on compare page"
        );

        Assert.assertTrue(
                actualTitles.stream().anyMatch(
                        t -> t.contains(expectedTitles.get(1))),
                "Second product is missing on compare page"
        );
    }
}
