## List and describe software testing levels.
- Unit testing: Tests individual components or functions, usually written by developers. Example: a login validation function.
- Integration testing: Tests how modules interact, including API testing.
System testing: Tests the entire application, covering both functional and non-functional requirements.
- Acceptance testing: Confirms the software meets user and business needs. It includes UAT, alpha testing and beta testing.
## What are the types of software testing?
- Functional testing (what the software does, such as unit, integration, system, UAT, regression, API and smoke testing) and non-functional testing (how well it performs, such as performance, security, usability, compatibility and accessibility testing).
## Describe white-box, black-box, and grey-box testing methodologies, their usage as well as advantages and disadvantages.
- White-box tests with full code visibility (used for unit and integration testing; thorough but needs coding skills and takes time). Black-box tests from the user's view without seeing code (used for system and acceptance testing; needs no programming knowledge but can miss internal paths). Grey-box tests with partial code knowledge (used for integration and API testing; balances the two but has limited coverage).
## What are smoke and sanity testing?
- Smoke testing is a quick, broad check that a new build is stable enough for further testing. Sanity testing is a quick, narrow check that a specific bug fix or small change works.
## Describe objectives as well as advantages and disadvantages of manual and automated testing.
- Manual testing is done by humans to find defects through judgment and observation; it is flexible and good for exploratory and usability testing, but slow and repetitive. Automated testing uses tools to run repetitive tests quickly and repeatably; it is fast, fits CI/CD and gives higher coverage, but has setup costs and needs script maintenance.
## What are best practices in software testing?
- Start testing early, write clear test cases, prioritize high-risk areas, automate repetitive tests, keep test documentation, run regression tests regularly, track defects and integrate testing into CI/CD.