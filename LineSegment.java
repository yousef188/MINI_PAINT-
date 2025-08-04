import java.awt.*;

public class LineSegment extends AbsShape {

    @Override
    public void draw(Graphics canvas) {
        canvas.setColor(color);
        canvas.drawLine(position.x, position.y, properties.get("endX").intValue(), properties.get("endY").intValue());
    }

}
