# Authors: Dorian Jaramillo, Camilo Arboleda
  # Language: en

Feature: As a system administration, I want all documents and access to be protected.
  So that confidentiality, integrity and availability are guaranteed

Scenario: Successful access to a protected document
  Given an "AuthorizedUser" is logged into the system
   And the "AuthorizedUser" is the owner of "ConfidentialDocument.pdf"
   And the "AuthorizedUser" attempts to access "ConfidentialDocument.pdf"
  When the system verifies the user's permissions for the documents
  Then the system confirms that the "AuthorizedUser" has the permissions
   And the system displays the document "ConfidentialDocument.pdf"