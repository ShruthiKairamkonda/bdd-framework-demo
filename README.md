# BDD Framework Demo (Cucumber + Selenium)
Generic, clean-room BDD test framework design by Shruthi Kairamkonda. No employer code, data, or proprietary design — built from scratch against public demo sites.
## Design
- Gherkin features readable by product/QA/business
- Step definitions delegate to Page Objects (no locators in steps)
- Hooks for setup/teardown, screenshot on failure, tag-based suites (@smoke @regression)
- Maven + TestNG runner, parallel execution, HTML/JSON reports
