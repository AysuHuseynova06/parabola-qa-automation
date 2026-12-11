@ui
Feature: Tələbə qrupları (UI)

  @smoke @positive
  Scenario: PB-1 Tələbə Qrupları səhifəsi menyudan açılır
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    Then I should see the Student Groups page

  @positive
  Scenario: PB-2 Səhifədə idarəetmə elementləri göstərilir
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    Then I should see the create button and the category selector

  @positive
  Scenario: PB-4 Kateqoriya siyahısının seçimləri göstərilir
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I open the category selector
    Then I should see category options

  @smoke @positive
  Scenario: PB-5 Yeni qrup üçün ad daxil etmə pəncərəsi açılır
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I click the create group button
    Then I should see the new group popup

  @smoke @positive
  Scenario: PB-6 Yeni qrup düzgün adla yaradılır
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I click the create group button
    And I enter a unique group name
    And I confirm the popup
    Then I should see the group created success message
    When I close the success popup

  @negative
  Scenario: PB-7 Boş adla qrup yaradılmasına cəhd
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I remember the total group count
    And I click the create group button
    Then I should see the new group popup
    When I enter group name ""
    And I confirm the popup
    Then the total group count should be unchanged

  @positive
  Scenario: PB-8 Yeni qrup pəncərəsi imtina ilə bağlanır
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I click the create group button
    And I cancel the popup
    Then the popup should be closed

  @negative
  Scenario: PB-12 Şagird hesabında Tələbə Qrupları menyusu göstərilmir
    Given I open the login page
    When I login as "student"
    Then I should be logged in
    Then I should not see the Student Groups menu item


  @positive
  Scenario: PB-49 Şagird hesabı ilə "Qrupa Üzv Ol" bölməsinə baxış
    Given I open the login page
    When I login as "student"
    Then I should be logged in
    When I open the Join Group section from the menu
    Then I should see the group code field and the send button

  @negative
  Scenario: PB-50 Müəllim hesabı ilə "Qrupa Üzv Ol" bölməsinə baxış
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    Then I should not see the Join Group menu item

  @positive
  Scenario: PB-51 Kod sahəsinə kiçik hərflə kod yazılması
    Given I open the login page
    When I login as "student"
    Then I should be logged in
    When I open the Join Group section from the menu
    And I type "abcd2345" in the group code field
    Then the group code field should contain "ABCD2345"

  @positive
  Scenario: PB-52 Kod sahəsinə xüsusi simvollarla kod yazılması
    Given I open the login page
    When I login as "student"
    Then I should be logged in
    When I open the Join Group section from the menu
    And I type "AB-CD#23!" in the group code field
    Then the group code field should contain "ABCD23"

  @positive
  Scenario: PB-53 Kod sahəsinə 8 simvoldan uzun kod yazılması
    Given I open the login page
    When I login as "student"
    Then I should be logged in
    When I open the Join Group section from the menu
    And I type "ABCDEFGH23" in the group code field
    Then the group code field should contain "ABCDEFGH"

  @negative
  Scenario: PB-54 8 simvoldan qısa kodla sorğu göndərməyə cəhd
    Given I open the login page
    When I login as "student"
    Then I should be logged in
    When I open the Join Group section from the menu
    And I type "ABC123" in the group code field
    And I click the send request button
    Then I should see the join group warning "Qrup kodu 8 simvol olmalıdır"
    When I close the join group warning

  @negative
  Scenario: PB-55 Boş kodla sorğu göndərməyə cəhd
    Given I open the login page
    When I login as "student"
    Then I should be logged in
    When I open the Join Group section from the menu
    And I click the send request button
    Then I should see the join group warning "Qrup kodu 8 simvol olmalıdır"
    When I close the join group warning


  @negative
  Scenario: PB-35 Boş e-poçt ilə tələbə əlavə etməyə cəhd
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I click the add students to group button
    Then I should see the add students popup
    When I select the first group in the add students popup
    And I click the add students submit button
    Then the add students popup should stay open

  @positive
  Scenario: PB-36 Tələbə əlavə etməkdən "Ləğv et" ilə imtina
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I click the add students to group button
    Then I should see the add students popup
    When I click the add students cancel button
    Then the add students popup should be closed


  Scenario: PB-30 Heç bir qrupun yaradılmadığı tarix ilə axtarış
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I choose the search category "Tarix"
    And I search groups for "01.01.2000"
    Then I should see the groups list text "Axtarışa uyğun nəticə tapılmadı"

  @positive
  Scenario: PB-31 Səhifələmə düymələri ilə səhifələr arasında uğurlu keçid
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    And I click the next page button
    Then the groups counter should show page 2
    When I click the previous page button
    Then the groups counter should show page 1
    When I go to page 2
    Then the groups counter should show page 2

  @negative
  Scenario: PB-32 Birinci və son səhifədə "Əvvəlki" və "Növbəti" düymələri
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    Then the previous page button should be disabled
    When I go to the last page
    Then the next page button should be disabled

  @positive
  Scenario: PB-33 50 və 51 qrup sərhədində səhifələmə
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in
    When I open the Student Groups page from the menu
    Then the first page should contain 50 group rows
    And the last page should contain the remaining group rows