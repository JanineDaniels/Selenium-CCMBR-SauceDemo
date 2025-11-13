@smoketest
Feature: Login and E2E Test

  Scenario: E2E Test
    Given The user is on the login page
    When  The user enters "standard_user" and "secret_sauce"
    Then  The user should be able to login
    And   The user sorts the products by "Price (high to low)"
    And   The user adds "Sauce Labs Onesie" to the basket
    And   The user adds "Sauce Labs Backpack" to the basket
    And   The user clicks on the basket
    Then  Verify that the user added the following products successfully:
      | Sauce Labs Onesie   |
      | Sauce Labs Backpack |
    And   The user clicks on "Checkout"
    And   The user enters "John" "Doe" "10147BER" and clicks Continue
    Then  Verify that total price is "Total: $41.02"
    And   The user clicks on "Finish"
    Then  The user is able to see confirmation message "Thank you for your order!"


  Scenario Outline: E2E DDT with Scenario Outline
    Given The user is on the login page
    When  The user enters "<username>" and "<password>"
    Then  The user should be able to login
    And   The user sorts the products by "<filter option>"
    And   The user adds "<item1>" to the basket
    And   The user adds "<item2>" to the basket
    And   The user clicks on the basket
    Then  Verify that the user added the following products successfully:
      | <item1> |
      | <item2> |
    And   The user clicks on "Checkout"
    And   The user enters "<first name>" "<last name>" "<postcode>" and clicks Continue
    Then  Verify that total price is "<total>"
    And   The user clicks on "Finish"
    Then  The user is able to see confirmation message "Thank you for your order!"

    Examples:
      | username      | password     | filter option       | item1                   | item2                    | first name | last name | postcode | total         |
      | standard_user | secret_sauce | Price (high to low) | Sauce Labs Onesie       | Sauce Labs Backpack      | John       | Doe       | 10147BER | Total: $41.02 |
      | standard_user | secret_sauce | Price (low to high) | Sauce Labs Bolt T-Shirt | Sauce Labs Fleece Jacket | Mike       | Smith     | 10147UK  | Total: $71.26 |

@wip
  Scenario: E2E Test2
    Given The user is on the login page
    When  The user enters "standard_user" and "secret_sauce"
    Then  The user should be able to login
    And   The user sorts the products by "Price (high to low)"
    And   The user adds cheapest item
    And   The user adds second costliest item
    And   The user clicks on the basket
    Then  Verify that the user added the following products successfully:
      | Sauce Labs Onesie   |
      | Sauce Labs Backpack |
    And   The user clicks on "Checkout"
    And   The user enters "John" "Doe" "10147BER" and clicks Continue
    Then  Verify that total price is "Total: $41.02"
    And   The user clicks on "Finish"
    Then  The user is able to see confirmation message "Thank you for your order!"