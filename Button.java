import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.Group;

// A simple custom "button" composed of a rectangle and a text label.
public class Button {
    private Rectangle rect;
    private Group group;
    private Text label;

    public Button(double x, double y, double w, double h, String text, Color fill, Color stroke) {
        // Draw the rectangle
        rect = new Rectangle(x, y, w, h);
        rect.setFill(fill);
        rect.setStroke(stroke);
        rect.setStrokeWidth(2);

        // Draw the label text (rough centering)
        label = new Text(x + w / 4, y + h / 1.7, text);

        // Combine rectangle and text into one group
        group = new Group(rect, label);
    }

    // Returns the full visual object so MainApp can add it to the scene
    public Group getView() {
        return this.group;
    }
}