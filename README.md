# F1 Championship Dashboard

A Java Swing application displaying Formula One championship standings, constructor rankings, and race calendar. Supports **2024** and **2025** seasons with a season selector in the menu bar. Built as a Computer Science project.

## Features

- **Drivers** – Search, filter by team, sort columns, double-click for full profile (stats, race wins)
- **Constructors** – Search teams, double-click for team details and drivers
- **Race Calendar** – Filter by winner, sort by any column
- **Championship Simulator** – Predict outcome by simulating remaining races (weighted by current form)
- **Statistics** – Bar charts for points (top 10) and wins distribution
- **Compare Drivers** – Menu: Tools → Compare Drivers for head-to-head comparison
- **Season Selector** – Switch between 2024 and 2025 seasons (menu bar); all data updates accordingly

## Requirements

- **Java 11** or higher
- **Maven** (for building) – [Download Maven](https://maven.apache.org/download.cgi)

## How to Run

**You must build the app before launching.** Double-clicking the launcher will not work until you have run the build step.

### Step 1: Build (required, do this first)

Open a terminal in the project folder and run:

```bash
mvn package -DskipTests
```

This creates `target/F1-Dashboard.jar`. You only need to build once (or after changing the source code).

### Step 2: Launch

**Mac:** Double-click **`F1-Dashboard.command`** (or run `./run.sh`)

**Windows:** Double-click **`Launch F1-Dashboard.bat`** (or run `run.bat`)

**Or run directly from terminal:**
```bash
java -jar target/F1-Dashboard.jar
```

> If you double-click the launcher before building, you'll see: *"Run 'mvn package' first to build, or copy F1-Dashboard.jar here."* — that means you need to complete Step 1.

### Distributing the app

After building, copy these to share:
- `target/F1-Dashboard.jar` – single executable (works on Mac & Windows)
- `F1-Dashboard.command` – Mac launcher
- `Launch F1-Dashboard.bat` – Windows launcher

Recipients need Java 11+ installed. The JAR can also be double-clicked if Java is associated with .jar files.

## Project Structure

```
Project/
├── pom.xml                 # Maven build configuration
├── run.sh                  # Mac/Linux run script
├── run.bat                 # Windows run script
├── README.md
└── src/main/java/com/f1app/
    ├── F1Dashboard.java    # Main application entry
    ├── model/              # Data models (Driver, Constructor, Race)
    ├── service/            # F1DataService - provides championship data
    └── ui/                 # Swing panels (DriverStandings, etc.)
```

## Technologies

- **Java 17** – Core language
- **Swing** – GUI framework (no external GUI dependencies)
- **Maven** – Build and dependency management

## License

