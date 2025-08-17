package restOrderMgmtSystem;

import java.util.HashMap;
import java.util.List;

public class Delivery {
    private final HashMap<String, Integer> distributingCentres = new HashMap<>();
    private final InventoryPerDC inventory;

    public Delivery() {
        initializeDistributingCentres();
        this.inventory = new InventoryPerDC();
    }

    private void initializeDistributingCentres() {
        distributingCentres.put("Bellandur", 560087);
        distributingCentres.put("Koramangala", 560034);
        distributingCentres.put("Whitefield", 560066);
    }

    // Find best DC for user (considering both distance and item availability)
    public String findBestDC(int userPinCode, List<String> requestedItems) {
        String bestDC = null;
        int minDistance = Integer.MAX_VALUE;

        for (String dcName : distributingCentres.keySet()) {
            int dcPincode = distributingCentres.get(dcName);
            int distance = Math.abs(userPinCode - dcPincode);

            // Check if DC has all requested items
            boolean hasAllItems = true;
            for (String itemName : requestedItems) {
                if (!inventory.isItemAvailableAtDC(dcName, itemName)) {
                    hasAllItems = false;
                    break;
                }
            }

            // Only consider DCs that have all items and are closer
            if (hasAllItems && distance < minDistance) {
                minDistance = distance;
                bestDC = dcName;
            }
        }

        return bestDC;
    }

    public int calculateDuration(int userPinCode, String bestDC) {
        int dcPincode = distributingCentres.get(bestDC);
        int distance = Math.abs(userPinCode - dcPincode);

        // Calculate duration based on distance
        if (distance <= 10) return 15;
        else if (distance <= 50) return 25;
        else if (distance <= 100) return 45;
        else if (distance <= 500) return 60;
        else return 90;
    }

    public void Payment(String mode, int amount){
        if(mode.equals("COD")){
            System.out.println("Order Placed");
            System.out.println("please pay the deliver partner");
        }else {
            System.out.println("Payement Completed");
            System.out.println("Order Placed");
        }
    }

}