# CS501 - Homework 3 - Question 1: Row & Column Weight Split Layout

This is a simple Android application built with Jetpack Compose to demonstrate how to create proportional layouts using `Modifier.weight()`. The app builds the specific UI structure required by the assignment, showcasing a key concept from the lecture.



## Explanation of the App

This app is built using a few fundamental layout concepts from the lecture:

* **`Row` and `Column`**: The basic layout composables are used to arrange items. A `Row` is used for the main horizontal split, and a `Column` is used for the vertical split within the larger section (**as seen on Lec slides 7 & 8**).

* **`Modifier.weight()`**: This is the most important concept demonstrated in this app. As explained on **slide 9**, the `weight` modifier allows a child of a `Row` or `Column` to grow and fill a proportion of the available space.

### Layout Structure:

1.  A main `Row` splits the screen horizontally. The first child is given `Modifier.weight(0.25f)` and the second is given `Modifier.weight(0.75f)` to create the required **25% / 75%** split.

2.  Inside the larger 75% section, a `Column` contains three children. These children are given weights of `2f`, `3f`, and `5f`. This means the available vertical space is divided into 10 parts (2 + 3 + 5), and each child takes its respective portion (2/10, 3/10, and 5/10).

## How to Use the App

1.  **Run the app**: Launch the application on an emulator or a physical device.
2.  **Observe the layout**: The screen is not interactive. Its purpose is to visually display how the space has been divided according to the weights assigned in the code.
