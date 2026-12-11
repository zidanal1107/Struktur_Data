package praktikum.demo.StrukturData.MyHashMap;

import java.util.List;

public interface MyMap<K, V> {
    interface Entry<K, V> {
        K getKey();
        V getValue();
    }

    V put(K key, V value);
    V get(K key);
    V remove(K key);
    V replace(K key, V value);
    boolean containsKey(K key);
    boolean containsValue(V value);
    int size();
    boolean isEmpty();
    void clear();
    List<K> keySet();
    List<V> values();
    List<Entry<K, V>> entrySet();
}
