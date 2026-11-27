# 🗃️ KnowledgeVault

### Smart Personal Knowledge Management System

> A Java-powered desktop application designed to capture, organize, search, and manage knowledge efficiently.

<p align="center">

**Organize your knowledge. Simplify your learning. Keep everything accessible.**

</p>

---

## 📌 Overview

**KnowledgeVault** is a desktop-based personal knowledge management application developed using Java. It provides a structured platform for storing, organizing, searching, and managing personal notes in one place.

Designed with simplicity and functionality in mind, the application combines a graphical user interface with database storage and efficient data management using the Java Collections Framework.

Whether it's programming concepts, study material, ideas, or important information, KnowledgeVault makes it easier to store and retrieve knowledge whenever needed.

---

## ✨ Features

| Feature | Description |
|---|---|
| 📝 Note Creation | Create notes with a title, content, and category. |
| 🔍 Smart Search | Search notes using keywords in titles and content. |
| ↕️ Alphabetical Sorting | Sort notes by title for better organization. |
| ⭐ Favorites | Mark important notes as favourites for easy identification. |
| 🗑️ Note Deletion | Remove notes that are no longer required. |
| 🗂️ Categorization | Organize notes using categories. |
| 💾 Persistent Storage | Store notes locally using SQLite. |
| 🖥️ Desktop Interface | Interact with the application through a JavaFX GUI. |

---

## 🛠️ Tech Stack

### Core Technologies

| Technology | Usage |
|---|---|
| Java 25 | Core programming language |
| JavaFX | Graphical User Interface |
| SQLite | Local database storage |
| JDBC | Database connectivity |
| Maven | Dependency management and project build |

### Java Concepts & Collections

| Concept | Implementation |
|---|---|
| Object-Oriented Programming | Classes, objects, constructors |
| Encapsulation | Private fields with getters and setters |
| ArrayList | Maintaining a collection of notes |
| HashMap | Mapping note IDs to note objects |
| HashSet | Maintaining unique categories |
| Stream API | Filtering and searching notes |
| Comparator | Sorting notes alphabetically |
| Lambda Expressions | Functional operations and event handling |
| Exception Handling | Handling database-related errors |

---

## 🏗️ Architecture

KnowledgeVault follows a modular structure where each class is responsible for a specific part of the application.

```text
                    ┌─────────────────────┐
                    │        USER         │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │      Main.java      │
                    │    JavaFX Interface │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │   NoteManager.java  │
                    │ Application Logic   │
                    │ Collections & CRUD  │
                    └───────┬─────────────┘
                            │
                  ┌─────────┴─────────┐
                  ▼                   ▼
        ┌────────────────┐   ┌────────────────┐
        │    Note.java   │   │  Database.java │
        │  Data Model    │   │ JDBC + SQLite  │
        └────────────────┘   └────────┬───────┘
                                     │
                                     ▼
                            ┌────────────────┐
                            │  SQLite Database│
                            │ Persistent Data │
                            └────────────────┘
```

### Class Responsibilities

- **`Main.java`** — Creates the JavaFX interface and handles user interactions.
- **`Note.java`** — Represents a note using its ID, title, content, category, and favourite status.
- **`NoteManager.java`** — Implements note management operations, searching, sorting, and collection handling.
- **`Database.java`** — Establishes database connectivity and initializes the SQLite database table.

---

## 📂 Project Structure

```text
KnowledgeVault/
│
├── pom.xml
├── README.md
├── .gitignore
│
└── src/
    └── main/
        └── java/
            └── com/
                └── knowledgevault/
                    │
                    ├── Main.java
                    ├── Note.java
                    ├── NoteManager.java
                    └── Database.java
```

---

## ⚙️ How It Works

### 1. Application Initialization

When the application starts, the database is initialized and the required notes table is created if it does not already exist.

### 2. Note Management

Users enter the note title, content, and category through the graphical interface. The application processes the input and stores the note in the SQLite database.

