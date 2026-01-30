Space Craft Game
Project Description

Space Explorer is an interactive JavaFX game where the player pilots a rocket or satellite through space, collecting stars and avoiding asteroids.
The player chooses their spacecraft on the home screen, then enters a dynamic game world where objects spawn over time. Stars increase the player's score, while asteroids damage the ship’s health. Once the player’s health reaches zero, the game ends on a dedicated Game Over screen that displays the final score.

The project demonstrates core OOP principles (inheritance, abstraction, polymorphism), JavaFX interface development, event handling, collision detection, custom exceptions, and file I/O.

How to Run the Program:

1.Make sure Java 17+ and JavaFX SDK are installed.

2.Open a terminal inside the project folder.

3.Compile all files:

javac --module-path "C:\javafx-sdk-21.0.9\lib" --add-modules javafx.controls,javafx.fxml MainApp.java Button.java Object\*.java SpaceShip\*.java InvalidStatException.java

4.Run the Game:

java --module-path "C:\javafx-sdk-21.0.9\lib" --add-modules javafx.controls,javafx.fxml MainApp

How to Play the Game:
Home Screen >>> Click Rocket or Satellite to start the game.

Game Controls
You can move the ship using:
Arrow Buttons or Keyboard to move to the right, left, up or down;

Game Play
Collect Stars which Increases your score
Hit Asteroids which Reduces your health
Objects spawn continuously, so the challenge increases over time

HUD shows:
    Current Score
    Remaining Health

Game Over Screen:
    When health reaches 0:
    All controls disable
    A Game Over screen appears
    Displays final score

Exceptions

A custom exception class, InvalidStatException, is thrown when:
Score becomes invalid (negative or too high)
Health becomes invalid (below 0 or unrealistic)

Recursion

Recursion is used in SpaceObject spawning logic to ensure objects never spawn directly inside the ship or on top of each other.
If a random spawn location is invalid, the method calls itself to generate a new location.

Text I/O Usage

Text I/O is used in this project to store and retrieve the player’s high score in a simple human-readable text file.

Binary I/O Usage 

Binary I/O is used to save the entire game state as a serialized object, allowing the game to store more complex information than just text. This includes the player’s ship, score, health, and other data stored inside serializable objects.