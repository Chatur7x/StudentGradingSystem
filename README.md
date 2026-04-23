# 🎓 Student Grading System

A lightweight Java console application for managing student records, grades, and analytics. Built as an educational project demonstrating core Java programming concepts.

![Java](https://img.shields.io/badge/Java-17%2B-blue?logo=java)
![License](https://img.shields.io/badge/License-MIT-green)

## 🚀 Features

| Feature | Description |
|---------|-------------|
| **Add Student** | Register new students with unique ID and name |
| **Grade Management** | Add or update grades for multiple subjects |
| **Student Ranking** | View all students sorted by GPA (highest first) |
| **Search** | Find students by ID or partial name |
| **Analytics** | Class statistics - average GPA, top/bottom performers |
| **Data Persistence** | Save and load data in CSV or binary format |
| **Delete Student** | Remove student records from the system |

## 🛠️ Tech Stack

- **Language:** Java 17+
- **Build Tool:** Manual compilation (javac)
- **Data Storage:** CSV, Java Serialization

## 📁 Project Structure

```
StudentGradingSystem/
├── 📂 src/main/java/com/grading/
│   ├── 📄 Main.java                  # Entry point & CLI menu
│   ├── 📂 models/
│   │   └── 📄 Student.java            # Student entity (OOP)
│   ├── 📂 services/
│   │   └── 📄 GradingService.java    # Business logic
│   └── 📂 utils/
│       ├── 📄 Validator.java          # Input validation
│       └── 📄 FileHandler.java        # File I/O operations
├── 📄 students.csv                    # Sample CSV data
├── 📄 students.ser                    # Binary serialized data
├── 📄 README.md                       # Documentation
└── 📄 .gitignore                     # Git ignore rules
```

### 📦 Package Architecture

| Package | Responsibility |
|---------|---------------|
| `com.grading` | Main entry point |
| `com.grading.models` | Data entities |
| `com.grading.services` | Business logic |
| `com.grading.utils` | Utilities & helpers |

## 💻 How to Run

### Option 1: Compile & Run (Manual)

```bash
# 1. Create bin folder
mkdir bin

# 2. Compile all Java files
javac -d bin src/main/java/com/grading/Main.java src/main/java/com/grading/models/*.java src/main/java/com/grading/services/*.java src/main/java/com/grading/utils/*.java

# 3. Run the program
java -cp bin com.grading.Main
```

### Option 2: Run Direct (No Compile)

```bash
java src/main/java/com/grading/Main.java
```

### Menu Options

```
--- MAIN MENU ---
1. 👤 Add New Student
2. 📚 Add/Update Grade
3. 📋 List All Students (Ranked)
4. 🔍 Search Student (ID/Name)
5. 📊 View Class Statistics
6. 💾 Save to CSV & Binary
7. 🗑️ Delete Student
0. 🚪 Exit
```

## 🧠 Concepts Demonstrated

- **OOP** - Classes, Objects, Encapsulation
- **Collections** - ArrayList, HashMap, Streams
- **File I/O** - CSV parsing, Object Serialization
- **Control Flow** - Loops, Switch-case, Conditionals
- **Lambda Expressions** - Functional programming with Streams

## 📊 Sample Output

```
🎓 WELCOME TO STUDENT GRADING SYSTEM
📂 Loading student data...
✅ 3 students loaded.

--- MAIN MENU ---
👉 Choice: 3

--- Student Rankings (By GPA) ---
ID: S003 | Name: Alice Johnson | GPA: 95.00 (A+)
ID: S001 | Name: Bob Smith | GPA: 85.50 (A)
ID: S002 | Name: Charlie Brown | GPA: 72.00 (B)
```

## 🤝 Contributing

Feel free to fork this repository and enhance the system:
- Add a GUI (JavaFX/Swing)
- Implement a database
- Add more analytics features
- Export reports to PDF/Excel

---

**Author:** Chatur7x  
**Level:** Beginner Java Project