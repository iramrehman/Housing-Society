public class Plot {
    private String plotId;
    private PlotType type;
    private double price;
    private ShapeType shape;
    private boolean isAvailable; 
    private double area;

    public Plot(int street, int plot, PlotType type, double width, double depth) {
        this.plotId = String.format("%d-%03d", street, plot);
        this.type = type;
        this.price = type.getPrice();
        this.shape = ShapeType.RECTANGLE;
        this.area = width * depth;
        this.isAvailable = true;
    }

    public Plot(int street, int plot, PlotType type, double front, double back, double depth) {
        this.plotId = String.format("%d-%03d", street, plot);
        this.type = type;
        this.price = type.getPrice();
        this.shape = ShapeType.TRAPEZOID;
        this.area = (((front + back) / 2) * depth);
        this.isAvailable = true;
    }

    public Plot(int street, int plot, PlotType type, double w1, double d1, double w2, double d2) {
        this.plotId = String.format("%d-%03d", street, plot);
        this.type = type;
        this.price = type.getPrice();
        this.shape = ShapeType.L_SHAPE;
        this.area = ((w1 * d1) + (w2 * d2));
        this.isAvailable = true;
    }

    public String getPlotId() {
        return plotId;
    }

    public PlotType getType() {
        return type;
    }

    public ShapeType getShape() {
        return shape;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public double getArea() {
        return area;
    }

    public boolean book() {
        if(isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }

    public boolean cancel() {
        if(!isAvailable) {
            isAvailable = true;
            return true;
        }
        return false;
    }

    public String toString() {
        return String.format("Plot id: %s, Type: %s, Shape: %s, Area: %.2f, Price: %.2f, Available: %s",  plotId, type, shape, area, price, (isAvailable ? "true" : "false"));
    }

}