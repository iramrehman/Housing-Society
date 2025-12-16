public class CommercialMarket {
    private Shop[] shops;

    public CommercialMarket(int size) {
        if(size >= 12 && size <=20) { 
            shops = new Shop[size];
            for(int i = 0; i<shops.length; i++) {
                shops[i] = new Shop("M-" + (i+1));
            }
        }
        else {
            System.out.println("Invalid market size! Must be between 12 and 20.");
            shops = new Shop[0];
        }
    }

    public Shop[] findVacant(int n) {
        int count = 0;
 
        for(Shop s:shops) {
            if(s.isAvailable()) { 
                count++;
                if(count == n) break; 
            }
        }
        
        Shop[] result = new Shop[count];
        int idx = 0;
        for(Shop s:shops) {
            if(s.isAvailable()) {
            result[idx++] = s; 
                if(idx == count)
                    break;
            }
        }
        return result;
    }

    public boolean bookShop(String id) {
        for(Shop s:shops) {
            if(s.getId().equals(id))
                return s.book();
        }
        return false;
    } 

    public int[] findVacantAndBooked() {
        int vacant = 0, booked = 0;
        for(Shop s:shops) {
            if(s.isAvailable() == true) {
                vacant++;
            }
            else if(s.isAvailable() == false) {
                booked++;
            }
        }
        return new int[]{vacant, booked};
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Market Summary:\n");
        sb.append("Total Shops: ").append(shops.length).append("\n");
            for (Shop s : shops) {
                sb.append(s.toString()).append("\n");
            }
    return sb.toString();

    }

    public String getName() {
        return "Commercial Market";
}

    public int countVacantShops() {
        int count = 0;
        for (Shop s : shops) {
            if (s != null && s.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public Shop[] getVacantShops(int n) {
        return findVacant(n); 
    }

}