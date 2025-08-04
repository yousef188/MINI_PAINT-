import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

public class CirclePropertiesWindow extends JFrame {
    private JPanel Container;
    private JTextField xTextField;
    private JTextField yTextField;
    private JTextField radiusTextField;
    private JButton addButton;

    public CirclePropertiesWindow(MiniPaint miniPaint) {
        setContentPane(Container);
        setTitle("Circle Properties");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Circle circle = new Circle();
                circle.setPosition(new Point( Integer.parseInt(xTextField.getText()), Integer.parseInt(yTextField.getText())));
                Map<String, Double> properties = new HashMap<>();
                properties.put("radius", Double.parseDouble(radiusTextField.getText()));
                circle.setProperties(properties);
                miniPaint.addShape(circle);
                dispose();
            }
        });

    }

}
