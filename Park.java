public class Park {
    private String name;
    private ShapeType shape;
    private double width; 
    private double height;
    private double area;

    public Park(String name, double width, double height) {
        this.name = name;
        this.shape = ShapeType.RECTANGLE;
        this.width = width;
        this.height = height;
        this.area = width*height;
    }

    public double getArea() { 
        return area; 
    }

    public double getWidth() { 
        return width; 
    }

    public double getHeight() { 
        return height; 
    }

    public String getName() {
        return name; 
    }
 
    public ShapeType getShape() {
        return shape;
    }

    public String toString() {
        return String.format("Park Name: %s, Shape: %s, Area: %.02f", name, shape, area);
    }
}