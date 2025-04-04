Feature: Adding products to the cart

 Scenario: Add Golden Sword to the cart
   Given I am on the dinshagna homepage
   When I click on the sikhwedding 
   And I select a Golden Sword 
   And I add it to the cart
   And I view the cart
   Then I should see the Golden Sword in the cart

 Scenario: Add Tega Kirpan to the cart
  Given I am on the dinshagna homepage
   When I click on the Casual Kirpan
   And I select a Tega Kirpan
   And I add item to the cart
   And I view the item in the cart
   Then I should see the Tega Kirpan in the cart

 Scenario: Add BoneHandle to the cart
   Given I am on the dinshagna homepage
    When I click on the Sikh Kirpan
    And I select a BoneHandleKirpan
    And I add item  bone handle to the cart
    And  I view the bonehandle in the cart
    Then I should see the Bone Handle Kirpan in the cart
    
 Scenario: Add Kara To the cart
   Given I am on the dinshagna homepage
   When I click on the Kara
   And I select a SarabLoh Kara
   And I Select the size of Kara
   And I add Sarabloh Kara  to the cart
   And I view the kara in the cart
   Then I should see the Sarabloh kara in the cart      
        
        
        
        
        