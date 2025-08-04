import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;


public class RectanglePropertiesWindow extends JFrame {
    private JTextField xTextField;
    private JTextField yTextField;
    private JTextField lengthTextField;
    private JTextField widthTextField;
    private JButton addButton;
    private JPanel Container;

    public RectanglePropertiesWindow(MiniPaint miniPaint) {
        setContentPane(Container);
        setTitle("Rectangle Properties");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Rectangle rectangle = new Rectangle();
                rectangle.setPosition(new Point(Integer.parseInt(xTextField.getText()), Integer.parseInt(yTextField.getText())));
                Map<String, Double> properties = new HashMap<>();
                properties.put("height", Double.parseDouble(lengthTextField.getText()));
                properties.put("width", Double.parseDouble(widthTextField.getText()));
                rectangle.setProperties(properties);
                miniPaint.addShape(rectangle);
                dispose();
            }
        });
    }
}
