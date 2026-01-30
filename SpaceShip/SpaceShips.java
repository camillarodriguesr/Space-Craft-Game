package SpaceShip;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

import javafx.scene.Group;


public class SpaceShips {
    protected Color mainColor, secondaryColor;
    protected int health;
    protected double step;
    protected double posx, posy;

    protected int[] window_barriers;
    protected Object[] objects_in_space;

    private Group view;


    SpaceShips(Color mainColor, Color secondaryColor, double step) {
        this.mainColor = mainColor;
        this.secondaryColor = secondaryColor;
        
        this.step = step;

        this.view = new Group();
        buildBaseShip();
    }
    
    protected void buildBaseShip() {
        // Body
        Rectangle body = new Rectangle(30, 60);
        body.setFill(mainColor);
        body.setArcWidth(10);
        body.setArcHeight(10);

        // Nose cone
        Polygon nose = new Polygon(
            15.0, -20.0,
            0.0, 0.0,
            30.0, 0.0
        );
        nose.setFill(secondaryColor);

        // Tail fins
        Polygon leftFin = new Polygon(
            0.0, 60.0,
            -15.0, 75.0,
            0.0, 75.0
        );
        leftFin.setFill(secondaryColor);

        Polygon rightFin = new Polygon(
            30.0, 60.0,
            45.0, 75.0,
            30.0, 75.0
        );
        rightFin.setFill(secondaryColor);

        // Window
        Circle window = new Circle(15, 25, 7, Color.WHITE);

        // Engine flame (static or animated later)
        Polygon flame = new Polygon(
            5.0, 75.0,
            15.0, 95.0,
            25.0, 75.0
        );
        flame.setFill(Color.ORANGE);

        view.getChildren().addAll(body, nose, leftFin, rightFin, window, flame);
    }

    private boolean collisionCheck() {
        return false;
    }
    public void moveLeft() {
        double newX = posx - step;
        if (newX >= 0) {
            posx = newX;
            updateViewPosition();
        }
    }
    public void moveRight() {
        double newX = posx + step;
        if (newX <= window_barriers[0]) {
            posx = newX;
            updateViewPosition();
        }
    }
    public void moveUp() {
        double newY = posy - step;
        if (newY >= 0) {
            posy = newY;
            updateViewPosition();
        }
    }
    public void moveDown() {
        double newY = posy + step;
        if (newY <= window_barriers[1]) {
            posy = newY;
            updateViewPosition();
        }
    }

    private void updateViewPosition() {
        view.setLayoutX(posx);
        view.setLayoutY(posy);
    }

    public Group getView() {
        return view;
    }

    public void initPositionAndWindow(double startX, double startY, int maxX, int maxY) {
        this.posx = startX;
        this.posy = startY;
        this.window_barriers = new int[]{maxX, maxY};
        updateViewPosition();
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void changeHealth(int delta) {
        this.health += delta;

        if (this.health < 0) {
            this.health = 0;
        }
    }

    public double getX() {
        return posx;
    }
    public double getY() {
        return posy;
    }
}
