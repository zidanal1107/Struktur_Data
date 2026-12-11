package praktikum.demo.StrukturData.MyGTree;

import java.util.ArrayList;
import java.util.List;

public class MyGTree<T> {
    static class Node<T> {
        T name;
        List<Node> children = new ArrayList<>();

        public Node(T name) {
            this.name = name;
        }
    }

    private Node<T> root;

    public MyGTree(T name) {
        root = new Node<T>(name);
    }

    public boolean add(T parentName, T childrenName) {
        Node parent = find(root, parentName);
        if (parent == null) return false;
        parent.children.add(new Node<T>(childrenName));
        return true;
    }
    private Node<T> find(Node<T> node, T name) {
        if (node.name.equals(name)) return node;
        for (Node<T> child : node.children) {
            Node<T> result = find(child, name);
            if (result != null) return result;
        }
        return null;
    }
    public boolean find(T name) {
        return find(root, name) != null;
    }

    public void display() {
        display(root, 0);
    }
    private void display(Node<T> node,int depth) {
        for (int i = 0;i<depth;i++) System.out.print("  ");
        System.out.println(node.name);
        for (Node<T> child : node.children) {
            display(child, depth+1);
        }
    }

    public int size() {
        return size(root);
    }
    private int size(Node<T> node) {
        int total = 1;
        for (Node<T> child : node.children) {
            total+=size(child);
        }
        return total;
    }

    public int height() {
        return height(root);
    }
    private int height(Node<T> node) {
        int maxChild = -1;
        for (Node<T> child : node.children) {
            maxChild = Math.max(maxChild, height(child));
        }
        return 1 + maxChild;
    }

    public void leaf() {
        System.out.print("Leaf: ");
        leaf(root);
        System.out.println();
    }
    private void leaf(Node<T> node) {
        if (node.children.isEmpty()) {
            System.out.print(node.name+" ");
            return;
        }
        for (Node<T> child : node.children) {
            leaf(child);
        }
    }

    private Node<T> findParent(Node<T> node, T name) {
        for (Node<T> child : node.children) {
            if (child.name.equals(name)) return node;
            Node<T> result = findParent(child, name);
            if (result != null) return result;
        }
        return null;
    }

    public boolean remove(T name) {
        if (root.name.equals(name)) return false;

        Node<T> parent = findParent(root, name);
        if (parent == null) return false;

        for (int i = 0; i < parent.children.size(); i++) {
            if (parent.children.get(i).name.equals(name)) {
                parent.children.remove(i);
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        MyGTree<String> bst = new MyGTree<>("MENU");

        bst.add("MENU","FOOD");
        bst.add("FOOD","Geprek");
        bst.add("MENU","DRINK");
        bst.display();
//        System.out.println(bst.find("pecel"));
        System.out.println(bst.add("Geprek","aaa"));
        bst.display();
        System.out.println(bst.size());
        System.out.println(bst.height());
        bst.leaf();
        bst.remove("aaa");
        bst.display();
    }
}
