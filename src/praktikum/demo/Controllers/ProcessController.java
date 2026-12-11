package praktikum.demo.Controllers;

import praktikum.demo.Services.FoodCategory;
import praktikum.demo.Services.FoodOrder;
import praktikum.demo.Services.MenuItems;
import praktikum.demo.Services.OrderItem;
import praktikum.demo.StrukturData.MyGTree.MyGTree;
import praktikum.demo.StrukturData.MyHashMap.MyHashMap;
import praktikum.demo.StrukturData.MyQueue.MyQueue;
import praktikum.demo.StrukturData.MyStack.MyStack;

import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ProcessController {
    public static void processOrder(
            MyQueue<FoodOrder<?>> queue, ArrayList<FoodOrder<?>> arrayList, MyStack<FoodOrder<?>> stack
    ) {
        if (queue.isEmpty()) {
            System.out.println("\n========================");
            System.out.println("Queue is empty");
            System.out.println("========================\n");
            return;
        }
        stack.push(queue.peek());
        arrayList.remove(0);

        FoodOrder<?> order = queue.dequeue();
        System.out.println("\n========================");
        System.out.println("=== PROCESSING ORDER ===");
        System.out.println("Processing order: " + order.getCode());
        System.out.println("Customer\t\t: " + order.getName());
        System.out.println("\nOrder processed successfully.");
        System.out.println("========================\n");
    }

    public static void transactionHistory(MyStack<FoodOrder<?>> stack) {
        System.out.println("\n===========================");
        System.out.println("=== TRANSACTION HISTORY ===");
        if (stack.isEmpty()) {
            System.out.println("Transaction history is empty");
            System.out.println("===========================\n");
            return;
        }
        for (int i = 0; i < stack.size(); i++) {
            FoodOrder<?> order = stack.get(i);
            System.out.println("===========================");
            System.out.println("Order Code\t\t: " + order.getCode());
            System.out.println("Customer Name\t: " + order.getName());
            System.out.println("Customer ID\t\t: " + order.getId());
            System.out.println("Customer ID Type: " + order.getId().getClass().getSimpleName());
            System.out.print("Ordered Items:\n");
            order.getItem();
            System.out.println("===========================\n");
        }
    }

    public static void undoTransaction(
            MyStack<FoodOrder<?>> stack, ArrayList<FoodOrder<?>> arrayList, MyQueue<FoodOrder<?>> queue
    ) {
        if (stack.isEmpty()) {
            System.out.println("\nNo transactions available.\n");
            return;
        }
        FoodOrder<?> order = stack.pop();
        arrayList.add(order);
        queue.enqueue(order);
        System.out.println("\nUndo transaction successfully.\n");
    }

    public static void addMenuItem(
            Scanner in, MyHashMap<String, MenuItems> hashMap, MenuItems items, MyGTree<String> tree
    ) {
        System.out.println("\n=== ADD NEW MENU ITEM ===");
        System.out.print("Enter menu name: ");
        String name = in.nextLine();

        System.out.print("Enter initial stock: ");
        int stock = in.nextInt();
        in.nextLine();

        System.out.print("Input price: ");
        double price = in.nextDouble();
        in.nextLine();

        System.out.print("Select Food Category:\n" +
                "1. " + FoodCategory.FOOD.name() +
                "\n2. " + FoodCategory.BEVERAGE.name() +
                "\n3. " + FoodCategory.DESSERT.name() +
                "\nEnter choice: ");
        int choice = in.nextInt();
        in.nextLine();

        FoodCategory category;
        switch (choice) {
            case 1 -> category = FoodCategory.FOOD;
            case 2 -> category = FoodCategory.BEVERAGE;
            case 3 -> category = FoodCategory.DESSERT;
            default -> throw new IllegalArgumentException("Manu item added failed!\nInvalid choice\n");
        }

        items = new MenuItems(name, category, stock, price);
        hashMap.put(name, items);
        tree.add(category.name(), name);

        System.out.println("\nMenu item added successfully!\n");
    }

    public static void remove(Scanner in, ArrayList<FoodOrder<?>> arrayList, MyQueue<FoodOrder<?>> queue) {
        if (arrayList.isEmpty()) {
            System.out.println("\nData is empty.\n");
            return;
        }
        int i = 0;
        System.out.println("\n============================");
        for (FoodOrder order : arrayList) {
            i++;
            System.out.print(i + ". " + order.getCode() + " - " + order.getName());
            System.out.println();
        }
        System.out.println("============================");
        System.out.print("Choose number: ");
        int index = in.nextInt();
        in.nextLine();
        index = index - 1;
        FoodOrder order = arrayList.get(index);
        queue.remove(index);
        arrayList.remove(index);
        System.out.println("Deleted: Name [" + order.getName() + "] Code [" + order.getCode() + "]\n");
    }

    public static void addItem(String code, OrderItem item, ArrayList<FoodOrder<?>> arrayList) {
        for (FoodOrder<?> order : arrayList) {
            if (order.getCode().equals(code)) {
                order.addItem(item);
                return;
            }
        }
        throw new IndexOutOfBoundsException("Code not found");
    }

    public static void searchMenuItem(MyHashMap<String, MenuItems> hashMap, MenuItems items, Scanner in) {
        if (hashMap.isEmpty()) {
            System.out.println("\nMenu is empty\n");
            return;
        }

        System.out.print("\n=== SEARCH MENU ITEM ===\n" +
                "Enter menu name to search: ");
        String name = in.nextLine();
        if (hashMap.containsKey(name)) {
            System.out.println("\nMenu found!");
            hashMap.get(name).display();
        } else {
            System.out.println("\nMenu not found!\n");
        }
    }

    public static void addStock(Scanner in, MyHashMap<String, MenuItems> hashMap) {
        if (hashMap.isEmpty()) {
            System.out.println("\nMenu is empty\n");
            return;
        }

        System.out.println("\n=== ADD STOCK ===");

        System.out.print("Enter menu name: ");
        String name = in.nextLine();

        if (!hashMap.containsKey(name)) {
            System.out.println("\nData not found!\n");
            return;
        }

        System.out.print("Enter stock to add: ");
        int stock = in.nextInt();
        in.nextLine();

        MenuItems items = hashMap.get(name);
        MenuItems items1 = new MenuItems(items.getMenuName(), items.getCategory(), stock, items.getPrice());
        hashMap.replace(name, items1);

        System.out.println("\nStock updated successfully!\n" +
                name + ": " + items.getStock() + " -> " + items1.getStock());
    }

    public static void removeMenuItem(Scanner in, MyHashMap<String, MenuItems> hashMap, MyGTree<String> tree) {
        if (hashMap.isEmpty()) {
            System.out.println("\nMenu is empty\n");
            return;
        }
        System.out.print("\n=== REMOVE MENU ITEM ===\n" +
                "Enter menu name to remove: ");
        String name = in.nextLine();

        if (!hashMap.containsKey(name)) {
            System.out.println("\nName menu not found!\n");
            return;
        }

        MenuItems items = hashMap.get(name);
        hashMap.remove(name);
        tree.remove(name);

        System.out.println("\nMenu item" + " \"" + items.getMenuName() + "\" " + "removed successfully." +
                "\nRemaining stock      : " + items.getStock() +
                "\nRemaining price      : " + items.getPrice() +
                "\nRemaining category   : " + items.getCategory() + "\n");
    }

    public static void updateMenuPrice(Scanner in, MyHashMap<String, MenuItems> hashMap) {
        if (hashMap.isEmpty()) {
            System.out.println("\nMenu is empty\n");
            return;
        }

        System.out.print("\n=== UPDATE MENU PRICE ===\n" +
                "Enter menu name: ");
        String name = in.nextLine();

        if (!hashMap.containsKey(name)) {
            System.out.println("\nManu name not found!\n");
            return;
        }

        MenuItems items = hashMap.get(name);
        System.out.print("Current price: Rp " + items.getPrice() +
                "\nEnter new price: ");
        double price = in.nextDouble();
        in.nextLine();

        MenuItems items1 = new MenuItems(items.getMenuName(), items.getCategory(), items.getStock(), price);
        hashMap.replace(name, items1);

        System.out.println("\nPrice updated successfully!\n" +
                items.getMenuName() + ": Rp " + items.getPrice() + " -> Rp " + items1.getPrice());
    }
}
