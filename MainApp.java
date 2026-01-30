import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.control.Label;
//import javafx.scene.control.Button;
import javafx.util.Duration;
import javafx.scene.layout.Priority;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

import SpaceShip.SpaceShips;
import SpaceShip.Rocket;
import SpaceShip.Satellite;
import Object.SpaceObject;
import Object.Asteroid;
import Object.Star;


public class MainApp extends Application {

    private final int WINDOW_BARRIERS[] = {700, 900};

    private Stage primaryStage;
    private Pane shapePane;

    Button left, right, up, down;

    SpaceShips spaceShip;
    ArrayList<SpaceObject> spaceObjects = new ArrayList<>();

    private int score = 100;
    private Label scoreLabel;
    private Label healthLabel;

    private Random random = new Random();
    private Timeline spawner;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        showHomeScreen();
    }

    //Home Screen to choose ship
    private void showHomeScreen() {
        Label title = new Label("SPACE GAME");
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-font-size: 40px; -fx-font-weight: bold;");

        Label subtitle = new Label("Choose your ship:");
        subtitle.setTextFill(Color.LIGHTGRAY);
        subtitle.setStyle("-fx-font-size: 22px;");

        // Button style
        String base = "-fx-background-color: linear-gradient(to bottom, #1e90ff, #0066cc);" +
                "-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;" +
                "-fx-background-radius: 25; -fx-border-radius: 25;" +
                "-fx-border-color: white; -fx-border-width: 2;" +
                "-fx-padding: 10 30; -fx-cursor: hand;";

        String hover = "-fx-background-color: linear-gradient(to bottom, #4fb3ff, #1e90ff);" +
                "-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;" +
                "-fx-background-radius: 25; -fx-border-radius: 25;" +
                "-fx-border-color: #dddddd; -fx-border-width: 2;" +
                "-fx-padding: 10 30; -fx-cursor: hand;";

        javafx.scene.control.Button rocketBtn = new javafx.scene.control.Button("Rocket");
        rocketBtn.setStyle(base);
        rocketBtn.setOnMouseEntered(e -> rocketBtn.setStyle(hover));
        rocketBtn.setOnMouseExited(e -> rocketBtn.setStyle(base));
        rocketBtn.setOnAction(e -> startGame("rocket"));

        javafx.scene.control.Button satelliteBtn = new javafx.scene.control.Button("Satellite");
        satelliteBtn.setStyle(base);
        satelliteBtn.setOnMouseEntered(e -> satelliteBtn.setStyle(hover));
        satelliteBtn.setOnMouseExited(e -> satelliteBtn.setStyle(base));
        satelliteBtn.setOnAction(e -> startGame("satellite"));


        VBox choices = new VBox(15, rocketBtn, satelliteBtn);
        choices.setAlignment(Pos.CENTER);

        VBox root = new VBox(25, title, subtitle, choices);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: black;");

        Scene scene = new Scene(root, WINDOW_BARRIERS[0], WINDOW_BARRIERS[1]);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Space Game - Home");
        primaryStage.show();
    }

    //Start Game with chosen ship
    private void startGame(String shipType) {

        // reset everything
        spaceObjects.clear();
        score = 100;

        shapePane = new Pane();
        shapePane.setStyle("-fx-background-color: black;");
        shapePane.setPrefSize(WINDOW_BARRIERS[0], WINDOW_BARRIERS[1]);
        VBox.setVgrow(shapePane, Priority.ALWAYS);

        // --- pick ship ---
        if (shipType.equals("rocket"))
            spaceShip = new Rocket(Color.AQUA, Color.LAVENDER);
        else
            spaceShip = new Satellite(Color.LIGHTGREEN, Color.WHITE);

        double startX = WINDOW_BARRIERS[0] / 2.0;
        double startY = WINDOW_BARRIERS[1] - 60 / 2.0;
        spaceShip.initPositionAndWindow(startX, startY,
                WINDOW_BARRIERS[0], WINDOW_BARRIERS[1] - 60);

        shapePane.getChildren().add(spaceShip.getView());

        // initial objects
        spaceObjects.add(new Star(200, 300));
        spaceObjects.add(new Asteroid(400, 500));
        spaceObjects.add(new Star(600, 200));

        for (SpaceObject obj : spaceObjects)
            shapePane.getChildren().add(obj.getView());

        // HUD
        scoreLabel = new Label("Score: " + score);
        scoreLabel.setTextFill(Color.WHITE);
        scoreLabel.setStyle("-fx-font-size: 18px;");
        scoreLabel.setLayoutX(10);
        scoreLabel.setLayoutY(10);

        healthLabel = new Label("Health: " + spaceShip.getHealth());
        healthLabel.setTextFill(Color.WHITE);
        healthLabel.setStyle("-fx-font-size: 18px;");
        healthLabel.setLayoutX(10);
        healthLabel.setLayoutY(30);

        shapePane.getChildren().addAll(scoreLabel, healthLabel);

        // Controls
        left = new Button(0, 0, 30, 30, "◀", Color.LIGHTGRAY, Color.BLACK);
        left.getView().setOnMouseClicked(e -> { spaceShip.moveLeft(); checkCollision(); });

        right = new Button(0, 0, 30, 30, "▶", Color.LIGHTGRAY, Color.BLACK);
        right.getView().setOnMouseClicked(e -> { spaceShip.moveRight(); checkCollision(); });

        up = new Button(0, 0, 30, 30, "▲", Color.LIGHTGRAY, Color.BLACK);
        up.getView().setOnMouseClicked(e -> { spaceShip.moveUp(); checkCollision(); });

        down = new Button(0, 0, 30, 30, "▼", Color.LIGHTGRAY, Color.BLACK);
        down.getView().setOnMouseClicked(e -> { spaceShip.moveDown(); checkCollision(); });

        shapePane.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case LEFT -> { spaceShip.moveLeft(); checkCollision(); }
                case RIGHT -> { spaceShip.moveRight(); checkCollision(); }
                case UP -> { spaceShip.moveUp(); checkCollision(); }
                case DOWN -> { spaceShip.moveDown(); checkCollision(); }
            }
        });
        shapePane.setFocusTraversable(true);

        HBox controls = new HBox(5,
                left.getView(), right.getView(), up.getView(), down.getView());
        controls.setAlignment(Pos.CENTER);

        VBox root = new VBox(shapePane, controls);
        Scene gameScene = new Scene(root, WINDOW_BARRIERS[0], WINDOW_BARRIERS[1]);

        primaryStage.setScene(gameScene);
        primaryStage.setTitle("Space Game");
        primaryStage.show();

        shapePane.requestFocus();

        // Object spawner
        spawner = new Timeline(new KeyFrame(Duration.seconds(5), e -> spawnRandomObject()));
        spawner.setCycleCount(Animation.INDEFINITE);
        spawner.play();
    }

    // Collision detection
    private void checkCollision() {
    var shipBounds = spaceShip.getView().getBoundsInParent();

    Iterator<SpaceObject> it = spaceObjects.iterator();
    while (it.hasNext()) {
        SpaceObject obj = it.next();

        if (shipBounds.intersects(obj.getView().getBoundsInParent())) {

            try {
                // Star increases score
                if (obj instanceof Star star) {
                    score += star.getPower();
                    validateScore();   // may throw InvalidStatException
                }
                // Asteroid decreases health
                else if (obj instanceof Asteroid asteroid) {
                    spaceShip.changeHealth(asteroid.getDamage());
                    validateHealth();  // may throw InvalidStatException
                }

            } catch (InvalidStatException ex) {
                System.out.println("Invalid stat detected: " + ex.getMessage());
                gameOver();
                return;  // stop processing further collisions
            }

            updateHUD();

            shapePane.getChildren().remove(obj.getView());
            it.remove();

            spawnRandomObject();
            }
        }

        if (spaceShip.getHealth() <= 0) {
            gameOver();
        }
    }

    // Validate score range, throw custom exception if invalid
    private void validateScore() throws InvalidStatException {
        if (score < 0 || score > 1000) {
            throw new InvalidStatException("Score is out of valid range: " + score);
        }
    }

    // Validate health range, throw custom exception if invalid
    private void validateHealth() throws InvalidStatException {
        if (spaceShip.getHealth() < 0 || spaceShip.getHealth() > 200) {
            throw new InvalidStatException("Health is out of valid range: " + spaceShip.getHealth());
        }
    }


    // Spawn random object
    private void spawnRandomObject() {
        double x = 50 + random.nextDouble() * (WINDOW_BARRIERS[0] - 100);
        double y = 80 + random.nextDouble() * (WINDOW_BARRIERS[1] - 200);

        SpaceObject obj = random.nextBoolean()
                ? new Star(x, y)
                : new Asteroid(x, y);

        spaceObjects.add(obj);
        shapePane.getChildren().add(obj.getView());
    }

    private void updateHUD() {
        scoreLabel.setText("Score: " + score);
        healthLabel.setText("Health: " + spaceShip.getHealth());
    }

    private void gameOver() {
        if (spawner != null)
            spawner.stop();

        shapePane.setOnKeyPressed(null);
        left.getView().setOnMouseClicked(null);
        right.getView().setOnMouseClicked(null);
        up.getView().setOnMouseClicked(null);
        down.getView().setOnMouseClicked(null);

        Label over = new Label("GAME OVER");
        over.setTextFill(Color.RED);
        over.setStyle("-fx-font-size: 36px; -fx-font-weight: bold;");

        Label finalScore = new Label("Final Score: " + score);
        finalScore.setTextFill(Color.WHITE);
        finalScore.setStyle("-fx-font-size: 24px;");

        VBox box = new VBox(20, over, finalScore);
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-background-color: black;");

        primaryStage.setScene(new Scene(box, WINDOW_BARRIERS[0], WINDOW_BARRIERS[1]));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
