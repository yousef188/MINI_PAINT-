import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class MiniPaint extends JFrame {
    DrawingEngine DrawingEngine = new DrawingCanvas();
    private Graphics canvas;
    private JComboBox<String> comboBox1;
    private JPanel Container;
    private JButton circleButton;
    private JButton lineSegmentButton;
    private JButton squareButton;
    private JButton rectangleButton1;
    private JButton colorizeButton;
    private JButton deleteButton;
    private JPanel canvasPanel;
    private JButton refreshButton;

    public MiniPaint () {
        setContentPane(Container);
        setTitle("Mini Paint");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        canvas = canvasPanel.getGraphics();
        canvasPanel.setBackground(Color.WHITE);


        circleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CirclePropertiesWindow(MiniPaint.this);
            }
        });

        lineSegmentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LineSegmentPropertiesWindow(MiniPaint.this);
            }
        });

        squareButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SquarePropertiesWindow(MiniPaint.this);

            }
        });

        rectangleButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               new RectanglePropertiesWindow(MiniPaint.this);
            }
        });

        colorizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JColorChooser colorChooser = new JColorChooser();
                Color color = colorChooser.showDialog(null, "Choose a color",null);
                colorizeSelectedShape(color);
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                 deleteSelectedShape();
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DrawingEngine.refresh(canvas);
            }
        });
        canvasPanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                super.componentShown(e);
                DrawingEngine.refresh(canvas);
            }
        });
    }


    public void addShape(Shape shape) {
        DrawingEngine.addShape(shape);
        if(shape instanceof Circle){
            comboBox1.addItem("Circle" + comboBox1.getItemCount());
        }else if(shape instanceof LineSegment){
            comboBox1.addItem("LineSegment" + comboBox1.getItemCount());
        }else if(shape instanceof Square){
            comboBox1.addItem("Square" + comboBox1.getItemCount());
        }else if(shape instanceof Rectangle){
            comboBox1.addItem("Rectangle" + comboBox1.getItemCount());
        }
        shape.draw(canvas);
    }

    private void colorizeSelectedShape(Color color) {
        Shape shape =DrawingEngine.getShapes()[comboBox1.getSelectedIndex()];
        shape.setFillColor(color);
        shape.setColor(color);
        DrawingEngine.refresh(canvas);
    }

    private void deleteSelectedShape() {
        Shape shape = DrawingEngine.getShapes()[comboBox1.getSelectedIndex()];
        DrawingEngine.removeShape(shape);
        comboBox1.removeItemAt(comboBox1.getSelectedIndex());
        DrawingEngine.refresh(canvas);
    }



    public static void main (String[] args){
       new MiniPaint();
   }
}
