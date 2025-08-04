import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;


public class SquarePropertiesWindow extends JFrame {
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JButton addButton;
    private JPanel Container;

    public SquarePropertiesWindow(MiniPaint miniPaint) {
        setContentPane(Container);
        setTitle("Square Properties");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Square square = new Square();
                square.setPosition(new Point(Integer.parseInt(textField1.getText()), Integer.parseInt(textField2.getText())));
                Map<String, Double> properties = new HashMap<>();
                properties.put("side", Double.parseDouble(textField3.getText()));
                square.setProperties(properties);
                miniPaint.addShape(square);
                dispose();
            }
        });
    }
}
