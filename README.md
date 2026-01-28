# Sports Player Management System 

A Java-based desktop application developed to manage player rosters and analyze team scores for Cricket and Football. This project focuses on clean software architecture using **Object-Oriented Programming**.

## Key Features
port-Specific Panels:Dedicated interfaces for Cricket and Football management.
Real-Time Score Analysis:Automatically calculates total scores for Team A and Team B.
Dynamic UI:The dashboard uses color-coding (Blue/Red) to indicate which team is currently leading.
Data Persistence:Uses a custom `FileHandler` to save, load, update, and delete player records from a `.txt` file.

## OOP Architecture
This project demonstrates the core pillars of OOP:
Abstraction: The `Player` abstract class defines shared attributes for all sports.
Interfaces: The `PlayerActions` interface standardizes how data is inserted, updated, and deleted.
Encapsulation: All player data is protected via private fields and public getters/setters.
Polymorphism:The system handles different sports logic through a unified GUI flow.



## Tech Stack
Language: Java
GUI:Java Swing (CardLayout, GridLayout, BorderLayout)
Database: Flat-file storage (`players.txt`)

##  Project Structure
- `player.Player`: Abstract base class.
- `player.FileHandler`: Logic for file CRUD operations.
- `player.ScoreAnalyzer`: Logic for calculating team totals.
- `player.CricketTeamPanel` & `player.FootballTeamPanel`: GUI for team management.
