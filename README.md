# DONKOPI POS - Coffee Shop Kiosk

## 📌 Brief Description
**DONKOPI POS** is a Java-based desktop Point of Sale (POS) application designed for a coffee shop kiosk. The system provides an interactive and user-friendly interface for customers to browse the menu, place orders, and generate receipts. It also includes an administrative backend for managing menu items and tracking daily sales. 

### **Key Features:**
*   **Customer Kiosk Interface:** Interactive landing page, loading screen, and an intuitive order menu.
*   **Order & Receipt Generation:** Automatically calculates totals and generates digital receipts for customers.
*   **Admin Panel:** A dedicated interface for staff/administrators to manage the coffee menu and view sales data.
*   **Custom UI Layouts:** Features customized layouts and color tables to match the coffee shop's branding.
*   **File-Based Data Storage:** Utilizes simple `.txt` files (`food.txt` and `sold.txt`) to persist menu items and sales records locally.

---

## 🛠️ Tech Stack
*   **Language:** Java (JDK)
*   **GUI Framework:** Java Swing / AWT (evident from custom layout classes like `WarpLayout` and `CoffeeLayout`)
*   **Data Storage:** Plain Text Files (`food.txt`, `sold.txt`)

---

## 🚀 How to Set Up the Project

Follow these steps to compile and run the application locally on your machine.

### **1. Prerequisites**
*   [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) installed on your system (Version 8 or higher is recommended).
*   An IDE (like [IntelliJ IDEA](https://www.jetbrains.com/idea/), [Eclipse](https://www.eclipse.org/), or [VS Code](https://code.visualstudio.com/)) is optional but highly recommended.

### **2. Clone or Extract the Project**
Download or extract the project folder to your desired location.

### **3. Compile the Source Code (Command Line)**
If you are using a terminal/command prompt, navigate to the root directory of the project (`DONKOPI_pospos/`) and run the following command to compile the Java files:

*   **Windows:**
    ```bash
    javac -d bin src/pak/*.java
    ```
*   **macOS/Linux:**
    ```bash
    javac -d bin src/pak/*.java
    ```
*(This will compile all `.java` files inside `src/pak` and place the `.class` files into the `bin` directory.)*

### **4. Run the Application**
Once compiled, you can run the application. Based on the files, the main entry point is likely `main.class` or `LandingPage.class`. Run the following command from the root directory:

```bash
java -cp bin pak.main
```
*(If `main` does not launch the UI, try running `java -cp bin pak.LoadingPage` or `java -cp bin pak.LandingPage`)*

### **5. Running via an IDE (Alternative)**
1. Open your IDE (e.g., IntelliJ or Eclipse).
2. Import the project as a standard Java project.
3. Mark the `src` folder as the Sources Root.
4. Locate `main.java`, `LandingPage.java`, or `LoadingPage.java` inside the `pak` package.
5. Right-click and select **Run** to launch the kiosk.

---

## 📂 Project Structure Overview
*   `src/pak/` - Contains all the Java source code (`.java` files) including UI layouts, admin logic, and order processing.
*   `bin/pak/` - Contains the compiled Java bytecode (`.class` files) ready for execution.
*   `src/resources/` & `bin/resources/` - Stores all the images and icons (logos, food images) used in the UI.
*   `food.txt` - Local text file acting as the database for the coffee shop's menu items.
*   `sold.txt` - Local text file that records completed transactions and sales data.

***
