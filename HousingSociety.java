public class HousingSociety {
    private String name;
    private Block[] blocks;
    private int blockCount;

    public HousingSociety(String name, int marketShops) {
        this.name = name;
        this.blockCount = 0;
        blocks = new Block[3];

        for(int i=0; i<blocks.length; i++) {
            blocks[i] = new Block("Block " + (char)('A'+i) , 15);
            blockCount++;
        }
    }

     public String getName() {
         return name; 
     }

     public Block[] getBlocks() {
         return blocks; 
     }

    public void addBlock(Block b) {
        if(blockCount == blocks.length) {
            Block newBlocks[] = new Block[blocks.length*2];
               for(int i=0; i<blocks.length; i++) {
                   newBlocks[i] = blocks[i];
               }
               blocks = newBlocks;
        }
        blocks[blockCount++] = b;
    }

     public Block findBlockById(String blockName) {
         for(Block b:blocks) {
                 if(b.getBlockName().equals(blockName))
                 return b;
         }
         return null;
     }

     public boolean bookPlot(String blockName, String plotId) {
         Block b = findBlockById(blockName);
         if(b != null) {
             return b.bookPlot(plotId);
         }
         return false;
     }

     public boolean cancelPlot(String blockName, String plotId) {
         Block b = findBlockById(blockName);
         if(b != null) {
             return b.cancelPlot(plotId);
         }
         return false;
     }

     public int totalAvailableByType(PlotType type) {
         int total = 0;
         for(Block b: blocks) {
             Plot[] plots = b.findAllByType(type);
             for(Plot p: plots) {
                 if(p.isAvailable())
                 total++;
             }
         }
         return total; 
     }

     public Plot findByType(PlotType type) {
         for(Block b: blocks) {
             if(b!=null) {
                 Plot p = b.findByType(type);
                 if(p!= null) {
                     return p;
                 }
             }
         }
         return null; 
     }

     public int totalPlots() {
         int total = 0;
         for(Block b: blocks) {
             if(b!= null) {
                 total += b.getTotalPlots();
             }
         }
         return total;
     }

     public void summary() {
         System.out.println("Housing Society: " + name);
         for (Block b : blocks) {
             if (b != null) {
             b.summary();
             }
         }
     } 


}