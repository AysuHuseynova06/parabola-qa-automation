@ui
Feature: Login

  @smoke @positive
  Scenario: Müəllim düzgün məlumatlarla sistemə daxil olur
    Given I open the login page
    When I login as "teacher1"
    Then I should be logged in

  @smoke @positive
  Scenario: Şagird düzgün məlumatlarla sistemə daxil olur
    Given I open the login page
    When I login as "student"
    Then I should be logged in

  @negative
  Scenario: Yanlış şifrə ilə giriş mümkün olmur
    Given I open the login page
    When I login as "teacher1" with a wrong password
    Then I should stay on the login page

  @negative
  Scenario: Boş sahələrlə giriş mümkün olmur
    Given I open the login page
    When I submit the empty login form
    Then I should stay on the login page