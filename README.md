# 📚 Bookreview Android App

## 📌 Project Description
Bookreview is a native Android application developed using **Kotlin** in **Android Studio**.  
The app allows users to store book details, add ratings, and provide comments.  
Users can also view all stored books and calculate the average rating.

This project demonstrates the use of:
- Arrays
- Loops
- Screen navigation
- Error handling
- User input validation
- Multiple activities

---

## 🎯 Features

### ✅ Main Screen
- Text fields for:
  - Book Title  
  - Author  
  - Rating  
  - Comment  
- Buttons:
  - **Add Book** → Saves book details into arrays  
  - **View Books** → Opens Detailed View screen  
  - **Exit** → Closes the app  

### ✅ Detailed View Screen
- Large text area to display results
- Buttons:
  - **Show Books** → Displays all books using a loop  
  - **Show Average Rating** → Calculates average using a loop  
  - **Back** → Returns to Main Screen  

---

## 🧮 Data Storage
The app uses four parallel arrays:

```kotlin
titles   → Stores book titles  
authors  → Stores authors  
ratings  → Stores ratings  
comments → Stores comments  
