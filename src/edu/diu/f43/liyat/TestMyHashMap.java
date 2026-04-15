package edu.diu.f43.liyat;

public class TestMyHashMap {

    public static void main(String[] args) {

        MyHashMap<Integer, String> map = new MyHashMap<>();

        map.put(1, "Liyat");
        map.put(2, "Islam");
        map.put(3, "DIU");

        System.out.println(map.get(1));
        System.out.println(map.containsKey(2));

        map.remove(2);

        System.out.println(map.size());

        map.displayAll();
    }
}