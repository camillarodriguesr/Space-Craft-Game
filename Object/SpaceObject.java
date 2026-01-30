package Object;
import SpaceShip.SpaceShips;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;

public abstract class SpaceObject {

    protected double x, y;
    protected double radius;
    protected Group view;

    public SpaceObject(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.view = new Group();
        buildShape();
        updatePosition();
    }

    protected abstract void buildShape();

    protected void updatePosition() {
        view.setLayoutX(x);
        view.setLayoutY(y);
    }

    public Group getView() {
        return view;
    }

    public boolean collidesWith(double shipX, double shipY, double shipRadius) {
        double dx = (x - shipX);
        double dy = (y - shipY);
        double distance = Math.sqrt(dx*dx + dy*dy);
        return distance < (radius + shipRadius);
    }

    // Adding effects to health
    public abstract void applyEffect(SpaceShips ship);

    public double getX() { return x; }
    public double getY() { return y; }

}
