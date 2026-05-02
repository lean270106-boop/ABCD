package BaiHinh;

public class Point {
    private int x;
    private int y;

    public Point(){
        x = 0;
        y = 0;
    }
    public Point( int xValue, int yValue){
        this.x = xValue;
        this.y = yValue;
    }

    public int getX(){ return x; }
    public void setX(int xValue){ this.x = xValue; }
    public int getY(){ return y; }
    public void setY(int yValue){ this.y = yValue; }

    public String toString() {
        return "[" + x + "," + y + "]";
    }
}
