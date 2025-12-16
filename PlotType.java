public enum PlotType {
    RES_5_MARLA("RES_5_MARLA", 4_000_000), RES_10_MARLA("RES_10_MARLA", 7_500_000), 
    RES_1_KANAL("RES_1_KANAL", 14_000_000), COMM_SHOP("COMM_SHOP", 3_000_000), 
    COMM_OFFICE("COMM_OFFICE", 5_000_000), PARKING("PARKING", 200_000);

    private String name;
    private double price;

    PlotType(String name, double price) {
        this.name = name;
        this.price = price;
    }																				
    public String getName() {
        return name;
    } 

    public double getPrice() {
        return price;
    } 

    public void setPrice(double p) {
        this.price = p;
   } 
} 