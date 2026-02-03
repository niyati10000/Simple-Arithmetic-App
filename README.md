# 🧮 Simple Android Calculator

A clean and simple calculator application designed to teach the basics of Android **Input Handling** and **Event Listeners**.

## 📱 Project Overview

This app takes two numbers as input and allows the user to perform four basic mathematical operations. The result is displayed instantly at the bottom of the screen.


##  Features

* **Vertical Layout:** Uses `LinearLayout` with `android:orientation="vertical"` to stack elements neatly.
* **Input Handling:** Captures user input from `EditText` fields.
* **Error Prevention:** Includes logic to prevent crashing if fields are empty (in the Java code).
* **Zero Division Check:** specifically handles the "Divide by Zero" error case.

##  UI Structure (XML)

The layout is built using a simple stack:
1.  **Header:** `TextView` ("My Calculator")
2.  **Inputs:** Two `EditText` boxes for number entry.
3.  **Operations:** Four `Buttons` (Add, Sub, Mul, Div).
4.  **Output:** A `TextView` to display the final result.

##  Code Logic

The core logic converts strings to double for precise calculation:

```java
// Example: Addition Logic
double num1 = Double.parseDouble(e1.getText().toString());
double num2 = Double.parseDouble(e2.getText().toString());
double sum = num1 + num2;
resultView.setText(String.valueOf(sum));
