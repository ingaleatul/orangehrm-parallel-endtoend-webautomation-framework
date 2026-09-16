# OrangeHRM Parallel End-to-End Web Automation Framework

This is a comprehensive, scalable, and robust test automation framework designed for the [OrangeHRM](https://opensource-demo.orangehrmlive.com/) enterprise application.

## 🚀 Key Features

- **Selenium WebDriver 4** with Java 17
- **TestNG** for Parallel Execution (`parallel="classes"`, `thread-count="4"`)
- **Page Object Model (POM)** Design Pattern
- **Data-Driven Framework**: Reads test data from multiple formats:
  - CSV (`commons-csv`)
  - Excel (`apache-poi`)
  - JSON (`jackson-databind`)
- **Advanced Reporting**: ExtentReports 5 with Dark Theme and automatic screenshots on failure
- **Thread-safe Execution**: Utilizes `ThreadLocal<WebDriver>` for fail-safe parallel testing
- **Dynamic Element Sync**: Custom explicit waits across all Page Objects
- **Comprehensive Coverage**: 29 scenarios across 5 core modules

## 📊 Modules & Test Coverage (29 Total Tests)

| Module | Test Class | Total Scenarios | Key Coverage |
|--------|------------|-----------------|--------------|
| **Login** | `LoginTest.java` | 11 | Data-driven (CSV, Excel, JSON), Valid/Invalid combos, Empty fields, Title, URL, Logout |
| **Admin** | `AdminTest.java` | 7 | User Management table, Search, Add User, Header, Validation |
| **PIM** | `PIMTest.java` | 5 | Employee List table, Search, Add Employee, Header, Navigation |
| **Leave** | `LeaveTest.java` | 3 | Leave lists, URL verification, Apply Leave navigation |
| **Buzz** | `BuzzTest.java` | 3 | Buzz feed layout, Input boxes, URL verification |

## 📁 Framework Structure

```
├── pom.xml                     # Dependencies (Selenium, TestNG, Extent, POI, Jackson, CSV)
├── testng.xml                  # Suite config for parallel execution
├── config.properties           # Environment config (URL, Browser, Credentials)
├── data/                       # Test data files (login-data.csv, .xlsx, .json)
├── reports/                    # HTML ExtentReports and Screenshots (auto-generated)
└── src/
    ├── main/java/
    │   ├── base/               # BaseTest (Setup/Teardown, Reporting hooks)
    │   ├── driver/             # DriverFactory, DriverManager (ThreadLocal)
    │   ├── listeners/          # TestListener (Fires on Test Pass, Fail, Skip)
    │   ├── pages/              # POM Classes (Login, Admin, PIM, Leave, Buzz, Dashboard)
    │   └── utils/              # Data Readers (CSV, Excel, JSON), ConfigReader, ExtentManager
    └── test/java/tests/        # Test classes 
```

## ⚙️ How To Run

1. **Prerequisites**: JDK 17, Maven 3.8+
2. Configure `config.properties` (e.g., `headless=false`, `browser=chrome`)
3. Execute via Maven:
   ```bash
   mvn clean test
   ```
4. View the report in the `reports/` folder (`ExtentReport_[timestamp].html`)


