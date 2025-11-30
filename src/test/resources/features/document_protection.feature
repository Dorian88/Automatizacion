# Authors: Dorian Jaramillo, Camilo Arboleda
# Language: en

Feature: Document protection
  As a system administrator, I want documents to be protected so that confidentiality, integrity, and availability are guaranteed.

  Background:
    Given I am logged

  Scenario: Successful access to a protected document
    When I open the document
    Then I can view the document content

  Scenario: Unauthorized access attempt
    When I open the document
    Then I see a notification that access is denied