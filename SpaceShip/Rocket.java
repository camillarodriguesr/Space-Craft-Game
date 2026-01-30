package SpaceShip;

import javafx.scene.paint.Color;

public class Rocket extends SpaceShips {
    public Rocket(Color mainColor, Color secondaryColor) {
        super(mainColor, secondaryColor, 30.0); //rockets are faster than satellites
        this.health = 100;
    }
}
