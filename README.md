<div align="center">

# 🍔 Foody.lk Website Automation Testing

**A Selenium-based web UI automation framework validating real-world food ordering workflows on [Foody.lk](https://foody.lk/).**

[![Java 17](https://img.shields.io/badge/Java-17-orange?logo=openjdk)](https://www.oracle.com/java/)
[![Selenium 4.54.0](https://img.shields.io/badge/Selenium-4.54.0-green?logo=selenium)](https://www.selenium.dev/)
[![TestNG 7.12.0](https://img.shields.io/badge/TestNG-7.12.0-red)](https://testng.org/)
[![Maven 3.10.2](https://img.shields.io/badge/Maven-3.10.2-blue?logo=apachemaven)](https://maven.apache.org/)
[![Tests Passing](https://img.shields.io/badge/Tests-26%2F26%20Passing-brightgreen)](#test-execution-report)
[![Pattern](https://img.shields.io/badge/Design%20Pattern-POM-blueviolet)](#project-architecture)

</div>

---

## 📌 Project Overview

**Foody.lk Website Automation Testing** is a Java test automation framework built to verify end-to-end user journeys on [Foody.lk](https://foody.lk/), a Sri Lankan online food ordering platform. Using **Selenium WebDriver**, **TestNG**, **Maven**, and the **Page Object Model (POM)** design pattern, the suite automates restaurant discovery, menu browsing, meal customization, and dynamic cart price calculations, generating interactive HTML reports via **ExtentReports**.

### 🎯 Project Objectives

- Automate real-world user journeys on a live food ordering web application.
- Validate location-based restaurant selection and menu navigation.
- Verify dynamic price calculations across meal quantities, add-ons, and cart updates.
- Maintain clean, scalable test code using the Page Object Model (POM).
- Produce detailed HTML test execution reports with ExtentReports.

---

## 🛠️ Technologies & Tools

| Category | Technology | Version / Details |
| :--- | :--- | :--- |
| **Language** | Java | `17` |
| **Browser Automation** | Selenium WebDriver | `4.54.0` |
| **Test Framework** | TestNG | `7.12.0` |
| **Build & Dependencies** | Apache Maven | `3.10.2` |
| **Driver Management** | WebDriverManager | `6.4.0` |
| **Test Reporting** | ExtentReports | `5.1.2` |
| **Target Browser** | Google Chrome | Latest stable |
| **IDE & VCS** | VS Code, Git & GitHub | Source control & development |

---

## 🏗️ Project Architecture

The framework follows the **Page Object Model (POM)** pattern to separate UI locators and page actions from test assertions and reporting listeners:

```text
foody-website-automation/
├── src/
│   ├── main/
│   │   ├── java/com/qaautomation/
│   │   │   ├── config/          # Configuration readers
│   │   │   ├── drivers/         # WebDriver initialization & lifecycle
│   │   │   ├── pages/           # Page Object classes & element locators
│   │   │   └── utils/           # Reusable wait & helper utilities
│   │   └── resources/
│   │       └── config.properties
│   └── test/
│       └── java/com/qaautomation/
│           ├── base/            # BaseTest setup & teardown hooks
│           ├── reports/
│           │   └── ExtentReportListener.java
│           └── tests/           # TestNG test suites
├── reports/
│   └── ExtentReport.html
├── .gitignore
├── pom.xml
└── README.md
```

---

## 🧪 Automated Test Coverage

The suite currently covers **26 automated test cases** organized across five core modules:

| Module | Focus Area | Scenarios |
| :--- | :--- | :---: |
| 🏠 **Homepage & Navigation** | Initial page load and navigation to restaurant listings | **2** |
| 📍 **Restaurant Selection** | Delivery/Pickup toggle, city filtering, and restaurant availability | **4** |
| 📋 **Restaurant Menu** | Menu navigation, item availability, and item selection | **2** |
| 🍟 **Meal Customization** | Customization modal, quantities, add-on pricing, special notes, and Add to Cart | **14** |
| 🛒 **Shopping Cart** | Cart item details, selected add-ons, quantity updates, and total calculations | **4** |

<details>
<summary><strong>View detailed test case breakdown (26 scenarios)</strong></summary>

#### 1. Homepage and Navigation
- Verify homepage loading.
- Validate navigation to the restaurant selection page.

#### 2. Restaurant Selection
- Verify Delivery and Pickup options.
- Select a pickup city.
- Validate restaurant availability based on the selected city.
- Navigate to an available restaurant.

#### 3. Restaurant Menu
- Validate restaurant menu navigation.
- Verify food item availability and selection.

#### 4. Meal Customization
- Verify meal customization popup.
- Validate food item details and base price.
- Increase and decrease meal quantity.
- Verify price calculations when changing quantities.
- Select and deselect add-ons.
- Validate add-on price calculations.
- Enter and retrieve special instructions.
- Verify Add to Cart button availability and functionality.

#### 5. Shopping Cart
- Verify cart item details and prices.
- Validate selected add-ons.
- Increase and decrease cart item quantity.
- Verify cart total price calculations.

</details>

---

## 📊 Test Execution Report

The framework integrates **ExtentReports** (`ExtentReportListener.java`) to generate an interactive HTML summary after every run, tracking overall pass/fail counts and individual test execution statuses.

### Latest Full Suite Summary

| Total Test Cases | Passed | Failed | Skipped |
| :---: | :---: | :---: | :---: |
| **26** | **26** | **0** | **0** |

**Generated Report Path:**
```text
reports/ExtentReport.html
```
Open `reports/ExtentReport.html` in Google Chrome or any modern browser after execution to inspect detailed step logs and statuses.

---

## ⚙️ Getting Started

### Prerequisites

- **Java Development Kit (JDK)** `17+`
- **Apache Maven** `3.10.2+`
- **Google Chrome**
- **Git** & **Visual Studio Code** (or any Java IDE)

### Setup & Execution

1. **Clone the repository and enter the directory**
   ```bash
   git clone [https://github.com/SNDulnara/foody-website-automation.git](https://github.com/SNDulnara/foody-website-automation.git)
   cd foody-website-automation
   ```

2. **Verify your environment**
   ```bash
   java -version
   mvn -version
   ```

3. **Run the test suite**

   | Execution Scope | Command |
   | :--- | :--- |
   | **All Test Cases** | `mvn clean test` |
   | **Single Test Class** | `mvn clean test -Dtest=CartTest` |
   | **Single Test Method** | `mvn clean test -Dtest=CartTest#verifyCartItemDetailsAndPrice` |

---

## 🔍 Testing Scope & Limitations

> **Note:** Automated tests execute against the live public [Foody.lk](https://foody.lk/) web application.
> - **In Scope:** Homepage navigation, city-based restaurant filtering, menu browsing, meal customization (quantities, add-ons, special instructions), and shopping cart price calculations.
> - **Out of Scope:** Live order placement, payment processing, and final checkout transactions.
> - **External Dependency:** Because tests run against a third-party production site, unexpected UI updates or restaurant availability changes may impact test runs.

---

## 👩‍💻 Author

**SNDulnara** — Software QA Automation Project

Developed to demonstrate practical expertise in **Selenium WebDriver**, **Java**, **TestNG**, **Page Object Model (POM)** architecture, and **ExtentReports**.

- **GitHub Profile:** [@SNDulnara](https://github.com/SNDulnara)
- **Repository:** [foody-website-automation](https://github.com/SNDulnara/foody-website-automation)

---

<div align="center">

⭐ If you find this project helpful, feel free to explore the code and give the repository a star!

</div>
