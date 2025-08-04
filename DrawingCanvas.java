import javax.swing.*;
import java.util.ArrayList;
import java.awt.Graphics;
public class DrawingCanvas implements DrawingEngine {
    private ArrayList<Shape> shapes;


    public DrawingCanvas() {
        shapes = new ArrayList<>();
    }

    @Override
    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    @Override
    public void removeShape(Shape shape) {
        shapes.remove(shape);
    }

    @Override
    public Shape[] getShapes() {
        return shapes.toArray(new Shape[0]);
    }

    @Override
    public void refresh(Graphics canvas) {
        canvas.clearRect(0, 0, 800, 600);
        for (Shape shape : shapes) {
            shape.draw(canvas);
        }
    }

}
