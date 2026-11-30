# Academic Grade Calculator
A Java application for calculating weighted grades and planning academic goals.

## Project Overview

The Academic Grade Calculator is a Java command-line application designed to help college students track their grades and understand their academic performance.

Students can enter assignment and exam grades, calculate their current weighted course average, determine what score they need on future assessments to achieve a desired final grade, and save their grades for future sessions.

## The Problem

Keeping track of grades across multiple assignments and exams can be challenging. Students may also find it difficult to understand how their current performance affects their final course grade.

The Academic Grade Calculator provides a simple way to organize grades, calculate weighted averages, and plan for future assessments.

## Features

The application currently allows users to:

- Add assignment and exam grades.
- View their entered grades.
- Calculate their current weighted average.
- Calculate the grade needed on remaining assessments to reach a target final grade.
- Save grades to a text file.
- Load previously saved grades.
- Validate user input and prevent invalid grades and assignment weights.

## How It Works

The application uses a menu-driven interface that allows users to select the operation they want to perform.

The project consists of three main classes:

- **Main:** Runs the application and handles user interaction.
- **Grade:** Represents an assignment or exam, storing its name, score, and weight.
- **GradeCalculator:** Manages grades, calculates averages and required scores, and handles saving and loading files.

### System Diagram

![Academic Grade Calculator System Diagram](docs/System-Diagram.drawio.png)

## Technology Stack

- **Programming Language:** Java
- **Data Structures:** ArrayList
- **Input and Output:** Java IO
- **Data Storage:** Text files
- **Testing:** Custom Java testing class
- **Development Environment:** Visual Studio Code
- **Version Control:** Git and GitHub

## Project Structure

```text
academic-grade-calculator/
├── src/
│   ├── Main.java
│   ├── Grade.java
│   ├── GradeCalculator.java
│   └── GradeCalculatorTests.java
├── docs/
│   ├── System-Diagram.drawio.xml
│   ├── System-Diagram.drawio.png
│   └── Eisenhower-Matrix.md
└── README.md
```

## Setup and Installation

### Requirements

- Java Development Kit (JDK) 26.
- Visual Studio Code with Java support.

### Running the Application

1. Clone the repository on the terminal:

```bash
git clone https://github.com/brunabcostaesilva-bit/academic-grade-calculator.git
```

2. Open the project folder in Visual Studio Code.
Note: If VS Code opens the project in Restricted Mode, select Trust this folder to enable Java support and run the application.
3. Open `src/Main.java`.
4. Click **Run** to start the application.
5. Follow the instructions displayed in the terminal.

### Running the Tests

1. Open `src/GradeCalculatorTests.java`.
2. Run the `GradeCalculatorTests` class.
3. Review the PASS and FAIL messages displayed in the terminal.

## Sample Input and Output

Example grades:

| Assessment | Score | Weight |
|---|---:|---:|
| Exam 1 | 90 | 50% |
| Exam 2 | 80 | 30% |

The application calculates:

```text
Current average: 86.25
```

If the student wants a final course grade of 85%, the required score on the remaining 20% is:

```text
You need 80.0% on the remaining assessments.
```

## Project Roadmap

- [x] Create grade representation class.
- [x] Implement adding and displaying grades.
- [x] Calculate current weighted average.
- [x] Calculate required grade for a target final grade.
- [x] Implement input validation.
- [x] Implement saving grades to a file.
- [x] Implement loading grades from a file.
- [x] Add tests for calculations and file handling.
- [ ] Support multiple courses.
- [ ] Generate detailed grade reports and statistics.

## Demo

A video walkthrough demonstrating the application and explaining its implementation will be added here.

**Video:** https://www.youtube.com/watch?v=wcwOI7wdVpI
