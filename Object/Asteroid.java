package Object;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import SpaceShip.SpaceShips;

public class Asteroid extends SpaceObject {

    private int damageAmount = -20;

    public Asteroid(double x, double y) {
        super(x, y, 12);  // radius will be bigger since they are going to be more damaging
    }

    @Override
    protected void buildShape() {
        Circle c = new Circle(radius);
        c.setFill(Color.DARKGRAY);
        c.setStroke(Color.BLACK);
        view.getChildren().add(c);
    }

    public int getDamage() {
        return damageAmount;
    }
    @Override
    public void applyEffect(SpaceShips ship) {
        ship.changeHealth(damageAmount);
    }
}