# Student Helpdesk Management System

A Java console application for the ShadowFox Java Developer Internship beginner task.

## Features
- Create, view, search and update support tickets.
- Assign ticket categories and priorities.
- Track status through OPEN -> IN_PROGRESS -> RESOLVED -> CLOSED.
- Validate required inputs, email addresses and numeric menu choices.
- Automatically assign unique ticket IDs starting at 1001.
- Store tickets in an ArrayList in memory; records are cleared when the program exits.

## Requirements
JDK 17 or later (the code uses switch expressions).

## Run in IntelliJ IDEA
1. Extract the ZIP archive.
2. Open the `StudentHelpdesk` folder in IntelliJ IDEA.
3. Set the Project SDK to JDK 17 or later.
4. Open `src/main/java/com/shadowfox/helpdesk/Main.java`.
5. Click the green Run icon beside `main`.

## Run from terminal
From the project root:

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.shadowfox.helpdesk.Main
```

Windows PowerShell:

```powershell
$files = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out com.shadowfox.helpdesk.Main
```

## Status rules
A ticket starts OPEN and must progress in order: IN_PROGRESS, RESOLVED, CLOSED. Invalid transitions are rejected. Closed tickets cannot be edited.