### 3. Data Handling

The `NoteManager` class uses Java Collections to manage note objects efficiently:

- `ArrayList` maintains the collection of notes.
- `HashMap` maps note IDs to their respective objects.
- `HashSet` maintains unique categories.

### 4. Search & Sort

The Stream API is used to filter notes based on keywords, while `Comparator` is used to sort notes alphabetically by title.

### 5. Database Operations

JDBC connects the Java application to SQLite and performs database operations such as inserting, retrieving, updating favourite status, and deleting notes.

---

## 💻 Code Highlights

### Collection-Based Data Management

```java
private ArrayList<Note> notes = new ArrayList<>();

private HashMap<Integer, Note> noteMap = new HashMap<>();

private HashSet<String> categories = new HashSet<>();
```

Different collection types are used according to their purpose, demonstrating practical implementation of the Java Collections Framework.

### Search Implementation

```java
return notes.stream()
    .filter(n -> n.getTitle().toLowerCase()
        .contains(keyword.toLowerCase())
    || n.getContent().toLowerCase()
        .contains(keyword.toLowerCase()))
    .collect(ArrayList::new,
             ArrayList::add,
             ArrayList::addAll);
```

The search functionality filters notes based on the entered keyword and supports searching in both titles and note content.

### Sorting Implementation

```java
result.sort(Comparator.comparing(
    Note::getTitle,
    String.CASE_INSENSITIVE_ORDER
));
```

This sorts notes alphabetically without considering uppercase and lowercase differences.

---

## 🚀 Getting Started

Follow these instructions to run KnowledgeVault locally.

### Prerequisites

Make sure you have installed:

- [Java JDK 25](https://www.oracle.com/java/technologies/downloads/)
- [Apache Maven](https://maven.apache.org/download.cgi)
- [Visual Studio Code](https://code.visualstudio.com/) *(recommended)*

### 1. Clone the Repository

```bash
git clone https://github.com/Aditya20as/KnowledgeVault.git
```

### 2. Navigate to the Project

```bash
cd KnowledgeVault
```

### 3. Compile the Project

```bash
mvn clean compile
```

### 4. Run the Application

```bash
mvn javafx:run
```

The KnowledgeVault desktop application should launch.

---

## 📸 Application Preview

> Screenshots of the application will be added here.

<!-- Add screenshots after capturing your application -->

<!--
<p align="center">
  <img src="screenshots/dashboard.png" width="700" alt="KnowledgeVault Dashboard">
</p>
-->

---

## 🎯 Project Objectives

- Implement Java programming concepts in a practical application.
- Demonstrate the use of the Java Collections Framework.
- Develop a desktop application using JavaFX.
- Integrate Java with a relational database using JDBC.
- Implement persistent data storage using SQLite.
- Build a modular and maintainable application structure.

---

## 🔮 Future Enhancements

The project can be further extended with:

- ✏️ Editing existing notes
- 🗂️ Category-based filtering
- 🔐 User authentication and password protection
- 📤 Export notes to PDF or text files
- ☁️ Cloud synchronization
- 🎨 Enhanced UI and custom themes
- 🔎 Advanced search and filtering
- 📅 Creation and modification timestamps

---

## 🎓 Learning Outcomes

Developing KnowledgeVault provided practical experience in:

- Building Java desktop applications
- Implementing Object-Oriented Programming principles
- Working with Java Collections Framework
- Using Stream API and lambda expressions
- Developing graphical interfaces with JavaFX
- Connecting Java applications with databases using JDBC
- Performing CRUD operations using SQL
- Managing project dependencies with Maven
- Organizing a project into modular classes
- Using Git and GitHub for version control

---

## 👨‍💻 Author

**Aditya Sharma**

Engineering Student | Java Developer | Exploring Software Development & Technology

---

## ⭐ Support

If you find this project interesting, consider giving the repository a ⭐ on GitHub.

---

<p align="center">

**Built with Java ☕ and a passion for learning.**

</p>