package Object;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import SpaceShip.SpaceShips;

public class Star extends SpaceObject {

    private int powerAmount = 10;

    public Star(double x, double y) {
        super(x, y, 8);
    }

    @Override
    protected void buildShape() {
        Circle c = new Circle(radius);
        c.setFill(Color.YELLOW);
        c.setStroke(Color.WHITE);
        view.getChildren().add(c);
    }

    public int getPower() {
        return powerAmount;
    }
    @Override
    public void applyEffect(SpaceShips ship) {
        ship.changeHealth(powerAmount);
    }
}