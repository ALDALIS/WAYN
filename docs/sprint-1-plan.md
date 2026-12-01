# WAYN – Sprint 1 Plan

**Project:** WAYN – Gaza Services & Aid Locator  
**Sprint:** Sprint 1  
**Sprint Duration:** 1 Week  
**Team:** Individual Project  
**Developer:** Jamal Al-Dalis

## 1. Sprint Goal

The goal of Sprint 1 is to establish and test the core functionality of the WAYN Android application, allowing users to access their accounts, browse essential services, select their region, and view service information stored in Firebase Firestore.

## 2. Sprint Backlog

| ID | Task | Priority | Status |
|---|---|---|---|
| S1-01 | Implement user registration using Firebase Authentication. | High | Completed |
| S1-02 | Implement user login and logout. | High | Completed |
| S1-03 | Implement password reset functionality. | High | Completed |
| S1-04 | Create the user profile screen. | High | Completed |
| S1-05 | Design the main screen and service categories. | High | Completed |
| S1-06 | Implement water service selection (drinking and salty water). | High | Completed |
| S1-07 | Implement aid and package categories. | High | Completed |
| S1-08 | Implement regional selection. | High | Completed |
| S1-09 | Connect service listings to Firebase Firestore. | High | Implemented – Testing Required |
| S1-10 | Display service details and handle empty results. | High | Implemented – Testing Required |
| S1-11 | Test the application on an Android device. | High | Pending Final Testing |
| S1-12 | Upload the project source code to GitHub. | High | In Progress |

## 3. Sprint Activities

### Planning
- Identify the main application requirements.
- Select the essential features for the first sprint.
- Organize tasks according to priority.

### Development
- Build the Android application using Java.
- Design the user interface in Arabic.
- Integrate Firebase Authentication and Firestore.
- Implement navigation between application screens.

### Testing
- Test registration and login.
- Test password reset and logout.
- Verify that profile information loads correctly.
- Test service selection and regional filtering.
- Verify Firestore data retrieval and error handling.

### Review
- Review completed features.
- Identify incomplete tasks.
- Record issues that need further development.

## 4. Expected Sprint Deliverables

1. A functional Android application.
2. User registration and authentication.
3. User profile management.
4. Main service browsing interface.
5. Aid and package categories.
6. Regional service selection.
7. Firebase Firestore integration.
8. Updated project source code on GitHub.

## 5. Acceptance Criteria

The sprint is considered successful when:

- Users can register and log in.
- Users can access and log out of their profiles.
- Users can browse the available service categories.
- Users can select a region.
- Service listings can retrieve matching records from Firestore.
- The application handles empty results and connection errors.
- The application builds successfully and runs on an Android device.

## 6. Risks and Challenges

| Risk | Mitigation |
|---|---|
| Internet connection problems | Display clear error messages and handle failed requests. |
| Missing or outdated service information | Use trusted sources and record update information. |
| Firebase configuration issues | Verify Firebase configuration and database rules. |
| Limited development time | Focus on essential MVP features first. |

## 7. Sprint Outcome

The core WAYN application structure and major user-facing features have been implemented. Firebase Authentication and the user profile have been tested successfully. Firestore service listing functionality has been implemented and requires final testing with service records.

Map integration, offline maps, notifications, and service-provider submissions are planned for future development.

## 8. Definition of Done

A task is considered complete when:

- Its functionality has been implemented.
- It works as expected.
- Relevant errors are handled.
- Testing has been performed.
- Changes have been saved in the GitHub repository.
