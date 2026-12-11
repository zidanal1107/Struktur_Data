package praktikum.demo.Controllers;

import praktikum.demo.Services.FoodOrder;
import praktikum.demo.Services.MenuItems;
import praktikum.demo.StrukturData.MyHashMap.MyHashMap;
import praktikum.demo.StrukturData.MyHashMap.MyMap;
import praktikum.demo.StrukturData.MyQueue.MyQueue;

import java.util.ArrayList;

public class DisplayController {
    public static void displayCtrl(ArrayList<FoodOrder<?>> arrayList) {
        System.out.println("\n=========================");
        System.out.println("=== ALL ACTIVE ORDERS ===");
        if (arrayList.isEmpty()) {
            System.out.println("Active order is empty");
            System.out.println("=========================\n");
            return;
        }
        for (FoodOrder<?> order : arrayList) {
            System.out.println("=========================");
            System.out.println("Order Code\t\t: " + order.getCode());
            System.out.println("Customer Name\t: " + order.getName());
            System.out.println("Customer ID\t\t: " + order.getId());
            System.out.println("Customer ID Type: " + order.getId().getClass().getSimpleName());
            System.out.print("Ordered Items:\n");
            order.getItem();
            System.out.println("=========================\n");
        }
    }

    public static void displayQueueCtrl(MyQueue<FoodOrder<?>> queue) {
        System.out.println("\n===============================");
        System.out.println("=== ORDERS PROCESSING QUEUE ===");
        if (queue.isEmpty()) {
            System.out.println("Queue is empty");
            System.out.println("===============================\n");
            return;
        }
        for (int i = 0; i < queue.size(); i++) {
            FoodOrder<?> order = queue.get(i);
            System.out.println((i + 1) + ". " + order.getCode() + " - " + order.getName());
        }
        System.out.println("===============================\n");
    }

    public static void displayMenuItems(MyHashMap<String, MenuItems> hashMap) {
        if (hashMap.isEmpty()) {
            System.out.println("\nMenu is empty\n");
            return;
        }

        int i = 0;
        System.out.println("\n====== MENU LIST =======");
        for (MyMap.Entry<String, MenuItems> e: hashMap.entrySet()) {
            e.getValue().display();
            i++;
        }
        System.out.println("Total menu items: "+i);
    }
}
