public class OpenHash {
    private static class Node {
        int key;
        String Value;

        Node(int key, String Value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node [] table;
    private int m;
    private int size;

    //constructor
    public OpenHash(int tableSize) {
        this.m = tableSize;
        this.table = new Node[m +1];
        this.size = 0;
    }

    private int hash(int key) {
        return (key % m) + 1;
    }

    public void insert(int key, String Value) {
        int index = hash(key);
        int originalIndex = index;
        while (table[index] != null) {
            if (table[index].key == key) {
                table[index].Value == Value ;
                return ;
            }
            index = (index % m) +1 ;
            if (index== originalIndex){
                System.out.println ("Error: The table is full!");
                return ;
            }
        }
        table[index] = new Node(key, value);
        size++;
        }
        public String lookup(int key) {
          int index = hash(key);
          int OriginalIndex = index;
           while (table[index] != null) {
               if (table[index]. key == key) {
                   return table[index].Value;
               }
               index = (index % m) +1;
               if (index == originalIndex) {
                   break;
               }
           }
           return null;
        }
        public double loadFactor () {
           return(double) size / m ;
        }
        public void clear() {
        table = new Node[m +1];
        size = 0;
        }
    }