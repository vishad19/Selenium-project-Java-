# CampusConnect – Student Portal Automation Testing

## Project Overview

CampusConnect is a student portal web application designed to provide basic student registration and login functionality.

This project focuses on automating the functional testing of the Student Portal using **Java, Selenium WebDriver, and TestNG**. The automation scripts validate important application features, including student registration, duplicate email validation, password matching, and login functionality.

The project demonstrates practical knowledge of manual testing concepts, automation testing, test case execution, and defect identification.

## Technologies Used

**Application Development**
- HTML5
- CSS3
- JavaScript
- Browser Local Storage

**Automation Testing**
- Java 17
- Selenium WebDriver 4.27.0
- TestNG
- Maven / Java project dependencies
- Chrome Browser
- ChromeDriver

**Development Environment**
- Windows 11
- Eclipse IDE
- Git and GitHub

## Application Features

- Student registration
- Student login
- Email validation
- Duplicate email validation
- Password and confirm-password matching
- Student ID validation
- Terms and conditions validation
- Password visibility toggle
- Forgot password functionality
- Student welcome screen
- Logout functionality

## Automation Testing Scope

The Selenium automation suite covers the following test scenarios:

| Test Case | Description | Expected Result |
|---|---|---|
| TC_001 | Valid student registration | Registration successful |
| TC_002 | Duplicate email registration | Duplicate email error |
| TC_003 | Password mismatch | Validation error displayed |
| TC_004 | Duplicate email with different letter case | Duplicate email error |
| TC_005 | Valid student login | Login successful |
| TC_006 | Login with uppercase email | Login successful |
| TC_007 | Login with incorrect password | Invalid credentials error |

## Defects Identified

During testing, the following functional defects were identified:

**BUG-001: Duplicate Email Accepted with Different Letter Case**
- Module: Student Registration
- Issue: The application could accept the same email address when entered using different letter cases.
- Root Cause: Case-sensitive email comparison.
- Resolution: Normalize email addresses using `trim()` and `toLowerCase()` before comparison.

**BUG-002: Login Fails with Uppercase Email**
- Module: Student Login
- Issue: Login could fail when a registered email address was entered using uppercase letters.
- Root Cause: Case-sensitive email comparison.
- Resolution: Normalize email addresses before comparing them.

## Project Structure

```text
CampusConnect/
│
├── index.html
├── style.css
├── script.js
│
├── src/
│   └── test/
│       └── java/
│           └── tests/
│               └── RegistrationTests.java
│
├── pom.xml
│
└── README.md
```

*Note: Adjust the folder structure above if your actual GitHub repository uses a different structure.*

## How to Run the Application

1. Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project folder.
3. Start the application using a local web server.
4. Open the application in Chrome.

Example local URL:

```text
http://localhost:8000
```

## How to Run Automation Tests

1. Open the automation project in Eclipse IDE.
2. Make sure Java 17 and Selenium dependencies are configured.
3. Ensure Chrome browser is installed.
4. Start the CampusConnect application at `http://localhost:8000`.
5. Open `RegistrationTests.java`.
6. Run the test class using TestNG.

The test suite uses Selenium WebDriver to interact with application elements and TestNG assertions to verify expected results.

## Skills Demonstrated

- Manual Testing Fundamentals
- Test Case Design
- Functional Testing
- Positive and Negative Testing
- Selenium WebDriver Automation
- Java Programming
- TestNG Framework
- Bug Identification and Reporting
- Debugging and Troubleshooting
- Git and GitHub

## Future Improvements

- Add more automated test scenarios.
- Implement Page Object Model (POM).
- Add automated test reports.
- Integrate tests with Jenkins CI/CD.
- Add cross-browser testing.
- Improve application security and backend integration.




Java | Selenium Automation Testing | TestNG

GitHub: YOUR_GITHUB_PROFILE_URL
