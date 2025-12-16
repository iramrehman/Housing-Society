public class Main {
    public static void main(String[] args) {
        CityHousing lahore = new CityHousing(2);

        HousingSociety s1 = lahore.findByName("LDA Avenue 1");
        Block blockA = s1.findBlockById("Block A");
        blockA.bookPlot("3-007");

        blockA.bookPlot("3-007");

        blockA.cancelPlot("3-007");

        blockA.summary();

        System.out.println(lahore.discoverFirstRES1KanalCorner());

        System.out.println(lahore.discoverFirstShopFacingMarket());

        System.out.println(lahore.discoverLargestAvailableResidential());

        Block blockC = s1.findBlockById("Block C");
        Shop[] vacant = blockC.getMarket().getVacantShops(3);
        System.out.println("First 3 vacant shops in Block C Market:");
        for (Shop sh : vacant)
            System.out.println("  " + sh);
    }
}
