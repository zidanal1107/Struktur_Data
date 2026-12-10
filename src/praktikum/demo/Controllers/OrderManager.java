package praktikum.demo.Controllers;

import praktikum.demo.Services.MenuItems;
import praktikum.demo.StrukturData.MyGTree.MyGTree;
import praktikum.demo.StrukturData.MyQueue.MyQueue;
import praktikum.demo.StrukturData.MyStack.MyStack;
import praktikum.demo.Services.FoodCategory;
import praktikum.demo.Services.FoodOrder;
import praktikum.demo.Services.OrderItem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class OrderManager {
    private ArrayList<FoodOrder<?>> arrayList;
    private MyQueue<FoodOrder<?>> queue;
    private MyStack<FoodOrder<?>> stack;
    private MyGTree<String> tree;
    private HashMap<String, MenuItems> hashMap;
    private MenuItems menuItems;

    public OrderManager() {
        arrayList = new ArrayList<>();
        queue = new MyQueue<>();
        stack = new MyStack<>();
        hashMap = new HashMap<>();
    }

    public void addOrderArrayList(FoodOrder<?> foodOrder) {
        arrayList.add(foodOrder);
    }
    public void addOrderQueue(FoodOrder<?> foodOrder) {
        queue.enqueue(foodOrder);
    }

    public void processOrder() { ProcessController.processOrder(queue,arrayList,stack); }
    public void transactionHistory() { ProcessController.transactionHistory(stack); }

    public void undoTransaction() { ProcessController.undoTransaction(stack,arrayList,queue); }

    public boolean findDatas(int index) {
        return index >= 0 && index < arrayList.size();
    }

    public void remove(Scanner in) {
        if (arrayList.isEmpty()) {
            System.out.println("\nData is empty.\n");
            return;
        }
        int i=0;
        System.out.println("\n============================");
        for (FoodOrder order: arrayList) {
            i++;
            System.out.print(i+". "+order.getCode()+" - "+order.getName());
            System.out.println();
        }
        System.out.println("============================");
        System.out.print("Choose number: ");
        int index = in.nextInt();
        in.nextLine();
        index = index-1;
        FoodOrder order = arrayList.get(index);
        queue.remove(index);
        arrayList.remove(index);
        System.out.println("Deleted: Name ["+order.getName()+"] Code ["+order.getCode()+"]\n");
    }

    public void addItem(String code, OrderItem item) {
        for (FoodOrder<?> order : arrayList) {
            if (order.getCode().equals(code)) {
                order.addItem(item);
                return;
            }
        }
        throw new IndexOutOfBoundsException("Code not found");
    }

    public void display() { DisplayController.displayCtrl(arrayList); }
    public void displayQueue() { DisplayController.displayQueueCtrl(queue); }

    public void menuCatalog() {
        String root = "Restaurant Menu";
        tree = new MyGTree<>(root);
        tree.add(root, FoodCategory.FOOD.name());
        tree.add(root, FoodCategory.BEVERAGE.name());
        tree.add(root, FoodCategory.DESSERT.name());
        System.out.println("=== MENU CATALOG ===");
        tree.display();
        System.out.println();
    }

    public void menuManagement(Scanner in) { MenuController.menuManagement(in,hashMap,menuItems); }
}
