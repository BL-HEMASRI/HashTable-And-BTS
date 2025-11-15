package HashTables;

import java.util.*;

public class WordFrequency {
    static class MyMapNode {
        String key;
        int value;
        MyMapNode next;

        public MyMapNode(String key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    static class MyHashMap {
        MyMapNode[] buckets;
        int size;

        public MyHashMap(int size) {
            this.size = size;
            buckets = new MyMapNode[size];
        }

        private int getHash(String key) {
            return Math.abs(key.hashCode() % size);
        }

        public void put(String key, int value) {
            int index = getHash(key);
            if (buckets[index] == null) {
                buckets[index] = new MyMapNode(key, value);
            } else {
                MyMapNode temp = buckets[index];
                while (temp.next != null) {
                    if (temp.key.equals(key)) {
                        temp.value = value;
                        return;
                    }
                    temp = temp.next;
                }
                if (temp.key.equals(key)) {
                    temp.value = value;
                } else {
                    temp.next = new MyMapNode(key, value);
                }
            }
        }

        public int get(String key) {
            int index = getHash(key);
            if (buckets[index] == null) {
                return 0;
            }
            MyMapNode temp = buckets[index];
            while (temp != null) {
                if (temp.key.equals(key)) {
                    return temp.value;
                }
                temp = temp.next;
            }
            return 0;
        }

        public void increment(String key) {
            int value = get(key);
            put(key, value + 1);
        }

        public void print() {
            for (int i = 0; i < size; i++) {
                if (buckets[i] != null) {
                    MyMapNode temp = buckets[i];
                    while (temp != null) {
                        System.out.println(temp.key + ": " + temp.value);
                        temp = temp.next;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        String sentence = "To be or not to be";
        String[] words = sentence.toLowerCase().split("\\s+");
        MyHashMap map = new MyHashMap(words.length);
        for (String word : words) {
            map.increment(word);
        }
        System.out.println("Word Frequencies:");
        map.print();
    }
}
