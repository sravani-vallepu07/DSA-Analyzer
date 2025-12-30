# DSA Tracer

A Java application for tracking and analyzing Data Structures and Algorithms (DSA) problems.

## Project Structure

```
DSA-Tracer/
│
├── src/
│   ├── model/
│   │   └── DSAProblem.java          # Model class for DSA problems
│   │
│   ├── database/
│   │   └── DatabaseManager.java     # Database operations and SQLite management
│   │
│   ├── service/
│   │   └── AnalyzerService.java     # Service for analyzing and statistics
│   │
│   └── main/
│       └── MainApp.java             # Main application entry point
│
├── schema.sql                        # Database schema definition
├── README.md                         # This file
└── dsa_tracer.db                     # SQLite database (auto-created)
```

## Features

- **Problem Management**: Add, update, and track DSA problems
- **Categorization**: Organize problems by difficulty, category, and status
- **Complexity Tracking**: Record time and space complexity for solutions
- **Statistics**: Analyze your progress with detailed statistics
- **SQLite Database**: Persistent storage using SQLite

## Requirements

- Java 8 or higher
- SQLite JDBC Driver (sqlite-jdbc)

## Setup

1. **Add SQLite JDBC Driver**

   Download the SQLite JDBC driver and add it to your classpath, or use Maven/Gradle:

   **Maven (pom.xml):**
   ```xml
   <dependency>
       <groupId>org.xerial</groupId>
       <artifactId>sqlite-jdbc</artifactId>
       <version>3.44.1.0</version>
   </dependency>
   ```

   **Gradle (build.gradle):**
   ```gradle
   dependencies {
       implementation 'org.xerial:sqlite-jdbc:3.44.1.0'
   }
   ```

2. **Compile the project:**
   ```bash
   javac -d bin -cp "path/to/sqlite-jdbc.jar" src/**/*.java
   ```

3. **Run the application:**
   ```bash
   java -cp "bin:path/to/sqlite-jdbc.jar" main.MainApp
   ```

## Usage

The application will automatically:
- Create the SQLite database file (`dsa_tracer.db`) if it doesn't exist
- Create necessary tables based on the schema
- Provide a sample problem and display statistics

## Database Schema

The `dsa_problems` table includes:
- `id`: Primary key
- `title`: Problem title
- `description`: Problem description
- `difficulty`: Easy, Medium, or Hard
- `category`: Problem category (e.g., Array, Tree, Graph)
- `solution`: Solution approach/notes
- `time_complexity`: Time complexity value
- `space_complexity`: Space complexity value
- `status`: not-started, in-progress, or solved
- `created_at`: Timestamp of creation
- `updated_at`: Timestamp of last update

## License

This project is open source and available for educational purposes.

