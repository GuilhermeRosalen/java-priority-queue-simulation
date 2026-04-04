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
To run this simulation, ensure you have JDK 24 installed on your system.

1. Clone the Repository
First, you need to download the code to your local machine. Open your Terminal (Command Prompt/CMD or PowerShell on Windows, or Terminal on macOS/Linux) and run the following commands:
```
git clone https://github.com/GuilhermeRosalen/java-priority-queue-simulation.git
cd java-priority-queue-simulation
```
2. Run via Terminal
Once you are inside the project folder in your Terminal/CMD, use these commands to compile and execute the program:

Compile the project:
```
javac Main.java
```
Run the simulation:

```
java Main
```
