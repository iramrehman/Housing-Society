public class Shop {
    private String id;
    private double price;
    private boolean available;
    private PlotType type;
    private ShapeType shape;
    private static int counter = 1;

    public Shop(String id) {
         this.id = String.format("S-%03d", counter++);
         this.type = PlotType.COMM_SHOP;
         this.shape = ShapeType.RECTANGLE;
         this.price = type.getPrice();
         this.available = true;
    }

    public double getPrice() { 
        return price; 
    }

    public String getId() {
        return id; 
    }
 
    public ShapeType getShape() {
        return shape;
    }

    public PlotType getType() {
        return type;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean book() {
        if(available) {
            available = false;
            return true;
        }
        return false;
    }

    public boolean cancel() {
        if(!available) {
            available = true;
            return true;
        }
        return false;
    }

    public String toString() {
        return String.format("Shop Id: %s, Price: %.02f, Available: %s", id, price, (available ? "true" : "false"));
    }

}