package com.qaautomation.tests;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.BrandSelectionPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BrandSelectionTest extends BaseTest {

    @Test
    public void verifyDeliveryModeSelection() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectDeliveryMode();

        Assert.assertTrue(
            brandPage.isDeliveryModeSelected(),
            "Delivery mode was not selected!"
        );
    }

    @Test
    public void verifyPickupModeSelection() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectPickupMode();

        Assert.assertTrue(
            brandPage.isPickupModeSelected(),
            "Pickup mode was not selected!"
        );
    }

    @Test
    public void verifyDeliveryAddressModal() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectDeliveryMode();
        brandPage.selectSubwayBrand();

        Assert.assertTrue(
            brandPage.isDeliveryModalDisplayed(),
            "Delivery address modal was not displayed!"
        );

        brandPage.closeDeliveryModal();
    }

    @Test
    public void verifyPickupOutletDropdown() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectPickupMode();
        brandPage.selectSubwayBrand();

        Assert.assertTrue(
            brandPage.isPickupDropdownDisplayed(),
            "Pickup outlet dropdown was not displayed!"
        );
    }

    @Test
public void verifyPickupCitySelection() {

    BrandSelectionPage brandPage =
        new BrandSelectionPage(driver);

    brandPage.selectPickupMode();
    brandPage.openPickupCityDropdown();
    brandPage.searchPickupCity("Colombo 03");
    brandPage.selectColombo03City();

    Assert.assertTrue(
        brandPage.isColombo03Selected(),
        "Colombo 03 was not selected successfully!"
    );
}

    @Test
    public void verifyAvailableBrandIsEnabled() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectPickupMode();
        brandPage.openPickupCityDropdown();
        brandPage.searchPickupCity("Colombo 03");
        brandPage.selectColombo03City();

        Assert.assertTrue(
            brandPage.isPopeyesBrandEnabled(),
            "Popeyes should be available in Colombo 03!"
        );
    }

    @Test
    public void verifyUnavailableBrandIsDisabled() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectPickupMode();
        brandPage.openPickupCityDropdown();
        brandPage.searchPickupCity("Colombo 03");
        brandPage.selectColombo03City();

        Assert.assertTrue(
            brandPage.isSubwayBrandDisabled(),
            "Subway should be unavailable in Colombo 03!"
        );
    }

}

