import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class BrickLayout {

    private ArrayList<Brick> bricks;
    private final int rows;
    private final int columns;
    private int[][] grid;
    private ArrayList<Brick> fallenBricks = new ArrayList<>();

    public BrickLayout(String inputFile, int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        //ArrayList<String> fileData = getFileData(inputFile);
        ArrayList<String> fileData = generateData();
        bricks = new ArrayList<Brick>();
        for (String line : fileData) {
            String[] points = line.split(",");
            int start = Integer.parseInt(points[0]);
            int end = Integer.parseInt(points[1]);
            Brick b = new Brick(start, end);
            bricks.add(b);
        }
        fallenBricks = new ArrayList<>();
        grid = new int[this.rows][this.columns];
    }

    public int[][] getGrid() {
        return grid;
    }

    public void partTwo(){
        if(!bricks.isEmpty()){
            Brick brick = bricks.getFirst();
            brick.setY(0);
            for(Brick fallen : fallenBricks){
                fallen.setY(fallen.getY() + 1);
            }
            fallenBricks.addFirst(brick);
            bricks.removeFirst();
            grid = new int[rows][columns];
            for(Brick fallen : fallenBricks){
                for(int c = fallen.getStart(); c <= fallen.getEnd(); c++){
                    grid[fallen.getY()][c] = 1;
                }
            }
        }else{
            for(Brick fallen : fallenBricks){
                boolean collides = fallen.getY() == rows - 1;
                if(collides){continue;}
                for(int c = fallen.getStart(); c <= fallen.getEnd(); c++){
                    if(grid[fallen.getY() + 1][c] == 1){
                        collides = true;
                        break;
                    }
                }
                if(!collides){
                    fallen.setY(fallen.getY() + 1);
                    for(int c = fallen.getStart(); c <= fallen.getEnd(); c++){
                        grid[fallen.getY()][c] = 1;
                        grid[fallen.getY() - 1][c] = 0;
                    }
                }
            }
        }
    }

    public void dropOneBrick() {
        Brick brick = bricks.getFirst();
        bricks.remove(brick);
        for(Brick fallen : fallenBricks){
            if(Brick.overlap(fallen, brick) && fallen.getY() - 1 < brick.getY()){
                brick.setY(fallen.getY() - 1);
            }
        }
        for(int c = brick.getStart(); c <= brick.getEnd(); c++){
            grid[brick.getY()][c] = 1;
        }
        fallenBricks.add(brick);
    }

    public  ArrayList<String> getFileData(String fileName) {
        File f = new File(fileName);
        Scanner s = null;
        try {
            s = new Scanner(f);
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found.");
            System.exit(1);
        }
        ArrayList<String> fileData = new ArrayList<String>();
        while (s.hasNextLine())
            fileData.add(s.nextLine());
        return fileData;
    }

    private ArrayList<String> generateData(){
        ArrayList<String> bricks = new ArrayList<>();
        for(int r = 0; r < rows; r++){
            int a = (int) (columns * Math.random());
            int b = (int) (columns * Math.random());
            if(a > b){
                bricks.add(b + "," + a);
            }else if(b > a){
                bricks.add(a + "," + b);
            }else{
                r--;
            }
            System.out.println(bricks.getLast());
        }
        return bricks;
    }
}