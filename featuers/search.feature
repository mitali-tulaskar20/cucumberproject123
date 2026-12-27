Feature: Search Functionality for TutorialsNinja Website

  As a user of the TutorialsNinja website
  He should be able to search for products
  So that he can view the available products

  Background:
    Given user is on the TutorialsNinja home page

  Scenario: To verify Successful search with valid product name
    When user enters a valid product name in the search box
    And user clicks on the search button
    Then user should get relevant search results
    When user clicks on add to cart button
    Then product should be added to cart successfully