public class MyHashTable {
    private static class Node {
        String key;
        SinhVien value;
        Node next;

        Node(String key, SinhVien value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] buckets;
    private int size;
    private static final double LOAD_FACTOR_THRESHOLD = 0.75;

    public MyHashTable(int initialCapacity) {
        this.buckets = new Node[Math.max(initialCapacity, 16)];
        this.size = 0;
    }

    private int hash(String key, int capacity) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = 31 * h + key.charAt(i);
        }
        return (h & 0x7fffffff) % capacity;
    }

    public void put(String key, SinhVien value) {
        if ((double) (size + 1) / buckets.length > LOAD_FACTOR_THRESHOLD) {
            rehash();
        }
        int idx = hash(key, buckets.length);
        Node curr = buckets[idx];
        while (curr != null) {
            if (curr.key.equals(key)) {
                curr.value = value;
                return;
            }
            curr = curr.next;
        }
        Node newNode = new Node(key, value);
        newNode.next = buckets[idx];
        buckets[idx] = newNode;
        size++;
    }

    public SinhVien get(String key) {
        int idx = hash(key, buckets.length);
        Node curr = buckets[idx];
        while (curr != null) {
            if (curr.key.equals(key)) {
                return curr.value;
            }
            curr = curr.next;
        }
        return null;
    }

    public boolean remove(String key) {
        int idx = hash(key, buckets.length);
        Node curr = buckets[idx];
        Node prev = null;
        while (curr != null) {
            if (curr.key.equals(key)) {
                if (prev == null) buckets[idx] = curr.next;
                else prev.next = curr.next;
                size--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    private void rehash() {
        Node[] oldBuckets = buckets;
        buckets = new Node[oldBuckets.length * 2];
        size = 0;
        for (Node head : oldBuckets) {
            Node curr = head;
            while (curr != null) {
                put(curr.key, curr.value);
                curr = curr.next;
            }
        }
    }

    public int size() {
        return size;
    }
}
