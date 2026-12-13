# Small-Business Carbon Footprint Tracker

A simple Java console application that helps small businesses calculate and track their monthly operational carbon emissions ($\text{CO}_2$) from electricity, fuel, and deliveries, and exports the results to a CSV file.

## Features
- Calculates monthly $\text{CO}_2$ emissions from electricity (`kWh`), fuel consumption (`liters`), and delivery distance (`km`).
- Identifies the largest emission source and provides a practical reduction tip.
- Saves monthly emission records into `emissions_report.csv` for ongoing tracking.

## Project Structure
- `src/EmissionRecord.java` — Data model representing a single monthly emission record and CSV formatting.
- `src/CarbonTracker.java` — Emission factors, $\text{CO}_2$ calculations, recommendations, and CSV export logic.
- `src/Main.java` — Console user interface for entering monthly data and viewing the summary report.

