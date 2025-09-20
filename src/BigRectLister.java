import java.awt.*;
import java.util.ArrayList;

public class BigRectLister{
    public static void main(String[] args) {
        BigRectangleFilter bigRectangleFilter = new BigRectangleFilter();

        ArrayList<Rectangle> rectList = new ArrayList<Rectangle>();

        rectList.add(new Rectangle(3,1));
        rectList.add(new Rectangle(2,2));
        rectList.add(new Rectangle(1,9));
        rectList.add(new Rectangle(5,3));
        rectList.add(new Rectangle(6,2));
        rectList.add(new Rectangle(3,4));
        rectList.add(new Rectangle(6,3));
        rectList.add(new Rectangle(1,2));
        rectList.add(new Rectangle(2,3));
        rectList.add(new Rectangle(5,4));

        System.out.println("All rectangles in the list are: ");
        for(Rectangle r : rectList){
            int perimeter = 2*(r.width + r.height);
            System.out.println("Width: " + r.getWidth() + ", Height: " + r.getHeight()+", Perimeter: " + perimeter);
        }

        System.out.println("\nBig rectangles (perimeter > 10): ");
        for(Rectangle r : rectList){
            if(bigRectangleFilter.accept(r)){
                int perimeter = 2*(r.width + r.height);
                System.out.println("Width: " + r.getWidth() + ", Height: " + r.getHeight() +", Perimeter: " + perimeter);
            }
        }

    }

}
