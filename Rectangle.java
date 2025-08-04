import java.awt.*;

public class Rectangle extends AbsShape{
    @Override
    public void draw(Graphics canvas) {
        canvas.setColor(color);
        canvas.drawRect(position.x, position.y, properties.get("width").intValue(), properties.get("height").intValue());
        //canvas.fillRect(position.x, position.y, properties.get("width").intValue(), properties.get("height").intValue());
    }
}
