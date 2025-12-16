public class Block {
    private String blockName;
    private Plot[][] plots;
    private Park[] parks;
    private int parkCount;
    private CommercialMarket market;

    public Block(String name, int marketShops) {
        this.blockName = name;
        
        int[] streetLengths = {10, 11, 12, 13, 14};
        plots = new Plot[streetLengths.length][];

        for(int i = 0; i<streetLengths.length; i++) {
            plots[i] = new Plot[streetLengths[i]];

            for (int j = 0; j < streetLengths[i]; j++) {
                PlotType type = determineType(i + 1);

                if ((j + 1) % 5 == 0) {
                    type = PlotType.PARKING;
                }
                else if ((i + 1) <= 3 && (j + 1) % 4 == 0) {
                    plots[i][j] = new CornerPlot((i + 1), (j + 1), type, 10.0, 12.0, 30.0);
                    continue;
                }

                plots[i][j] = new Plot((i + 1), (j + 1), type, 10.0, 12.0);
            }
        }
        parks = new Park[2];
        parkCount = 0;

    addPark(new Park("Central Park", 40.0, 30.0));
        if (Math.random() > 0.5)
    addPark(new Park("Mini Park", 25.0, 20.0));

    market = new CommercialMarket(marketShops);
    }

    public PlotType determineType(int streets) {
        if(streets == 1)
            return PlotType.RES_5_MARLA;
        else if(streets == 2)
            return PlotType.RES_10_MARLA;
        else if(streets == 3)
            return PlotType.RES_1_KANAL;
        else if(streets == 4)
            return PlotType.COMM_SHOP;
        else if(streets == 5)
            return PlotType.COMM_OFFICE;
        return PlotType.RES_5_MARLA;
     }

     public Plot[][] getPlots() {
         return plots;
     }
 
     public String getBlockName() {
         return blockName; 
     }

    public void addPark(Park p) {
        if (parkCount == parks.length) {
            Park[] bigger = new Park[parks.length * 2];
            for (int i = 0; i < parks.length; i++) bigger[i] = parks[i];
            parks = bigger;
        }
        parks[parkCount++] = p;
    }

    public Park[] getParks() { return parks; }
    public int getParkCount() { return parkCount; }

    public CommercialMarket getMarket() { return market; }

     public Plot findByType(PlotType type) {
         for(Plot[] rows:plots) {
             for(Plot p:rows) {
                 if(p.getType().equals(type))
                 return p;
             }
         }
         return null;
     }         

     public Plot findPlotById(String plotId) {
         for(Plot[] rows:plots) {
             for(Plot p:rows) {
                 if(p.getPlotId().equals(plotId))
                 return p;
             }
         }
         return null;
     }

     public Plot[] findAllByType(PlotType type) {
         int count = 0;
         for(Plot[] rows:plots) {
             for(Plot p:rows) {
                 if(p.getType().equals(type)) {
                 count++;
                 }
             }
         }

         Plot[] result = new Plot[count];
         int idx = 0;
         for(Plot[] rows:plots) {
             for(Plot p:rows) {
                 if(p.getType().equals(type)) {
                     result[idx++] = p;     
                 }
             }
         }
         return result;
     }

     public boolean bookPlot(String plotId) {
         Plot p = findPlotById(plotId);
         if(p != null) {
             return p.book();
         }
         return false;
     }

     public boolean cancelPlot(String plotId) {
         Plot p = findPlotById(plotId);
         if(p != null) {
             return p.cancel();
         }
         return false;
     }

    public int getTotalPlots() {
        int count = 0;
        for(Plot[] p : plots) {
            count += p.length; 
        }
        return count;
    }

    public void summary() {
        System.out.println("Block: " + blockName);
        System.out.println("---- PLOTS ----");
        for (Plot[] row : plots) {
            for (Plot p : row) {
                System.out.println(p.toString());
            }
        }
       System.out.println("  --- Amenities ---");
       for (int i = 0; i < parkCount; i++) {
       System.out.println("  Park: " + parks[i]);
       }
       if (market != null) {
       System.out.println("  Market: " + market.getName() + " (" +    market.countVacantShops() + " vacant shops)");
       }
       System.out.println();

    }

    public Plot[] getAllPlots() {
        int total = getTotalPlots();
        Plot[] all = new Plot[total];
        int index = 0;
        for (Plot[] street : plots) {
            for (Plot p : street) {
                all[index++] = p;
            }
        }
        return all;
    }


}