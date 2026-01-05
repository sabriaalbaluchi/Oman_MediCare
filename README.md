# MediCare Billing Project

This project is made for Advanced Programming coursework.
It is a simple Java application that calculates hospital bills
using client server communication.

## Subject Details
Module: Advanced Programming  
Code: COMP 20014.1  
Semester: Fall 2025  
Coursework: 3  
Type: Individual assignment  

## Student
Name: Sabria Mohamed Faqeer Mohamed Al Balushi  
ID: 23F24415  

## What this project does
The system allows billing staff to enter patient id and service
details from client program. The server calculates the bill
based on insurance plan and patient type and then saves the bill
in the database.

This project shows how socket programming and JDBC works in Java.

## Software and Tools
Java 8  
Apache Derby (Java DB)  
NetBeans IDE  
TCP Sockets  

## Database
Database is created using Java DB.
Two tables are used.

Patient  
PatientBill  

Patient table keeps patient info.
PatientBill table keeps bill amount and visit date.

## Java Programs
Client program:
- PatientTerminal.java

Server program:
- MediCareServer.java
- ClientHandler (inside server file)

Utility program:
- PatientDirectoryApp.java

Helper class:
- PricingRules.java

## Running the project
First start the Java DB server.
Then run the server program.
After that run the client program.
Enter patient details in console.

## Learning Outcome
This assignment helped me understand:
- Client server communication
- Multithreading in Java
- Database connectivity using JDBC
- Using ArrayList and utility classes

## Repository Link
https://github.com/23f24233/medi_care_billing
