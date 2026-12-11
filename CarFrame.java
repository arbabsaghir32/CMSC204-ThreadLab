import javax.swing.JFrame;
import javax.swing.JLayeredPane;

public class CarFrame
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame();

        frame.setSize(300, 400);
        frame.setTitle("Cars");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        JLayeredPane pane = new JLayeredPane();
        frame.setContentPane(pane);
        frame.setVisible(true);

        CarQueue carQueue = new CarQueue();

        CarPanel component = new CarPanel(0, 0, 1, carQueue);
        CarPanel component1 = new CarPanel(80, 100, 2, carQueue);
        CarPanel component2 = new CarPanel(30, 200, 3, carQueue);

        component.setBounds(0, 0, pane.getWidth(), pane.getHeight());
        component1.setBounds(0, 0, pane.getWidth(), pane.getHeight());
        component2.setBounds(0, 0, pane.getWidth(), pane.getHeight());

        pane.add(component);
        pane.add(component1);
        pane.add(component2);

        carQueue.addToQueue();

        component.startAnimation();
        component1.startAnimation();
        component2.startAnimation();
    }
}