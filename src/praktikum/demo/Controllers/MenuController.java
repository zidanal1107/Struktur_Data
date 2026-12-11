package praktikum.demo.Controllers;

import praktikum.demo.Services.FoodCategory;
import praktikum.demo.Services.FoodOrder;
import praktikum.demo.Services.MenuItems;
import praktikum.demo.Services.OrderItem;
import praktikum.demo.StrukturData.MyGTree.MyGTree;
import praktikum.demo.StrukturData.MyHashMap.MyHashMap;

import java.util.Scanner;

public class MenuController {
    public void orderingMenu(Scanner in, OrderManager orderManager) {
        char choice;
        do {
            System.out.println("=== Food Ordering System ===");
            System.out.print("Enter Customer Name: ");
            String name = in.nextLine();
            System.out.print("Enter Customer ID: ");
            String typeId = in.nextLine();
            System.out.print("Enter Customer Code: ");
            String code = in.nextLine();

            if (isLong(typeId)) {
                Long id = Long.valueOf(typeId);
                FoodOrder<Long> order = new FoodOrder<>(name,id,code);

                orderManager.addOrderArrayList(order);
                orderManager.addOrderQueue(order);

                addOrderItem(in,orderManager,code);
            } else {
                String id = String.valueOf(typeId);
                FoodOrder<String> order = new FoodOrder<>(name,id,code);

                orderManager.addOrderArrayList(order);
                orderManager.addOrderQueue(order);

                addOrderItem(in,orderManager,code);
            }
            System.out.print("\nAdd another customer order? (y/n): ");
            choice = in.next().charAt(0);
            in.nextLine();
        } while (choice == 'Y' || choice == 'y');
    }

    public void addOrderItem(Scanner in,OrderManager orderManager,String code) {
        char orderAdd;
        do {
            System.out.print("Enter Menu Name: ");
            String menuName = in.nextLine();

            System.out.println("Select Food Category: ");
            System.out.println("1. FOOD\n2. BEVERAGE\n3. DESSERT");
            System.out.print("Enter choice: ");
            int choice = in.nextInt();
            in.nextLine();
            FoodCategory fc;
            switch (choice) {
                case 1:
                    fc = FoodCategory.FOOD;
                    break;
                case 2:
                    fc = FoodCategory.BEVERAGE;
                    break;
                case 3:
                    fc = FoodCategory.DESSERT;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid food category");
            }
            System.out.print("Enter Quantity: ");
            int quantity = in.nextInt();
            in.nextLine();
            orderManager.addItem(code,new OrderItem(menuName,fc,quantity));
            System.out.print("Add another item to this order? (y/n): ");
            orderAdd = in.next().charAt(0);
            in.nextLine();
        } while (orderAdd == 'Y' || orderAdd == 'y');
    }

    public boolean isLong(String value) {
        try {
            Long.parseLong(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void menuCatalog(MyGTree<String> tree) {
        System.out.println("=== MENU CATALOG ===");
        tree.display();
        System.out.println();
    }

    public static void menuManagement(
            Scanner in, MyHashMap<String, MenuItems> hashMap, MenuItems items, MyGTree<String> tree
    ) {
        while (true) {
            System.out.print("=======================\n" +
                    "=== MENU MANAGEMENT ===\n" +
                    "1. Add Menu Item\n2. View Menu List\n3. Search Menu Item\n4. Add Stock\n" +
                    "5. Remove Menu Item\n6. Update Menu Price\n0. Back\n" +
                    "Choose menu: ");
            int choose = in.nextInt();
            in.nextLine();

            switch (choose) {
                case 1 -> ProcessController.addMenuItem(in,hashMap, items, tree);
                case 2 -> DisplayController.displayMenuItems(hashMap);
                case 3 -> ProcessController.searchMenuItem(hashMap,items,in);
                case 4 -> ProcessController.addStock(in,hashMap);
                case 5 -> ProcessController.removeMenuItem(in,hashMap, tree);
                case 6 -> ProcessController.updateMenuPrice(in,hashMap);
                case 0 -> {
                    return;
                }
            }
        }
    }
}
