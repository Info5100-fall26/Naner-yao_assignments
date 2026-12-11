## Describe release lifecycle?
- The release lifecycle is the structured process a release goes through: code freeze, build and test, staging validation, approval gate, production deploy, and monitor and verify. Every stage is a quality gate, so failing any gate stops the release. It rests on three pillars: preparation, staging and deployment.
## List and describe ad-hoc deployment failures?
- Ad-hoc deployments are temporary, on-demand deployments outside the standard pipeline. They often fail because of outdated configuration scripts, missing environment variables and resource bottlenecks. They also suffer configuration drift from production because ad-hoc infrastructure is temporary.
## What is a typical release process?
- A typical release process has three pillars: preparation (code freeze, tests, scans, feature flags, rollback plan), staging (production-mirror validation and sign-off) and deployment (controlled rollout, monitoring and post-deploy all-clear).
## What is code freeze and why is it important?
- A code freeze is a milestone where new feature development stops so the team can fix bugs and test a stable codebase, which prevents new bugs, scope creep and release delays.
## What is involved in preparation for release?
- Preparation involves a code freeze with review gates, green automated tests, security and dependency scans, configured feature flags and a documented rollback plan.
## What is release staging and what is its role?
- Release staging is testing code in a production-like environment as a "dress rehearsal", acting as a protective buffer that catches bugs and validates performance, security and UAT before real users are affected.
## Describe deployment strategy.
- A deployment strategy is a structured method for moving new code from staging to production, such as blue/green, canary, linear or all-at-once, chosen to balance risk, uptime and cost.
## What are deployment metrics and why are they needed?
- Deployment metrics (the DORA metrics: deployment frequency, lead time for changes, change failure rate, recovery time and reliability) measure delivery speed and stability, and they are needed to balance speed with quality and show where to improve.