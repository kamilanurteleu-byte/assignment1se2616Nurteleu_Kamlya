package models;

public class Point {
    private double x;
    private double y;

    // constructor having both parameters
    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }
    // distance(Point dest) - distance from current point to the dest point
    public double distance(Point dest){
        double dx = Math.pow((dest.x - this.x), 2);
        double dy = Math.pow((dest.y - this.y), 2);
        return Math.sqrt(dx+ dy);
    }
    // toString
    public String toString(){
        return "(" + x + ", " + y + ")";
    }
}
