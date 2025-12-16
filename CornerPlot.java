public class CornerPlot extends Plot {
    private double secondFrontWidth;
    private double area;
    final double premiumPercent = 8;

    public CornerPlot(int street, int plot, PlotType type, double width, double depth, double secondFrontWidth)      {
        super(street, plot, type, width, depth);
        this.area = (width + secondFrontWidth) * depth / 2;
        this.secondFrontWidth = secondFrontWidth;
        double base = type.getPrice();
        double premium = base * 1.08;
        type.setPrice(premium);
    } 

    public double getArea() {
        return area;
    }

    public double getSecondFrontWidth() {
        return secondFrontWidth;
    }

    public double applyCornerPremium() {
        double result = getType().getPrice() * (1+(premiumPercent/100));
        return result;
    }

    public String toString() {
        return String.format("%s, Price Increase: %.02f", super.toString(), applyCornerPremium());
    }
}