# MII – Battery Analysis

Android native starter project for the MII Battery Analysis application.

## Current status
This is the initial Android project foundation: application identity, navigation shell, home screen, and placeholder destinations.

The calculation engine, persistent test database, calibration management, charts, and PDF/Excel exports are intentionally not implemented yet. They will be added after the remaining MII equation details and data rules are confirmed.

## Build
GitHub Actions runs the workflow at `.github/workflows/build-apk.yml` on pushes to `main`, or manually using **Actions → Build MII Android APK → Run workflow**.

The debug APK is uploaded as an artifact named `MII-Battery-Analysis-debug`.
