import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.*;


// This panel represents the animated part of the view with the car images.
// It observes the cars and repaints when one of them moves.

public class DrawPanel extends JPanel implements CarObserver {
    private final ArrayList<Car> cars;
    private int car_width = Config.CAR_WIDTH;
    private int car_height = Config.CAR_HEIGHT;

    // Initializes the panel and reads the images
    private final Map<String, BufferedImage> images = new HashMap<>();

    public DrawPanel(int x, int y, ArrayList<Car> cars) {
        this.cars = cars;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        for (Car car : cars) {
            car.addObserver(this);
            try {
                images.put(car.getModelName(),
                        ImageIO.read(DrawPanel.class.getResourceAsStream("pics/" + car.getModelName() + ".jpg")));
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    // This method is called each time the panel updates/refreshes/repaints itself

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car : cars) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            g.drawImage(images.get(car.getModelName()), x, y, car_width, car_height, null);
        } // see javadoc for more info on the parameters
    }

    @Override
    public void update() {
        repaint();
    }
}