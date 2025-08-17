package restOrderMgmtSystem;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class demo {
    public static void main(String[] args){

        Scanner scn = new Scanner(System.in);
        System.out.println("Enter your Username");
        String name = scn.nextLine();
        Order order = new Order();
        System.out.println("Select DC");
        order.selectDC();
        String selectDC = scn.nextLine();
        System.out.println("You can see the items available at DC");
        order.showItemAtChoosenDC(selectDC);
        System.out.println("add to your cart");
        System.out.println("Enter items separated by commas and without space: ");
        String input = scn.nextLine();
        List<String> items = Arrays.asList(input.split(","));
        order.placeOrder(name, items, selectDC);

    }
}
