Project Proposal: WAYN -- Gaza Services & Aid Locator
Project Type: Native Android Application  
Platform: Android  
Repository: https://github.com/ALDALIS/WAYN  
Prepared by: Jamal Al-Dalis
Student ID: 12021341

---
1. Project Overview
WAYN is an Android application designed to help people in Gaza find
information about essential services and aid in their area. It organizes
service information by region and category, allowing users to browse
relevant locations more easily. The initial scope includes regional
service browsing, aid categories, service details, and user accounts.
2. Problem Statement
People in Gaza may struggle to find timely, organized information about
essential services and aid distribution points. Information can be
scattered across social media, messages, and informal community
channels, making it difficult to search by region or service type. WAYN
provides a structured mobile interface for browsing service information
by region and category.
The usefulness of the application depends on the accuracy and freshness
of the information entered into its database. WAYN does not
independently verify real-world availability; information must come from
trusted sources before being treated as confirmed.
3. Target Users
Primary User Type 1: Residents and Displaced People in Gaza
Description: People who need to locate essential services or aid
information in their current area.
Goals: Find service information by region; browse water, gas,
community kitchens, and charging points; find aid categories; review
addresses and reported availability.
Pain Points: Information is spread across multiple channels;
searching by region takes time; availability details may be unclear
or outdated.
Primary User Type 2: Community Organizations and Information Providers
Description: Trusted community groups or organizations that can
provide service and aid-location information.
Goals: Share structured location information; identify service
category and region; provide sources and update information when it
changes.
Pain Points: Updates are distributed across disconnected
channels; residents may have difficulty finding the latest
information; formats may be inconsistent.
Secondary User Type 3: Volunteers and General Supporters
Description: People helping residents find service and aid
information.
Goals: Search on behalf of residents; direct people to relevant
categories and regions; share WAYN as an information resource.
4. Core Features (Must-Have for MVP)
Regional Service Browsing
Description: Select a region such as Gaza, the Central Area,
Rafah, Nuseirat, Khan Younis, or Al-Maghazi to view matching
service records.
User Benefit: Narrows information to the user's area.
Essential Service Categories
Description: Browse water (drinking or salty), gas,
community kitchens (Takiya), and charging points.
User Benefit: Organizes essential service information into
clear categories.
Aid and Parcel Categories
Description: Browse food parcels, clothing, mattresses and
pillows, blankets, tarpaulins, health parcels, women's supplies,
and children's supplies.
User Benefit: Helps users find aid information relevant to
their needs.
Service Listing Details
Description: Display location name, address, availability
status, information source, and last-updated time when
available.
User Benefit: Gives users context to assess information
before acting on it.
User Registration and Login
Description: Create an account and sign in using email and
password.
User Benefit: Provides an authenticated account experience.
User Profile and Password Recovery
Description: View profile information, log out, and request
password recovery.
User Benefit: Lets users manage access to their account.
5. Additional Features (Nice-to-Have)
Interactive Map: Display service locations when reliable
geographic data and a suitable map solution are available.
Offline Map Access: Evaluate a free offline map option for areas
with limited connectivity.
Community Submissions and Reports: Allow authorized users or
trusted providers to submit information and report outdated records.
Notifications: Notify users when relevant service information
changes.
Advanced Filters: Filter listings by availability, update time,
or more detailed location.
These features are future enhancements and are not represented as
completed core functionality.
6. Technical Stack
Frontend
Native Android application.
Java programming language.
Android XML layouts and Android Views.
Android Studio IDE.
Backend and Data
Firebase Authentication (Email/Password).
Cloud Firestore database.
Separate Firestore collections for user profiles and service
records.
Development Tools
Git and GitHub: https://github.com/ALDALIS/WAYN
Gradle build system.
Android emulator or physical Android device for functional testing.
7. System Architecture
WAYN uses a native Android client connected to Firebase services.
Interaction flow:
`User → Android UI (Java/XML) → Firebase Authentication / Cloud Firestore`
The Android UI receives user actions and displays application
screens.
Firebase Authentication handles email/password registration and
login.
Cloud Firestore stores user profile records and service-location
records.
The service-list screen queries Firestore using the selected service
category and region, then displays matching records.
The current architecture does not include a separate custom REST API
server. Map services, offline routing, and public user-submission
workflows are outside the current core implementation.
8. Project Timeline
The proposed plan follows the six-sprint structure in the course
template. Timing should be adjusted to the actual course schedule and
project progress.
Sprint 1 (Weeks 3--4): Define requirements, establish the
Android project, create initial UI, and implement registration and
login.
Sprint 2 (Weeks 5--6): Connect Firebase Authentication and
Firestore; implement profile display, logout, and password recovery.
Sprint 3 (Weeks 7--8): Implement the main screen, regional
selection, and essential service categories.
Sprint 4 (Weeks 9--10): Implement aid categories and
Firestore-based service listing and filtering.
Sprint 5 (Weeks 11--12): Improve UI consistency, loading and
error states, functional testing, and bug fixes.
Sprint 6 (Weeks 13--14): Final validation, documentation, APK
preparation, and presentation/demo preparation. Investigate optional
features only if the core scope is stable.
9. Success Criteria
The project will be considered successful if:
[ ] Users can register, log in, log out, and request a password
reset.
[ ] The profile screen displays available information for the
authenticated user.
[ ] Users can open each implemented service and aid category.
[ ] Selecting a region displays only Firestore records matching the
selected service and region.
[ ] Service cards display available location, address, availability,
source, and update information without presenting missing data as
confirmed.
[ ] Empty results and connection errors are handled with clear
messages.
[ ] The application builds successfully and runs on a supported
Android device.
[ ] Source code and project documentation are maintained in GitHub.
[ ] Unverified test data is not presented as real-world service
availability.
10. Risks and Mitigation
Risk 1: Service information may be outdated or inaccurate.  
Mitigation: Display source and last-updated information where
available, identify unverified information clearly, and use trusted
providers for real records.
Risk 2: Internet connectivity may be unavailable or unstable.  
Mitigation: Show clear loading, empty, and connection-error states.
Treat offline maps and offline access as future work rather than
promising them in the MVP.
Risk 3: Firebase configuration or access rules may cause data-access
problems.  
Mitigation: Test Authentication and Firestore rules, restrict
user-record access to the authenticated owner, and do not publish
credentials or private configuration files.
Risk 4: Map integration may exceed the available time or technical
scope.  
Mitigation: Prioritize the working category-and-region browsing flow
and evaluate map options separately.
Risk 5: Limited development time and changing requirements.  
Mitigation: Prioritize Must-Have features, work in small increments,
test frequently, and move optional features to the future-work list.
11. Team Roles and Responsibilities
Project arrangement: This project is currently developed
individually. No additional team members are assumed.
Jamal Al-Dalis -- Individual Project Developer - Defines and
prioritizes project requirements. - Designs and implements the Android
user interface. - Develops Java activities and application navigation. -
Integrates Firebase Authentication and Cloud Firestore. - Tests the
application, fixes defects, and maintains the GitHub repository. -
Prepares project documentation and the final demonstration.
For the course's Scrum workflow, the individual developer performs
planning, coordination, and implementation responsibilities normally
distributed across Product Owner, Scrum Master, and Development Team
roles. These are responsibilities, not separate team members.
12. Deliverables
Working WAYN Android application.
Android Studio source code in GitHub:
https://github.com/ALDALIS/WAYN
Firebase Authentication and Firestore integration.
Project documentation, including README and this Project Proposal.
APK build for installation and demonstration.
Functional test results for account and service-browsing flows.
Final project demonstration or demo video, if required by the
instructor.
---
Prepared by: Jamal Al-Dalis  
Project: WAYN  
Course Activity: Week 3 -- Agile & Team Project Kickoff
