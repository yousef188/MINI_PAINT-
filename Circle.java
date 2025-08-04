import java.awt.*;

class Circle extends AbsShape {

    @Override
    public void draw(Graphics canvas) {
        canvas.setColor(color);
     //   canvas.fillOval(position.x, position.y, properties.get("radius").intValue(), properties.get("radius").intValue());
        canvas.drawOval(position.x, position.y, properties.get("radius").intValue(), properties.get("radius").intValue());

    }

}
