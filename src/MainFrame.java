import javax.swing.JFrame;
import java.time.Instant;

public class MainFrame extends JFrame implements Runnable {

    private DrawPanel p;
    private Thread windowThread;
    int rows;
    int columns;

    public MainFrame(String display, int rows, int columns) {
        super(display);
        this.rows = rows;
        this.columns = columns;
        int frameWidth = 1000;
        int frameHeight = 800;
        p = new DrawPanel(rows, columns);
        this.add(p);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(frameWidth, frameHeight);
        this.setLocation(100, 10);
        this.setVisible(true);
        startThread();
    }

    public void startThread() {
        windowThread = new Thread(this);
        windowThread.start();
    }

    public void run() {
        while (true) {
            p.repaint();
        }
    }
}
