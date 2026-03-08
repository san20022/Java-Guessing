# Java Guess the Number Game


This is a complete "Guess the Number" game written in Java. The computer generates a random number between 1 and 50, and the player must guess it within a limited number of attempts (default 5). The game provides interactive feedback to help the player find the correct number, including messages indicating if the guess is too high, too low, or if the player is getting warmer or colder compared to their previous guess. Additionally, the software keeps a record of all guesses in a text file (`guess_history.txt`) for future reference.


The game allows the player to start multiple rounds without restarting the program. The code is modular and organized, including classes for game logic (`GuessingGame.java`), program entry (`Main.java`), and file handling (`FileManager.java`). Comments are included throughout the code to explain the functionality of each section.


## Instructions for Build and Use


[Software Demo](https://www.kaltura.com//p/1157612/embedPlaykitJs/uiconf_id/56813562?iframeembed=true&entry_id=1_37blyu20)


## Instructions for Using the Software

1. Enter your name when prompted to personalize the game experience.
2. Guess a number between 1 and 50 within 5 attempts.
3. After each guess, read the feedback messages:
   - "Too high" or "Too low"
   - "Warmer" or "Colder" compared to the previous guess
4. Avoid repeating the same number; repeated guesses are ignored and not counted.
5. After the game ends, view the list of your guesses displayed on the screen.
6. Decide whether to play another round. The program supports multiple rounds consecutively.
7. Your guesses are automatically saved to `guess_history.txt`, including your name and the sequence of guesses.

## Development Environment

To recreate the development environment, you need the following software and/or libraries with the specified versions:

* Java JDK 24 or later
* Visual Studio Code or another Java IDE (IntelliJ is fully compatible)
* Git for version control
* macOS, Windows, or Linux operating system
* Terminal or command prompt for compiling and running commands

## Useful Websites to Learn More

I found these websites particularly useful while developing this software:

* [Java Tutorial - W3Schools](https://www.w3schools.com/java/) – Beginner-friendly tutorials for Java basics and syntax
* [Java JDK Documentation - Oracle](https://docs.oracle.com/en/java/javase/24/) – Official Java documentation, including libraries and classes
* [Java Collection Framework - BeginnersBook](https://beginnersbook.com/java-collection-framework/) – Detailed examples of ArrayList, HashMap, and other collection classes
* [Java Wikipedia](https://en.wikipedia.org/wiki/Java_(programming_language)) – Overview and history of Java

## Future Work

The following items I plan to fix, improve, and/or add to this project in the future:

* [ ] Add difficulty levels (Easy, Medium, Hard) with varying attempt limits.
* [ ] Allow the player to choose a custom number range instead of the default 1-50.
* [ ] Enhance the user interface with colors, sounds, or graphical elements.
* [ ] Implement automated tests to validate game logic and edge cases.
* [ ] Refactor code to separate input/output logic from game logic for better maintainability.
* [ ] Add player statistics tracking, including total games played, average attempts, and fastest win.