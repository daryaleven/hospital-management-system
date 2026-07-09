# Hospital Management System

A Java-based hospital management system developed as a university project to practice Object-Oriented Programming (OOP) and implement fundamental data structures from scratch.

## Project Overview

This project simulates a simple hospital management system where patients, doctors, departments, and emergency room operations are managed using custom data structures instead of Java's built-in collections.

The main objective was to apply data structures in a realistic scenario while improving object-oriented design skills.

## Features

- Register and search patients
- Search patients by ID using a custom Hash Table
- Search patients by name using a Binary Search Tree (BST)
- Manage doctors and hospital departments
- Emergency room triage using a Max Heap Priority Queue
- Undo support for selected operations
- Display hospital hierarchy

## Data Structures Used

| Data Structure | Purpose |
|---------------|---------|
| Hash Table | Fast patient lookup by ID |
| Binary Search Tree | Alphabetical patient search |
| Max Heap | Emergency room priority management |
| Linked List | Hospital department management |
| Queue | Doctor appointment queue |
| Stack | Undo functionality |

## Technologies

- Java
- Object-Oriented Programming (OOP)

## Project Structure

```
src/
├── data/
├── main/
├── model/
├── service/
└── util/
```

## Running the Project

1. Clone the repository.

2. Open the project in VS Code or IntelliJ IDEA.

3. Run `Main.java`.

4. Use the console menu to interact with the system.

## Demo

![Hospital Management System Menu](images/menu.png)