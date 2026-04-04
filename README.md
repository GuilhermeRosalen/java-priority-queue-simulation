# Support Ticket Priority Engine (Java)

This repository contains a robust implementation of a **Priority Queue** system built from scratch using **Java 24**. The project simulates a technical support environment where incoming requests are categorized and served based on priority levels.

## Overview
The application manages two distinct flows: **Priority** and **Regular** customers. It implements a service ratio logic to ensure that high-priority tickets are addressed while maintaining a steady throughput for regular requests.

## Technical Features
- **Dynamic Array Resizing:** Implements a manual `raiseCapacity` logic to handle memory allocation and scalability—a core concept in Cloud infrastructure.
- **Generic Type Safety:** Developed using **Java Generics (`<T>`)** to ensure the structure is reusable for any data type.
- **Clean Architecture:** Utilizes inheritance from a `StaticStructure` base class to promote code reusability and organized hierarchy.

## The 3:1 Ratio
* For every **3 Priority Customers** served, **1 Regular Customer** is called.
* If the priority queue is empty, the system automatically flushes the regular queue to ensure no request is left behind.

## How to Run
To run this project, ensure you have JDK 24 installed on your machine.

1. Clone the Repository
First, clone the repository to your local machine using the terminal:

Bash
git clone https://github.com/YourUsername/your-repository-name.git
cd your-repository-name
2. Check Java Version
Verify that you are using Java 24:

Bash
java -version 
3. Compile and Run

Bash
javac java-priority-queue-simulation.java

Run the program:

Bash
java java-priority-queue-simulation
Running with an IDE (Optional)
If you prefer using an IDE:

Open the project folder in your IDE.

Set the Project SDK to Java 24 in the project settings.

Run the Main class by clicking the "Run" button (green play icon).
