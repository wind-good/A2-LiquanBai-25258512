# A2-LiquanBai Theme Park Management System

## Project Overview

This project is a Java console application for managing a theme park.
It models staff, visitors, rides, shows, toilets, waiting queues, visit history,
inspections, backup/restore, and concurrent attraction runs.

## Main Entry

The only main method is in:

    src/AssignmentTwo.java

## How to Compile

    javac -d out src\*.java

## How to Run

    java -cp out AssignmentTwo

## Main Menu

    1. Enter Park Administration
    2. Run Brief Demonstration (Part 1-8)
    3. Exit

## Features

- Staff management
- Visitor management
- Ride, Show and Toilet management
- Operator assignment
- Ride and Toilet inspection
- FIFO waiting queues
- Visit history
- Park statistics and reports
- Staff report
- Save and load park data
- Concurrent attraction execution

## Sample Data

The interactive system automatically loads sample data when it starts.
It includes:

- 9 staff members
- 10 visitors
- 6 attractions
- 4 toilets
- assigned operators
- initial waiting queues

## Data Files

The program can save and load park data using text files.

Generated files such as:

    park_data.txt
    corrupt-park-data.txt

are runtime files and are not included in the repository.

## Notes

- This project uses only standard Java libraries.
- The console output is in English.
- The project is organised into small classes with clear responsibilities.
