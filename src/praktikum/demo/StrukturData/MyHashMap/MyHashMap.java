package praktikum.demo.StrukturData.MyHashMap;

import praktikum.demo.StrukturData.MyLinkedList.MyLinkedList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MyHashMap<K, V> implements MyMap<K, V> {

    private static class EntryNode<K, V> implements MyMap.Entry<K, V> {
        final K key;
        V value;

        EntryNode(K key, V value) {
            this.key = key;
            this.value = value;
        }
        @Override public K getKey()   { return key; }
        @Override public V getValue() { return value; }
    }

    private MyLinkedList<EntryNode<K, V>>[] table;
    private int size = 0;
    private static final double LOAD_FACTOR = 0.75;

    @SuppressWarnings("unchecked")
    public MyHashMap(int capacity) {
        table = (MyLinkedList<EntryNode<K, V>>[]) new MyLinkedList[capacity];
    }

    public MyHashMap() { this(16); }

    private int indexOf(K key) {
        if (key == null) return 0;
        return (key.hashCode() & 0x7fffffff) % table.length;
    }

    private boolean sameKey(K a, K b) {
        return a == null ? b == null : a.equals(b);
    }

    private EntryNode<K, V> findEntry(K key) {
        MyLinkedList<EntryNode<K, V>> bucket = table[indexOf(key)];
        if (bucket == null) return null;
        return bucket.find(e -> sameKey(e.key, key));
    }

    @Override
    public V put(K key, V value) {
        EntryNode<K, V> existing = findEntry(key);
        if (existing != null) {
            V old = existing.value;
            existing.value = value;
            return old;
        }

        int index = indexOf(key);
        if (table[index] == null) table[index] = new MyLinkedList<>();
        table[index].addFirst(new EntryNode<>(key, value));
        size++;

        if (size > table.length * LOAD_FACTOR) rehash();
        return null;
    }

    @Override
    public V get(K key) {
        EntryNode<K, V> e = findEntry(key);
        return e == null ? null : e.value;
    }

    @Override
    public boolean containsKey(K key) { return findEntry(key) != null; }

    @Override
    public boolean containsValue(V value) {
        for (Entry<K, V> e : entrySet()) {
            if (value == null ? e.getValue() == null : value.equals(e.getValue())) return true;
        }
        return false;
    }

    @Override
    public V remove(K key) {
        MyLinkedList<EntryNode<K, V>> bucket = table[indexOf(key)];
        if (bucket == null) return null;

        EntryNode<K, V> removed = bucket.removeIf(e -> sameKey(e.key, key));
        if (removed == null) return null;
        size--;
        return removed.value;
    }

    @Override
    public V replace(K key, V value) {
        EntryNode<K, V> e = findEntry(key);
        if (e == null) return null;
        V old = e.value;
        e.value = value;
        return old;
    }

    @Override public int size()        { return size; }
    @Override public boolean isEmpty() { return size == 0; }

    @Override
    public void clear() {
        Arrays.fill(table, null);
        size = 0;
    }

    @Override
    public List<K> keySet() {
        List<K> keys = new ArrayList<>();
        for (Entry<K, V> e : entrySet()) keys.add(e.getKey());
        return keys;
    }

    @Override
    public List<V> values() {
        List<V> vals = new ArrayList<>();
        for (Entry<K, V> e : entrySet()) vals.add(e.getValue());
        return vals;
    }

    @Override
    public List<Entry<K, V>> entrySet() {
        List<Entry<K, V>> list = new ArrayList<>();
        for (MyLinkedList<EntryNode<K, V>> bucket : table) {
            if (bucket != null) list.addAll(bucket.toList());
        }
        return list;
    }

    @SuppressWarnings("unchecked")
    private void rehash() {
        MyLinkedList<EntryNode<K, V>>[] old = table;
        table = (MyLinkedList<EntryNode<K, V>>[]) new MyLinkedList[old.length * 2];

        for (MyLinkedList<EntryNode<K, V>> bucket : old) {
            if (bucket == null) continue;
            for (EntryNode<K, V> e : bucket.toList()) {
                int index = indexOf(e.key);
                if (table[index] == null) table[index] = new MyLinkedList<>();
                table[index].addFirst(e);
            }
        }
    }

    public void printBuckets() {
        for (int i = 0; i < table.length; i++) {
            if (table[i] == null) continue;
            System.out.print("Bucket " + i + ": ");
            for (EntryNode<K, V> e : table[i].toList()) {
                System.out.print("[" + e.key + "=" + e.value + "] -> ");
            }
            System.out.println("END");
        }
    }

    public static void main(String[] args) {
        MyHashMap<Integer, String> map = new MyHashMap<>();
        map.put(1,"A");
        map.put(1,"A2");
        map.put(3,"A3");
        map.put(4,"Aw");
        map.put(5,"As");
        map.put(6,"Af");
        map.put(7,"A4");
        map.put(8,"A5");
        map.put(9,"A6");
        map.put(10,"A7");
        map.put(11,"A8");
        map.put(12,"A9");
        map.put(13,"A0");
        map.put(14,"Ag");
        map.put(15,"Aj");
        map.put(16,"Ak");
        map.put(17,"Au");
        map.put(18,"Az");
        map.printBuckets();
    }
}