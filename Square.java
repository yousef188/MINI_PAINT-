import java.awt.*;
public class Square extends AbsShape {
    @Override

    public void draw(Graphics canvas) {
        canvas.setColor(color);
        canvas.drawRect(position.x, position.y,properties.get("side").intValue(), properties.get("side").intValue());
    }
}
