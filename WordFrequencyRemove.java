package HashTables;

public class WordFrequencyRemove {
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

        public void put(String key) {
            int index = getHash(key);
            if (buckets[index] == null) {
                buckets[index] = new MyMapNode(key, 1);
            } else {
                MyMapNode temp = buckets[index];
                while (temp.next != null) {
                    if (temp.key.equals(key)) {
                        temp.value++;
                        return;
                    }
                    temp = temp.next;
                }
                if (temp.key.equals(key)) {
                    temp.value++;
                } else {
                    temp.next = new MyMapNode(key, 1);
                }
            }
        }

        public void remove(String key) {
            int index = getHash(key);
            if (buckets[index] != null) {
                if (buckets[index].key.equals(key)) {
                    buckets[index] = buckets[index].next;
                } else {
                    MyMapNode temp = buckets[index];
                    while (temp.next != null) {
                        if (temp.next.key.equals(key)) {
                            temp.next = temp.next.next;
                            return;
                        }
                        temp = temp.next;
                    }
                }
            }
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
        String paragraph = "Paranoids are not paranoid because they are paranoid but because they keep putting themselves deliberately into paranoid avoidable situations";
        String[] words = paragraph.toLowerCase().split("\\s+");
        MyHashMap map = new MyHashMap(words.length);
        for (String word : words) {
            map.put(word);
        }
        System.out.println("Word Frequencies before removal:");
        map.print();
        map.remove("avoidable");
        System.out.println("Word Frequencies after removal:");
        map.print();
    }
}
