import java.util.ArrayList;
package models;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> points = new ArrayList<>();
    // addPoint(Point) - adds to the container
    public void addPoint(Point p){
        points.add(p);
    }
    // calculatePerimeter()
    public double calculatePerimeter(){
        double perimeter =0;
        perimeter += points.get(points.size()-1).distance(points.get(0));
        for(int i =0; i < (points.size()-1); i++){
            perimeter += points.get(i).distance(points.get(i+1));
        }
        return perimeter;
    }
    // getAverageSide()

    public double getAverageSide(){
        if (points.size() == 0){
            return 0;
        }
        double avrside = calculatePerimeter()/points.size();
        return avrside;
    }

    // getLongestSide()
    public double getLongest(){
        double longestside = points.get(points.size()-1).distance(points.get(0));
        for(int i =0; i < (points.size()-1); i++){
            double peremen = points.get(i).distance(points.get(i+1));
            if (peremen > longestside){
                longestside = peremen;
            }
        }
        return longestside;
    }
}
