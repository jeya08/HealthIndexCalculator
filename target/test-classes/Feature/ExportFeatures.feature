@HealthIndex
Feature: Export Health Reports
 Users should be able to download health reports in PDF and CSV format
 Background:
   Given user calculates health index
 # TC22 - Verify PDF report download
 @Export
 Scenario: User should download PDF health report
   When user clicks Download PDF
   Then PDF report should be downloaded
 # TC24 - Verify CSV export functionality
 @Export
 Scenario: User should export CSV health data
   When user clicks Export CSV
   Then CSV file should be downloaded