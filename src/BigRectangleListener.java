import java.awt.*;

void main() {
    ArrayList<Rectangle> rectangles = new ArrayList<>();
    ArrayList<Rectangle> bigRectangles = new ArrayList<>();

    Filter filter = new BigRectangleFilter();

    double width, height, perimeter;

    rectangles.add(new Rectangle(0, 0, 2, 1));
    rectangles.add(new Rectangle(0, 0, 5, 3));
    rectangles.add(new Rectangle(0, 0, 1, 2));
    rectangles.add(new Rectangle(0, 0, 4, 4));
    rectangles.add(new Rectangle(0, 0, 3, 1));
    rectangles.add(new Rectangle(0, 0, 6, 2));
    rectangles.add(new Rectangle(0, 0, 2, 2));
    rectangles.add(new Rectangle(0, 0, 7, 1));
    rectangles.add(new Rectangle(0, 0, 1, 1));
    rectangles.add(new Rectangle(0, 0, 5, 5));

    System.out.printf("%-12s%-10s%-10s%-12s\n", "Rectangle", "Width", "Height", "Perimeter");
    System.out.printf("%-12s%-10s%-10s%-12s\n", "============", "==========",
            "==========", "============");

    for (int i = 0; i < rectangles.size(); i++) {
        Rectangle rect = rectangles.get(i);

        width = rect.getWidth();
        height = rect.getHeight();
        perimeter = 2 * (width + height);

        System.out.printf("%-12s%-10.1f%-10.1f%-12.1f\n",
                "Rectangle " + (i + 1), width, height, perimeter);

        if (filter.accept(rect)) {
            bigRectangles.add(rect);
        }
    }

    System.out.println("\n\nRectangles with perimeter > 10:");
    System.out.printf("%-12s%-10s%-10s%-12s\n", "Rectangle", "Width", "Height", "Perimeter");
    System.out.printf("%-12s%-10s%-10s%-12s\n", "============", "==========",
            "==========", "============");

    int rectNum;
    for (int i = 0; i < rectangles.size(); i++) {
        Rectangle rect = rectangles.get(i);

        if (filter.accept(rect)) {
            width = rect.getWidth();
            height = rect.getHeight();
            perimeter = 2 * (width + height);

            rectNum = i + 1;

            System.out.printf("%-12s%-10.1f%-10.1f%-12.1f\n",
                    "Rectangle " + rectNum, width, height, perimeter);
        }
    }

    System.out.println("=".repeat(30));
    System.out.println("Rectangles with big perimeters: " + bigRectangles.size());
    System.out.println("Total Rectangles: " + rectangles.size());


}