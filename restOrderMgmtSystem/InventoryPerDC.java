package restOrderMgmtSystem;

import java.util.*;

public class InventoryPerDC {

    private final HashMap<String, HashMap<String, Item>> dcInventory = new HashMap<>();

    public InventoryPerDC() {
        initializeDCInventories();
    }

    public HashMap<String, HashMap<String, Item>> getDcInventory() {
        return dcInventory;
    }

    private void initializeDCInventories() {

        HashMap<String, Item> bellandurInventory = new HashMap<>();
        bellandurInventory.put("Poha", new Item("Poha", Arrays.asList("rice", "spices"), 50));
        bellandurInventory.put("Dosa", new Item("Dosa", Arrays.asList("rice", "lentils"), 80));
        bellandurInventory.put("Chai", new Item("Chai", Arrays.asList("milk", "tea leaves", "ginger"), 20));
        bellandurInventory.put("Badam Milk", new Item("Badam Milk", Arrays.asList("milk", "almonds", "sugar", "cardamom"), 30));
        bellandurInventory.put("Chowmein", new Item("Chowmein", Arrays.asList("noodles", "vegetables", "soy sauce", "spices"), 70));
        bellandurInventory.put("Sandwich", new Item("Sandwich", Arrays.asList("bread", "vegetables", "cheese", "butter"), 60));
        bellandurInventory.put("Idli Sambhar", new Item("Idli Sambhar", Arrays.asList("rice", "lentils", "sambhar", "chutney"), 90));

        HashMap<String, Item> koramangalaInventory = new HashMap<>();
        koramangalaInventory.put("Poha", new Item("Poha", Arrays.asList("rice", "spices"), 50));
        koramangalaInventory.put("Chai", new Item("Chai", Arrays.asList("milk", "tea leaves", "ginger"), 20));
        koramangalaInventory.put("Sandwich", new Item("Sandwich", Arrays.asList("bread", "vegetables", "cheese", "butter"), 60));
        koramangalaInventory.put("Idli Sambhar", new Item("Idli Sambhar", Arrays.asList("rice", "lentils", "sambhar", "chutney"), 90));

        HashMap<String, Item> whitefieldInventory = new HashMap<>();
        whitefieldInventory.put("Dosa", new Item("Dosa", Arrays.asList("rice", "lentils"), 80));
        whitefieldInventory.put("Chai", new Item("Chai", Arrays.asList("milk", "tea leaves", "ginger"), 20));
        whitefieldInventory.put("Badam Milk", new Item("Badam Milk", Arrays.asList("milk", "almonds", "sugar", "cardamom"), 30));
        whitefieldInventory.put("Chowmein", new Item("Chowmein", Arrays.asList("noodles", "vegetables", "soy sauce", "spices"), 70));

        dcInventory.put("Bellandur", bellandurInventory);
        dcInventory.put("Koramangala", koramangalaInventory);
        dcInventory.put("Whitefield", whitefieldInventory);
    }

    public boolean isItemAvailableAtDC(String dcName, String itemName) {
        HashMap<String, Item> inventory = dcInventory.get(dcName);
        return inventory != null && inventory.containsKey(itemName);
    }

    public void searchAndAddToCart(String dcName, String itemName, List<String> cart) {
        HashMap<String, Item> inventory = dcInventory.get(dcName);

        if (inventory == null) {
            System.out.println("DC " + dcName + " not found!");
            return;
        }

        Item item = inventory.get(itemName);
        if (item == null) {
            System.out.println(itemName + " currently not available at " + dcName + " DC");
        } else {
            System.out.println("Found: " + itemName + " at " + dcName + " DC for ₹" + item.getPrice());
            cart.add(item.getItemName());
        }
    }
    public HashMap<String, Item> getDCInventory(String dcName) {
        return dcInventory.get(dcName);
    }

    public List<String> findDCsWithItem(String itemName) {
        List<String> availableDCs = new ArrayList<>();

        for (Map.Entry<String, HashMap<String, Item>> entry : dcInventory.entrySet()) {
            if (entry.getValue().containsKey(itemName)) {
                availableDCs.add(entry.getKey());
            }
        }
        return availableDCs;
    }
    public int checkout(String bestDC, List<String> requestedItems) {
        int totalAmount = 0;
        HashMap<String, Item> items = dcInventory.get(bestDC);
        for(String s : requestedItems){
            Item item = items.get(s);
            totalAmount += item.getPrice();
        }
        return totalAmount;
    }



}
