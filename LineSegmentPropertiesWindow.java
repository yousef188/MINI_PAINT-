import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


public class LineSegmentPropertiesWindow extends JFrame {

    private JTextField xTextField;
    private JTextField yTextField;
    private JTextField endXTextField;
    private JTextField endXTextField1;
    private JPanel Container;
    private JButton addButton;

    public LineSegmentPropertiesWindow(MiniPaint miniPaint) {
        setContentPane(Container);
        setTitle("Line Segment Properties");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LineSegment lineSegment = new LineSegment();
                lineSegment.setPosition(new Point( Integer.parseInt(xTextField.getText()), Integer.parseInt(yTextField.getText())));
                Map<String, Double> properties = new HashMap<>();
                properties.put("endX", Double.parseDouble(endXTextField.getText()));
                properties.put("endY", Double.parseDouble(endXTextField1.getText()));
                lineSegment.setProperties(properties);
                miniPaint.addShape(lineSegment);
                dispose();
            }
        });

    }
}
