# 📅 Java Day Checker

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Active-brightgreen?style=for-the-badge)
![Platform](https://img.shields.io/badge/Platform-Console-lightgrey?style=for-the-badge)

> A simple Java console application that takes a day of the week as input and determines whether it is a **weekday** or a **weekend** — using an enhanced switch expression.

---

## 📋 Table of Contents

- [Demo](#-demo)
- [Features](#-features)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [How It Works](#-how-it-works)
- [Project Structure](#-project-structure)
- [Contributing](#-contributing)
- [License](#-license)

---

## 🎬 Demo

```console
Enter a day: monday
It's a weekday
```

```console
Enter a day: Saturday
It's a weekend
```

```console
Enter a day: Funday
Funday is not a day
```

---

## ✨ Features

- 📥 Accepts any day of the week via standard input
- 🔡 **Case-insensitive** — auto-capitalizes the first letter before matching
- 📆 Correctly classifies **weekdays** (Mon–Fri) and **weekends** (Sat–Sun)
- ⚠️ Handles **invalid input** gracefully with a default message
- ⚡ Uses Java's modern **enhanced switch expression** (Java 14+)

---

## 🔧 Prerequisites

| Requirement | Version      |
|-------------|--------------|
| Java JDK    | 14 or higher |

Verify your installation:

```bash
java -version
javac -version
```

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/ClydeCenteno1/java-day-checker.git
cd java-day-checker
```

### 2. Compile

```bash
javac src/Main.java -d out/
```

### 3. Run

```bash
java -cp out/ Main
```

---

## ⚙️ How It Works

```
User Input  →  Capitalize First Letter  →  Switch Expression  →  Print Result
```

| Input       | After Formatting | Output                    |
|-------------|------------------|---------------------------|
| `monday`    | `Monday`         | `It's a weekday`          |
| `FRIDAY`    | `Friday`         | `It's a weekday`          |
| `saturday`  | `Saturday`       | `It's a weekend`          |
| `sunday`    | `Sunday`         | `It's a weekend`          |
| `Funday`    | `Funday`         | `Funday is not a day`     |

### Day Classification

| Day       | Type    |
|-----------|---------|
| Monday    | Weekday |
| Tuesday   | Weekday |
| Wednesday | Weekday |
| Thursday  | Weekday |
| Friday    | Weekday |
| Saturday  | Weekend |
| Sunday    | Weekend |

---

## 📁 Project Structure

```
java-day-checker/
│
├── src/
│   └── Main.java       # Main application source file
│
├── out/                # Compiled .class files (generated after build)
│
├── .gitignore          # Git ignored files
├── LICENSE             # MIT License
└── README.md           # Project documentation
```

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

1. **Fork** the repository
2. Create your branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a **Pull Request**

---

## 📝 License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

---

<p align="center">
  Made with ☕ Java &nbsp;|&nbsp; By <a href="https://github.com/ClydeCenteno1">ClydeCenteno1</a>
</p>
