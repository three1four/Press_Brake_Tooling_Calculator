# Press Brake Tooling Optimizer
A JavaFX desktop application that finds the combination of press brake tooling segments requiring the fewest pieces, using dynamic programming.
Inspired by my experience working as a press brake operator.
## Features
- Calculates the combination of tooling that uses the fewest segments.
- Uses exact lengths or an adjustable undersizing tolerance.
- Converts inches to millimeters.
- Visually displays tooling combinations.
- Updates results as inputs change

## Screenshot
<img width="434" height="274" alt="image" src="https://github.com/user-attachments/assets/59c1bcb4-0031-47b6-8716-fc2b722c8e3c" />

## How it Works
Uses a bottom-up dynamic programming algorithm based on the coin change problem.
It calculates minimum tooling segments needed for 0 -> requested length, and reconstructs the optimal combination 
When tolerance is enabled, it searches for the closest achievable length within the range. 

## Technologies
Java, JavaFX, Maven

## Running the Project
1. Clone the project
2. Open the project in your Java IDE
3. Load the Maven dependencies
4. Run the application 
