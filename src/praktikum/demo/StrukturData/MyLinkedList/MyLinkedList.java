package praktikum.demo.StrukturData.MyLinkedList;

import praktikum.demo.StrukturData.Node;

import java.util.List;
import java.util.function.Predicate;
import java.util.ArrayList;

public class MyLinkedList<T> {
    private Node<T> head, tail;
    private int size;

    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addNormalPassenger(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.setPrev(tail);
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
        }
        size++;
    }

    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.setPrev(tail);
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    public void display() {
        Node current = head;
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("Data is empty");
        } else {
            while (current != null) {
                System.out.println(" " + current.getData());
                current = current.getNext();
            }
            System.out.println();
        }
    }

    public void set(int index, T newData) {
        Node current = head;
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("Data is empty");
        } else if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException("Data not found");
        } else {
            int i = -1;
            while (current != null) {
                i++;
                if (index == i) {
                    current.setData(newData);
                    return;
                }
                current = current.getNext();
            }
        }
    }

    public boolean findData(T data) {
        Node<T> current = head;
        while (current != null) {
            if (data == null ? current.getData() == null : data.equals(current.getData())) return true;
            current = current.getNext();
        }
        return false;
    }

    public T get(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        Node<T> current = head;
        int i = 0;
        while (current != null) {
            if (i == index) return current.getData();
            current = current.getNext();
            i++;
        }
        throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + i);
    }

    public void remove(int index) {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("Data is empty");
        }
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException("Data not found");
        }

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }

        Node<T> prev = current.getPrev();
        Node<T> next = current.getNext();

        if (prev == null) {
            head = next;
        } else {
            prev.setNext(next);
        }

        if (next == null) {
            tail = prev;
        } else {
            next.setPrev(prev);
        }

        size--;
    }

    public T find(Predicate<T> condition) {
        Node<T> current = head;
        while (current != null) {
            if (condition.test(current.getData())) return current.getData();
            current = current.getNext();
        }
        return null;
    }

    public T removeIf(Predicate<T> condition) {
        Node<T> current = head;
        while (current != null) {
            if (condition.test(current.getData())) {
                Node<T> prev = current.getPrev();
                Node<T> next = current.getNext();

                if (prev == null) head = next;
                else prev.setNext(next);
                if (next == null) tail = prev;
                else next.setPrev(prev);

                size--;
                return current.getData();
            }
            current = current.getNext();
        }
        return null;
    }

    public List<T> toList() {
        List<T> list = new ArrayList<>();
        Node<T> current = head;
        while (current != null) {
            list.add(current.getData());
            current = current.getNext();
        }
        return list;
    }

    public static void main(String[] args) {
        try {;

//            MyLinkedList<OrderItem> linkedList = new MyLinkedList<>();
//            OrderItem orderItem1 = new OrderItem("Ayam", FoodCategory.FOOD,2);
//            OrderItem orderItem2 = new OrderItem("Ayam Geprek", FoodCategory.FOOD,1);
//            OrderItem orderItem3 = new OrderItem("Nasgor", FoodCategory.FOOD,1);
//            linkedList.addFirst(orderItem1);
//            linkedList.addFirst(orderItem2);
//            linkedList.addLast(orderItem3);
//
//            linkedList.print();
//            System.out.println(linkedList.size);
//
//            OrderItem orderItem4 = new OrderItem("Batagor", FoodCategory.FOOD,1);
//            linkedList.set(2,orderItem4);
//            linkedList.remove(1);
//            linkedList.print();
//            System.out.println(linkedList.size);

        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }
}
