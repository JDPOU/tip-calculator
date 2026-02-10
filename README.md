# Simple Tip Calculator 📱

A native Android application that calculates a tip based on a user-entered bill amount. This project demonstrates the connection between an **XML Front-end** and a **Kotlin Back-end**.

## Screenshot
<img src="Screenshot_20260209_TipCalculator.png" width="300" alt="Screenshot of Tip Calculator App" />

## 🎥 Features
* **User Input:** Accepts decimal input for bill amounts.
* **Calculation Logic:** Automatically calculates a 15% tip (or custom percentage if you modify it).
* **Error Handling:** Prevents crashes if the user attempts to calculate without entering a number.
* **Clean UI:** Uses a linear layout for a stacked, easy-to-read interface.

## 🛠️ Technologies Used
* **Front-end:** XML (LinearLayout, EditText, Button, TextView)
* **Back-end:** Kotlin (Event Listeners, Data Conversion, Math Logic)
* **IDE:** Android Studio (Ladybug / Jellyfish)

## 🚀 How to Run
1.  Clone this repository to your local machine.
2.  Open the project in **Android Studio**.
3.  Connect an Android device or start an Emulator (e.g., Pixel 10 Pro).
4.  Click the green **Run** (Play) button.

## 📲 Download & Install
To try the app on your own Android device without building the code:
1.  Visit the **[Official Releases Page](https://github.com/virtualvance/TipCalculator/releases)**.
2.  Download the `TipCalculator.apk` file.
3.  Open the file on your Android device and click **Install**.
    * *Note: You may need to "Allow installation from unknown sources" in your security settings.*

## 💻 Code Highlight
The core logic connects the UI to the code using `findViewById` and handles the calculation safely:

```kotlin
// Calculate 15% Tip
val tipAmount = billAmount * 0.15

// Format to 2 decimal places (e.g., $4.50)
tvResult.text = "Tip: $%.2f".format(tipAmount)
```

## 👤 Author
* **Vance Reed**
* **Role:** Student, University of Oklahoma
* **Course:** SDI 3143 (Software Dev & Integration - Mobile App Dev)
* **Assignment:** Front-end XML & Kotlin Back-end Demo
