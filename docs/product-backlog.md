# WAYN – Product Backlog

**Project:** WAYN – Gaza Services & Aid Locator  
**Product Owner:** Jamal Al-Dalis  
**Repository:** https://github.com/ALDALIS/WAYN

## Product Goal

To provide people in Gaza with an organized Android application for browsing essential services and aid information by region and category.

## Product Backlog Items

| ID | User Story | Priority | Acceptance Criteria |
|---|---|---|---|
| US-01 | As a user, I want to create an account so that I can access my profile. | High | User can register with name, email, password, and region. |
| US-02 | As a user, I want to log in so that I can access my account. | High | Valid email and password allow access. Invalid credentials show an error. |
| US-03 | As a user, I want to reset my password if I forget it. | High | A password reset email can be requested. |
| US-04 | As a user, I want to view my profile so that I can see my account information. | High | Profile displays the available name, email, and region. |
| US-05 | As a user, I want to browse essential services so that I can find relevant information. | High | Main screen provides water, gas, community kitchens, and charging categories. |
| US-06 | As a user, I want to choose drinking or salty water so that I can find the correct water service. | High | Both water options open their corresponding service lists. |
| US-07 | As a user, I want to browse aid categories so that I can find relevant assistance. | High | Aid categories are displayed and selectable. |
| US-08 | As a user, I want to select my region so that I can view relevant locations. | High | Region selector provides the supported Gaza regions. |
| US-09 | As a user, I want to view service details so that I can understand the reported availability. | High | Listing displays available name, address, availability, source, and update time. |
| US-10 | As a user, I want to see a clear message when no locations are available. | Medium | Empty results display an informative message. |
| US-11 | As a user, I want to receive clear feedback when data cannot load. | Medium | Connection errors display a readable message. |
| US-12 | As a user, I want to find service locations on a map. | Low | Map displays service locations when map integration is implemented. |
| US-13 | As a user, I want to access saved map data offline. | Low | Selected map data can be accessed without internet, if implemented. |
| US-14 | As a trusted provider, I want to submit or update service information. | Medium | Authorized providers can submit accurate records through a future submission workflow. |
| US-15 | As a user, I want to receive notifications about service updates. | Low | Users receive relevant notifications when the feature is implemented. |

## Priority Definitions

- **High:** Essential for the Minimum Viable Product (MVP).
- **Medium:** Important improvements to usability and reliability.
- **Low:** Future enhancements that can be implemented after the MVP.

## Current Development Status

The following features have been implemented in the current application:

- User registration and login.
- Password reset.
- User profile and logout.
- Main service categories.
- Water service selection.
- Aid category navigation.
- Regional selection.
- Firestore-based service listing.
- Empty-result and error messages.

Map integration, offline maps, provider submissions, and notifications remain future enhancements.

## Definition of Done

A backlog item is considered complete when:

1. The feature is implemented.
2. The feature works as expected.
3. Relevant errors are handled.
4. The feature is tested on an Android device or emulator.
5. The implementation is committed to the GitHub repository.
