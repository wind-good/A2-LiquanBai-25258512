# A2-LiquanBai – Theme Park Management System

## Overview

A console application written in Java, using only the standard library.
It models the park's staff and visitors, its rides, shows and toilets, the
waiting line and visit history of each attraction, safety inspections, saving
and loading park data, and running several attractions concurrently.

## Entry Point

The only `main` method is in:

    src/AssignmentTwo.java

## Requirements

Java 17 or later (developed with JDK 25).

## Compile and Run

From the project root:

    cd src
    javac -d ../out *.java
    java -cp ../out AssignmentTwo

Alternatively, open the project in an IDE and run `AssignmentTwo`.

## Main Menu

    1. Enter Park Administration
    2. Run Brief Demonstration (Part 1-8)
    3. Exit

Option 2 runs the eight-part demonstration required by the brief.
Option 1 opens the interactive administration menu, which works on the same
sample data.

## Features

- Staff records: ID, name, age, gender, position, phone, email
- Visitor records: ID, name, age, gender, ticket type, entry time
- Attractions: rides, shows and toilets
- Assigning and removing an attraction's operator
- Safety inspections for rides and toilets
- First-in-first-out waiting line for each attraction
- Visit history for each attraction, shown in two orders
- Batch cycles, including refusal when a ride cannot run
- Park statistics: seats served per attraction and distinct visitors
- Reports: park summary, attraction detail, visitor journey, staff report
- Saving to and loading from a plain text file
- Concurrent cycles across attractions, with a shared served count

## Sample Data

The interactive system loads the sample park on start:

- 9 staff members
- 10 visitors
- 6 attractions (4 rides, 2 shows)
- 4 toilets
- assigned operators
- initial waiting queues

The eight-part demonstration uses the same data.

## Data Files

Saving writes a plain text file, `park_data.txt` by default.
`corrupt-park-data.txt` is created by the error-handling test in Part 7.
Both are runtime files and are not included in the repository.

## Notes

- Standard Java libraries only; no third-party dependencies.
- Console output, code comments and Javadoc are in English.
