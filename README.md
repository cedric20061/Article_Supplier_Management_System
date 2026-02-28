# 📦 Article & Supplier Management System

A **Java desktop application (Swing)** for managing **articles (products)** and **suppliers** using a relational database.

---

# ✨ Features

- **Supplier management**
  - Add suppliers
  - Edit suppliers
  - Delete suppliers
  - Search suppliers

- **Article management**
  - Add articles
  - Edit articles
  - Delete articles
  - Associate an article with a supplier
  - Filter articles by supplier

- **Java Swing graphical interface**

---

# 🖼️ Application Preview

## Dashboard

![Dashboard](preview/dashboard.png)

## Supplier Management

![Suppliers](preview/suppliers.png)

## Article Management

![Articles](preview/articles.png)

## Create / Edit Article

![Create Article](preview/create_article.png)

---

# 📁 Project Structure

```
project-root
│
├── src
│   ├── components
│   ├── dao
│   ├── gui
│   ├── model
│   └── utils
│
├── lib
│   └── (JDBC drivers)
│
├── bin
│   └── (compiled classes)
│
├── Script SQL
│   └── script_creation_bdd_stocks_articles.sql
│
├── preview
│   └── README images
│
└── config.properties
```

---

# 🗄️ Database Initialization

At the root of the project, there is a folder called:

```
Script SQL
```

This folder contains an SQL script that allows you to:

- create the **database tables**
- create the **constraints**
- insert **test data**

Before running the application, execute the SQL file contained in this folder in your database.

Example using **Oracle SQL Developer** or **SQLPlus**:

```
Script SQL/script_creation_bdd_stocks_articles.sql
```

After executing the script, the database will be ready to be used by the application.

---

# ⚙️ Configuration

After cloning the repository, you need to create a file named:

```
config.properties
```

at the **root of the project**.

This file must contain the database connection information.

Example:

```
db.url=jdbc:oracle:thin:@localhost:1521:XE
db.login=your_login
db.pass=your_password
```

---

# ▶️ Compile the Project

## Windows (PowerShell)

From the project root directory:

```
javac -encoding ISO-8859-1 -cp "lib/*" -d bin (Get-ChildItem -Recurse -Filter *.java src | % { $_.FullName })
```

---

## Linux / macOS

```
javac -encoding ISO-8859-1 -cp "lib/*" -d bin $(find src -name "*.java")
```

---

# 🚀 Run the Application

## Windows

```
java -cp "bin;lib/*" gui.MainWindow
```

---

## Linux / macOS

```
java -cp "bin:lib/*" gui.MainWindow
```

---

# 🧰 Technologies Used

- **Java**
- **Java Swing**
- **JDBC**
- **Oracle Database**
- **SQL**

---

# 👨‍💻 Author

Project developed as part of learning **Java development and database interaction using JDBC**.
