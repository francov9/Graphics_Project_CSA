public class Brick {
    private int start;
    private int end;
    private int y;
    public Brick(int start, int end) {
        y = 29;
        this.start = start;
        this.end = end;
    }

    public int getY() {
        return y;
    }

    public static boolean overlap(Brick a, Brick b){
        return a.getStart() <= b.getEnd() && b.getStart() <= a.getEnd();
    }

    public void setY(int n){
        y = n;
    }

    public int getStart() {
        return start;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public int getEnd() {
        return end;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    public String toString() {
        return "Start: " + start + " --- End: " + end;
    }
}