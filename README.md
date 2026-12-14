[![CI](https://github.com/ShruthiKairamkonda/bdd-framework-demo/actions/workflows/ci.yml/badge.svg)](https://github.com/ShruthiKairamkonda/bdd-framework-demo/actions/workflows/ci.yml) ![Cucumber](https://img.shields.io/badge/Cucumber-BDD-green) ![Selenium](https://img.shields.io/badge/Selenium-Java-blue)

# BDD Framework Demo (Cucumber + Selenium)

## Problem
Business-readable acceptance tests need a maintainable bridge to browser automation.

## Design
Generic, clean-room BDD design: Gherkin features readable by product/QA/business, step definitions delegating to Page Objects, hooks for setup/teardown and screenshot on failure, tag-based suites, Maven + TestNG runner, parallel execution, HTML/JSON reports. No employer code, data, or proprietary design.

## How to run
```bash
mvn test
```
CI compiles the test code with `mvn -B test-compile`.

## Author
Shruthi Kairamkonda — QA / Quality Engineering portfolio. Clean-room demo.
