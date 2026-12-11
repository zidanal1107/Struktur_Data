package praktikum.demo.Controllers;

import praktikum.demo.Services.FoodCategory;
import praktikum.demo.Services.MenuItems;
import praktikum.demo.StrukturData.MyGTree.MyGTree;
import praktikum.demo.StrukturData.MyHashMap.MyHashMap;
import praktikum.demo.StrukturData.MyQueue.MyQueue;
import praktikum.demo.StrukturData.MyStack.MyStack;
import praktikum.demo.Services.FoodOrder;
import praktikum.demo.Services.OrderItem;

import java.util.ArrayList;
import java.util.Scanner;

public class OrderManager {
    private ArrayList<FoodOrder<?>> arrayList;
    private MyQueue<FoodOrder<?>> queue;
    private MyStack<FoodOrder<?>> stack;
    private MyGTree<String> tree;
    private MyHashMap<String, MenuItems> hashMap;
    private MenuItems menuItems;

    private final String root = "Restaurant Menu";

    private void initial() {
        tree.add(root, FoodCategory.FOOD.name());
        tree.add(root, FoodCategory.BEVERAGE.name());
        tree.add(root, FoodCategory.DESSERT.name());
    }

    public OrderManager() {
        arrayList = new ArrayList<>();
        queue = new MyQueue<>();
        stack = new MyStack<>();
        tree = new MyGTree<>(root);
        hashMap = new MyHashMap<>();
    }

    public void addOrderArrayList(FoodOrder<?> foodOrder) {
        arrayList.add(foodOrder);
    }

    public void addOrderQueue(FoodOrder<?> foodOrder) {
        queue.enqueue(foodOrder);
    }

    public void processOrder() {
        ProcessController.processOrder(queue, arrayList, stack);
    }

    public void transactionHistory() {
        ProcessController.transactionHistory(stack);
    }

    public void undoTransaction() {
        ProcessController.undoTransaction(stack, arrayList, queue);
    }

    public boolean findDatas(int index) {
        return index >= 0 && index < arrayList.size();
    }

    public void remove(Scanner in) {
        ProcessController.remove(in, arrayList, queue);
    }

    public void addItem(String code, OrderItem item) {
        ProcessController.addItem(code, item, arrayList);
    }

    public void display() {
        DisplayController.displayCtrl(arrayList);
    }

    public void displayQueue() {
        DisplayController.displayQueueCtrl(queue);
    }

    public void menuCatalog() {
        if (tree.size() == 1) {
            initial();
        }
        MenuController.menuCatalog(tree);
    }

    public void menuManagement(Scanner in) {
        MenuController.menuManagement(in, hashMap, menuItems, tree);
    }
}
