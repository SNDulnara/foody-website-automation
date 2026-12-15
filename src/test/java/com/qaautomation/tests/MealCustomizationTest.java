package com.qaautomation.tests;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.BrandSelectionPage;
import com.qaautomation.pages.RestaurantMenuPage;
import com.qaautomation.pages.MealCustomizationPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class MealCustomizationTest extends BaseTest {

    // Navigate to Seafood Box for 01 customization popup
    private MealCustomizationPage openSeafoodBoxCustomization() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectPickupMode();
        brandPage.openPickupCityDropdown();
        brandPage.searchPickupCity("Colombo 03");
        brandPage.selectColombo03City();
        brandPage.selectPopeyesBrand();

        RestaurantMenuPage menuPage =
            new RestaurantMenuPage(driver);

        menuPage.openSeafoodBoxCustomization();

        return new MealCustomizationPage(driver);
    }

    @Test
    public void verifyCustomizationPopupAndProductName() {

        MealCustomizationPage customizationPage =
            openSeafoodBoxCustomization();

        Assert.assertTrue(
            customizationPage.isCustomizationPopupDisplayed(),
            "Customization popup was not displayed!"
        );

        Assert.assertEquals(
            customizationPage.getProductName(),
            "Seafood Box for 01 Customization",
            "Incorrect product name displayed!"
        );
    }

    @Test
    public void verifyMealQuantityAndPriceCalculation() {

        MealCustomizationPage customizationPage =
            openSeafoodBoxCustomization();

        // Verify initial quantity
        Assert.assertEquals(
            customizationPage.getQuantity(),
            "1"
        );

        // Verify initial price
        Assert.assertTrue(
            customizationPage.getTotalPrice().contains("2,000.00")
        );

        // Increase quantity to 2
        customizationPage.increaseQuantity();

        Assert.assertEquals(
            customizationPage.getQuantity(),
            "2",
            "Meal quantity did not increase!"
        );

        Assert.assertTrue(
            customizationPage.getTotalPrice().contains("4,000.00"),
            "Meal price was not updated correctly!"
        );
    }


@Test
public void verifyAddonPriceCalculationWithMealQuantity() {

    MealCustomizationPage customizationPage =
        openSeafoodBoxCustomization();

    // Increase meal quantity to 2
    customizationPage.increaseQuantity();

Assert.assertEquals(
    customizationPage.getQuantity(),
    "2",
    "Meal quantity should be 2!"
);

    // Verify meal price
    Assert.assertEquals(
        customizationPage.getTotalPrice(),
        "Rs 4,000.00",
        "Meal price calculation is incorrect!"
    );

    // Select BBQ Dip (Rs. 250 per meal)
    customizationPage.selectBBQDip();

    // Verify add-on selection
    Assert.assertTrue(
        customizationPage.isBBQDipSelected(),
        "BBQ Dip should be selected!"
    );

    // Verify total: (2 × 2000) + (2 × 250) = 4500
    Assert.assertEquals(
        customizationPage.getTotalPrice(),
        "Rs 4,500.00",
        "Add-on price should be multiplied by meal quantity!"
    );
}

@Test
public void verifyMealQuantityDecreaseAndPriceCalculation() {

    MealCustomizationPage customizationPage =
        openSeafoodBoxCustomization();

    // Increase quantity to 2
    customizationPage.increaseQuantity();

    Assert.assertEquals(
        customizationPage.getQuantity(),
        "2",
        "Meal quantity should increase to 2!"
    );

    // Decrease quantity back to 1
    customizationPage.decreaseQuantity();

    Assert.assertEquals(
        customizationPage.getQuantity(),
        "1",
        "Meal quantity should decrease to 1!"
    );

    // Verify updated price
    Assert.assertEquals(
        customizationPage.getTotalPrice(),
        "Rs 2,000.00",
        "Price should return to the original meal price!"
    );
}

@Test
public void verifyMinimumMealQuantityRestriction() {

    MealCustomizationPage customizationPage =
        openSeafoodBoxCustomization();

    Assert.assertEquals(
        customizationPage.getQuantity(),
        "1",
        "Initial meal quantity should be 1!"
    );

    Assert.assertEquals(
        customizationPage.getTotalPrice(),
        "Rs 2,000.00",
        "Initial meal price should be Rs. 2,000.00!"
    );

    // Verify decrease button is disabled at quantity 1
    // This will be checked in the next step.

    Assert.assertTrue(
    customizationPage.isDecreaseQuantityDisabled(),
    "Decrease quantity button should be disabled at quantity 1!"
);
}

@Test
public void verifySpecialInstructionsCanBeEntered() {

    MealCustomizationPage customizationPage =
        openSeafoodBoxCustomization();

    String instructions = "Please pack the sauce separately.";

    // Enter special instructions
    customizationPage.enterSpecialInstructions(instructions);

    // Verify entered instructions
    Assert.assertEquals(
        customizationPage.getSpecialInstructions(),
        instructions,
        "Special instructions were not entered correctly!"
    );
}

@Test
public void verifySpecialInstructionsCanBeLeftEmpty() {

    MealCustomizationPage customizationPage =
        openSeafoodBoxCustomization();

    Assert.assertEquals(
        customizationPage.getSpecialInstructions(),
        "",
        "Special instructions should be empty by default!"
    );
}

@Test
public void verifyFinalAddToCartButtonIsAvailable() {

    MealCustomizationPage customizationPage =
        openSeafoodBoxCustomization();

    Assert.assertTrue(
        customizationPage.isFinalAddToCartButtonDisplayed(),
        "Final Add to Cart button should be displayed!"
    );

    Assert.assertTrue(
        customizationPage.isFinalAddToCartButtonEnabled(),
        "Final Add to Cart button should be enabled!"
    );
}

@Test
public void verifyAddonSelectionAndDeselectionPriceCalculation() {

    MealCustomizationPage customizationPage =
        openSeafoodBoxCustomization();

    // Verify initial price
    Assert.assertEquals(
        customizationPage.getTotalPrice(),
        "Rs 2,000.00",
        "Initial meal price is incorrect!"
    );

    // Select BBQ Dip
    customizationPage.selectBBQDip();

    Assert.assertTrue(
        customizationPage.isBBQDipSelected(),
        "BBQ Dip should be selected!"
    );

    Assert.assertEquals(
        customizationPage.getTotalPrice(),
        "Rs 2,250.00",
        "Price should increase after selecting BBQ Dip!"
    );

    // Deselect BBQ Dip
    customizationPage.deselectBBQDip();

    Assert.assertFalse(
        customizationPage.isBBQDipSelected(),
        "BBQ Dip should be deselected!"
    );

    Assert.assertEquals(
        customizationPage.getTotalPrice(),
        "Rs 2,000.00",
        "Price should return to the original amount after deselection!"
    );
}

}

