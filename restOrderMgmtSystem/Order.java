package restOrderMgmtSystem;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Order {

    private final HashMap<String, User> users = new HashMap<>();
    private final InventoryPerDC inventoryPerDC;
    private final Delivery delivery;

    public Order() {
        this.inventoryPerDC = new InventoryPerDC();
        this.delivery = new Delivery();
        defaultUser();

    }

    private void addUsers(String userName) {

    }

    private HashMap<String, User> getUsers() {
        return users;
    }

    private void defaultUser() {
        users.put("riya", new User("riya", 91919191, 560088, "Bridage Utopia, Varthur road"));
    }

    public void placeOrder(String userName, List<String> itemList, String userSelectedDC) {
        int userPincode = getPincodeByUsername(userName);
        processOrder(userPincode, itemList, userSelectedDC);
    }

    public void processOrder(int userPinCode, List<String> requestedItems, String userSelectedDC) {
        String bestDC = delivery.findBestDC(userPinCode, requestedItems);

        if (bestDC != null) {
            int duration = delivery.calculateDuration(userPinCode, bestDC);
            int total = inventoryPerDC.checkout(bestDC, requestedItems);
            System.out.println("Total Amount: ₹" + total);
            Scanner scn = new Scanner(System.in);
            System.out.println("\nSelect Payment Mode:");
            System.out.println("1. Cash on Delivery (COD)");
            System.out.println("2. Credit/Debit Card");
            System.out.println("3. UPI");
            System.out.println("4. Net Banking");
            String paymentMethod = scn.nextLine();
            System.out.println("Payment Method: " + paymentMethod);
            System.out.println("✅ Order confirmed! Delivery in " + duration + " minutes.");
            if(bestDC.equals(userSelectedDC)){
                System.out.println("Order will be delivered in " + duration + "minutes");
            } else{
                System.out.println("Order will be delivered from " + bestDC + " DC in " + duration + " minutes");
            }

        } else {
            System.out.println("Sorry, not all items are available at nearby DCs");

            for (String item : requestedItems) {
                List<String> availableDCs = inventoryPerDC.findDCsWithItem(item);
                System.out.println(item + " available at: " + availableDCs);
            }
        }
    }

    public int getPincodeByUsername(String username) {
        User user = users.get(username);
        if(user != null){
            return user.getPinCode();
        }
        System.out.println("Pls Register to add items in your cart");
        return -1;
    }

    public void selectDC() {
        HashMap<String, HashMap<String, Item>> allDC = inventoryPerDC.getDcInventory();
        for (String dc : allDC.keySet()) {
            System.out.println(dc);
        }

    }

    public void showItemAtChoosenDC(String dcName) {
        HashMap<String, Item> itemsAtSelectedDC = inventoryPerDC.getDCInventory(dcName);
        for (Map.Entry<String, Item> entry : itemsAtSelectedDC.entrySet()) {
            String key = entry.getKey();
            Item item = entry.getValue();
            System.out.println("Item :" + key + "\n" +
                    " Contents:" + item.getItemContents() + " Price:" + item.getPrice());
        }
    }


}
