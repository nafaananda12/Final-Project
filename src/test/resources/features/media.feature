Feature: Media Library management

  @positive @media @smoke
  Scenario: User opens the Add New Media modal
    Given the user is logged in and on the media library page
    Then the Media Library page is displayed
    When the user clicks the Add New Media button
    Then the Add New Media modal is displayed

  @positive @media @smoke
  Scenario: Add new media
    Given the user is logged in and on the media library page
    When the user uploads a media
    Then the upload is successful

  @negative @media @smoke
  Scenario: Update media with empty media name
    Given the user is logged in and on the media library page
    When the user opens an existing media
    And the user clears the media name
    And the user clicks Save
    Then the error message "Please fill Media Name field" is displayed

  @positive @media @smoke
  Scenario: Update media name
    Given the user is logged in and on the media library page
    When the user opens an existing media
    And the user updates the media name
    And the user clicks Save
    Then the media name is updated successfully

  @positive @media @smoke
  Scenario: Delete media
    Given the user is logged in and on the media library page
    When the user opens an existing media
    And the user clicks Delete Media
    And the user confirms the media deletion
    Then the media is deleted successfully