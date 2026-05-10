@CartFeature
Feature: Cart functionality in DemoBlaze

  Background:
    Given user opens DemoBlaze website for cart

  @AddSingleProduct
  Scenario: Add a single product to cart
    When user selects product "Samsung galaxy s6"
    And user clicks on Add to cart
    Then product "Samsung galaxy s6" should be added to cart

  @AddMultipleProducts
  Scenario: Add multiple products to cart
    When user selects product "Samsung galaxy s6"
    And user clicks on Add to cart
    And user navigates back to homepage
    And user selects product "Nokia lumia 1520"
    And user clicks on Add to cart
    Then both products should be present in cart

  @ViewCart
  Scenario: View cart items
    When user selects product "Sony xperia z5"
    And user clicks on Add to cart
    And user navigates to cart page
    Then user should see product "Sony xperia z5" in cart

  @RemoveProduct
  Scenario: Remove product from cart
    Given user has added product "Dell i7 8gb" to cart
    When user navigates to cart page
    And user deletes the product "Dell i7 8gb"
    Then product "Dell i7 8gb" should be removed from cart

  @EmptyCart
  Scenario: Verify cart is empty
    Given user has added product "MacBook Pro" to cart
    And user navigates to cart page
    When user deletes all products from cart
    Then cart should be empty