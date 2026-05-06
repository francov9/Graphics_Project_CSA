import java.awt.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.time.Clock;
import java.time.ZoneId;
import javax.swing.JPanel;

public class DrawPanel extends JPanel implements MouseListener {

    BrickLayout layout;
    static boolean running = false;
    private long startTime;
    private int rows;
    private int columns;

    public DrawPanel(int rows, int columns) {
        this.addMouseListener(this);
        layout = new BrickLayout("src/input_file", rows, columns);
        this.rows = rows;
        this.columns = columns;
        startTime = System.currentTimeMillis();
    }


    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        long currentTime = System.currentTimeMillis();
        long elapsedTime = currentTime - startTime;
        if (running && elapsedTime > 200) {
            layout.partTwo();
            startTime = System.currentTimeMillis();
        }
        int[][] grid = layout.getGrid();
        int spacing = (int)(0.15 * ((double) 800 /rows));
        int x = spacing;
        int y = spacing;
        int gap = 800/rows - spacing;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                Graphics2D g2 = (Graphics2D) g;
                // if this spot in the grid is set to 1, color it red
                g.drawRect(x, y, gap, gap);
                if (grid[r][c] == 1) {
                    g2.setColor(Color.RED);
                    g2.fillRect(x, y,  gap, gap);
                    g2.setColor(Color.BLACK);
                }
                x += gap + spacing;
            }
            x = spacing;
            y += gap + spacing;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        running = true;
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}