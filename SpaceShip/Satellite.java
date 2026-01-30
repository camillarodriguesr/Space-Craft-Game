package SpaceShip;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.Group;

public class Satellite extends SpaceShips {

    public Satellite(Color mainColor, Color secondaryColor) {
        super(mainColor, secondaryColor, 15.0);
        this.health = 150;
    }

    @Override
    protected void buildBaseShip() {
        // get the same Group the parent uses and clear the rocket shapes
        Group view = getView();
        view.getChildren().clear();

        // ==== BODY (centered at 0,0) ====
        // x = -25, y = -10 so the rectangle is centered around (0,0)
        Rectangle body = new Rectangle(-20, -10, 40, 20);
        body.setFill(mainColor);

        // ==== PANEL BARS ====
        Rectangle bar = new Rectangle(-40, -3, 80, 6);
        bar.setFill(secondaryColor.darker());

        // ==== SOLAR PANELS ====
        Rectangle leftPanel = new Rectangle(-65, -12, 25, 25);
        leftPanel.setFill(secondaryColor);

        Rectangle rightPanel = new Rectangle(40, -12, 25, 25);
        rightPanel.setFill(secondaryColor);

        // ==== ANTENNA (mast + dish) ====
        Rectangle mast = new Rectangle(-2, -35, 4, 20);
        mast.setFill(Color.SILVER);

        Circle dish = new Circle(0, -38, 7);
        dish.setFill(Color.LIGHTGRAY);

        // Circle
        Circle sensor = new Circle(0, 0, 4);
        sensor.setFill(Color.WHITE);

        view.getChildren().addAll(
                leftPanel, rightPanel,
                bar,
                body,
                mast, dish,
                sensor
        );
    }
}
