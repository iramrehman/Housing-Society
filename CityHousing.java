public class CityHousing {
    private HousingSociety[] societies;
    private int size;

    public CityHousing(int size) {
        societies = new HousingSociety[size];
        for(int i = 0; i<societies.length; i++) {
            societies[i] = new HousingSociety("LDA Avenue " + (i+1), 15);
        }
    }

    public HousingSociety findByName(String name) {
        for(HousingSociety s: societies) {
            if(s.getName().equals(name))
            return s;
        }
        return null;
    }

    public String discoverFirstRES1KanalCorner() {
        for (HousingSociety s : societies) {
            if (s != null) {
                for (Block b : s.getBlocks()) {
                    if (b != null) {
                        for (Plot[] row : b.getPlots()) {  // you'll need getPlots() in Block
                            for (Plot p : row) {
                                if (p instanceof CornerPlot &&
                                    p.getType() == PlotType.RES_1_KANAL &&
                                    p.isAvailable()) {
                                    return String.format("%s > %s > %s (%s)",
                                        s.getName(), b.getBlockName(), p.getPlotId(), p.toString());
                                }
                            }
                        }
                    }
                }
            }
        }
        return "No RES_1_KANAL corner plot found.";
    }

public String discoverFirstShopFacingMarket() {
    for (HousingSociety s : societies) {
        if (s != null) {
            for (Block b : s.getBlocks()) {
                Plot[][] plots = b.getPlots();
                if (plots.length >= 4) { 
                    for (Plot p : plots[3]) {
                        if (p != null && p.isAvailable() && p.getType() == PlotType.COMM_SHOP) {
                            return String.format("%s > %s > %s (%s)",
                                s.getName(), b.getBlockName(), p.getPlotId(), p.toString());
                        }
                    }
                }
            }
        }
    }
    return "No available COMM_SHOP facing the market found.";
}

public String discoverLargestAvailableResidential() {
    Plot largest = null;
    String societyName = "", blockName = "";
    for (HousingSociety s : societies) {
        for (Block b : s.getBlocks()) {
            for (Plot p : b.getAllPlots()) {
                if (p.isAvailable() && p.getType().name().startsWith("RES_")) {
                    if (largest == null || p.getArea() > largest.getArea()) {
                        largest = p;
                        societyName = s.getName();
                        blockName = b.getBlockName();
                    }
                }
            }
        }
    }
    if (largest != null)
        return String.format("%s > %s > %s (%s)", societyName, blockName, largest.getPlotId(), largest.toString());
    return "No residential plots available.";
}



}