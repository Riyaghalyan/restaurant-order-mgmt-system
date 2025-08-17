package restOrderMgmtSystem;

import java.util.List;
import java.util.UUID;

public class Item {

    private final String itemName;
    private final String itemId;
    private final List<String> itemContents;
    private final int price;


    public Item(String itemName, List<String> itemContents, int price) {
        this.itemName = itemName;
        this.itemId = UUID.randomUUID().toString().replace("-", "");;
        this.itemContents = itemContents;
        this.price = price;
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getPrice() {
        return price;
    }

    public List<String> getItemContents() {
        return itemContents;
    }
}
