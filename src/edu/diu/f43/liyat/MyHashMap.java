package edu.diu.f43.liyat;

import java.util.HashMap;
import java.util.Set;

public class MyHashMap<K, V> {

    private HashMap<K, V> map;

    public MyHashMap() {
        map = new HashMap<>();
    }

    public void put(K key, V value) {
        map.put(key, value);
    }

    public V get(K key) {
        return map.get(key);
    }

    public void remove(K key) {
        map.remove(key);
    }

    public boolean containsKey(K key) {
        return map.containsKey(key);
    }

    public Set<K> keySet() {
        return map.keySet();
    }

    public int size() {
        return map.size();
    }

    public boolean isEmpty() {
        return map.isEmpty();
    }

    public void clear() {
        map.clear();
    }

    public void displayAll() {
        for (K key : map.keySet()) {
            System.out.println(key + " -> " + map.get(key));
        }
    }
}
