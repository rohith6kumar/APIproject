@tc7
Feature: Create Order via Frontend and Get Order Details via Backend

  This feature validates that a user can successfully place an order via the frontend (Web UI)
  and later retrieve the full and specific order details through backend APIs.

  @frontend @order
  Scenario Outline: Place Order through Web Application and Save Order Number

    Given User is on the OMR Branch hotel page
    When User logs in with "<userName>" and "<password>"
    Then User should see welcome message "Welcome Rohith"
    When User searches for a product using keyword "Nuts"
    And User selects product with name containing "Happilo 100% Natural Premium California Almonds | Premium Badam Giri" and adds the selected product to the cart
    And User adds a new address "<address_type>","<first_name>","<last_name>","<mobile>","<apartment>","<address>","<state>","<city>","<zipcode>"
    And User enters payment details using "<cardType>" card
      | Select card | cardNo           | CardName      | month | year | cvv |
      | Visa        | 5555555555552222 | Rohith     | March | 2028 | 123 |
      | Mastercard  | 5555555555554444 | Rohith     | March | 2028 | 123 |
      | Amex        | 5555555555550000 | Rohith     | March | 2028 | 123 |
      | Discover    | 5555555555556666 | Rohith     | March | 2028 | 123 |
    Then User logs in with "<userName>" and "<password>" and verify the text containing "Order Details" and Save the generated Order number

    Examples:
      | userName | password | first_name | last_name | mobile     | apartment | state | city | country | zipcode | address | address_type | cardType   |
      | 18a123rohithkumar@gmail.com | Rohith@2000 | Rohith       | Kumar       | 7200487355 | No 33  | 35 | Chennai | India  | 600001  | 31st Street | Home |  debit_card  |


  @Login1
  Scenario: Get User logtoken from login endpoint
    Given User adds required login headers
    When User adds basic authentication for login
    And User sends "POST" request to the login endpoint
    Then User should verify the status code is 200
    And User should verify the login response body contains firstName "Rohith" and save the logtoken


  Scenario: Retrieve All Orders via API
    Given User adds header and bearer token for get all orders
    When User sends "GET" request to all orders endpoint
    Then User should verify the status code is 200
    And Verify the get all orders response message is "OK" and Save the latest order id

  Scenario: Retrieve Specific Order Details via API
    Given User adds header and bearer token for get specific order
    When User provides order id as query parameter
    And User sends "GET" request to specific order endpoint
    Then User should verify the status code is 200
    And Verify the get order response message is "OK"
    And Verify the product name in order is "Happilo 100% Natural Premium California Almonds | Premium Badam Giri"
