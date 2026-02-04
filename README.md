# Java GPA & Grade Analyzer (FlatLaf UI)

A modern, desktop-based Java Swing application designed for students to manage their academic performance. This tool calculates GPA based on midterm and final exams, applies weighted percentages, and determines passing status based on class averages with dynamic visual feedback.

## 🚀 Key Features
* **Dynamic Grade Calculation:** Input midterm/final scores and their respective weights to see instant results.
* **Visual Status Indicators:** Automatically highlights passing students in **green** and failing students in **red** for quick analysis.
* **Class Average Integration:** Calculates letter grades based on the overall class average performance.
* **Modern UI/UX:** Powered by the **FlatLaf** library for a professional, dark-themed material design.
* **Data Persistence:** Seamlessly reads from and writes to `ders_kayitlari.csv` for easy record-keeping.

## 📸 Preview
Below is the main dashboard showing the student records, exam weights, and the color-coded status table.

![Academic Dashboard](images/dashboard.png)

## 🛠️ Tech Stack & Patterns
* **Language:** Java (Swing & AWT)
* **Look & Feel:** FlatLaf 3.6.2
* **Data Format:** CSV (Comma Separated Values)
* **Components:** JTable with Custom Cell Renderers (for color-coding), JFileIO for data management.

## ⚙️ How to Setup
1.  Clone this repository.
2.  Add `libs/flatlaf-3.6.2.jar` to your project's **Referenced Libraries** in VS Code.
3.  Ensure `ders_kayitlari.csv` is in the root directory.
4.  Run `GPA_Calc.java`.

## 📂 Project Structure
* `src/`: Contains the Java source files.
* `libs/`: Contains the FlatLaf UI library.
* `data/`: Contains the `ders_kayitlari.csv` file.