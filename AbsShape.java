import java.awt.*;
import java.util.*;

 public abstract class AbsShape implements Shape {

        protected Point position;
        protected Map<String, Double> properties = new HashMap<>();
        protected Color color = Color.BLACK;
        protected Color fillColor;
        protected int filled = 0;

        @Override
        public void setPosition(Point position) {
            this.position = position;
        }
        @Override
         public Point getPosition() {
            return position;
        }

        @Override
        public void setProperties(Map<String, Double> properties) {
            this.properties = properties;
        }

        @Override
        public Map<String, Double> getProperties() {
            return properties;
        }

        @Override
        public void setColor(Color color) {
            this.color = color;
        }

        @Override
        public Color getColor() {
            return color;
        }

        @Override
        public void setFillColor(Color color) {
            this.fillColor = color;
        }

        @Override
        public Color getFillColor() {
            return fillColor;
        }

        @Override
        public void draw(Graphics canvas) {

            }
}
