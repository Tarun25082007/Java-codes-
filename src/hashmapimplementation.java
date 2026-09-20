import java.util.*;
public class hashmapimplementation {
    static class HashMap <k,v>{
        private class Node{
            k key;
            v value;
            public Node(k key,v value){
                this.key=key;
                this.value=value;
            }
        }
        private int n; // number of nodes
        private int N; // size of array
        private LinkedList<Node> buckets[]; // array of linked list
        public HashMap(){
            this.N = 4;
            this.buckets = new LinkedList[this.N];
            for (int i = 0; i < this.N; i++){
                this.buckets[i] = new LinkedList<>();
            }
        }
        private int hashfunc(k key){
            int bi = key.hashCode();
            return Math.abs(bi) % N;
        }
        private void rehash(){
            LinkedList<Node> oldbucket[] = buckets;
            N = N * 2; // FIX: Update N before re-initializing array
            buckets = new LinkedList[N];
            for (int i = 0; i < N; i++){
                buckets[i] = new LinkedList<>();
            }
            n = 0; // FIX: Reset n so put() doesn't double it
            for (int i = 0; i < oldbucket.length; i++){
                LinkedList<Node> ll = oldbucket[i];
                for (int j = 0; j < ll.size(); j++){
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }
        private int searchinll(k key , int bi){
            LinkedList<Node> ll = buckets[bi]; // FIX: Added <Node> generic type
            for(int i = 0 ; i<ll.size(); i++){
                if(ll.get(i).key.equals(key)){ // FIX: Use .equals() for object
                    return i;
                }
            }
            return -1;
        }
        public void put(k key,v value){
            int bi = hashfunc(key);
            int di = searchinll(key , bi);
            if (di == -1){
                buckets[bi].add(new Node(key,value)); // FIX: Add to bucket index (bi), not data index (di)
                n++;
            }else{
                Node data = buckets[bi].get(di);
                data.value = value;
            }

            double lambda = (double)n/N;
            if (2.0 < lambda){
                rehash();
            }
        }
        public v get(k key){
            int bi = hashfunc(key);
            int di = searchinll(key , bi);
            if (di == -1){
                return null;
            }
            Node data = buckets[bi].get(di);
            return data.value;
        }
        public boolean containsKey(k key){
            int bi = hashfunc(key);
            int di = searchinll(key , bi);
            if (di == -1){
                return false;
            }
            return true;
        }
        public v remove(k key){
            int bi = hashfunc(key);
            int di = searchinll(key , bi);
            if (di == -1){
                return null;
            }
            Node data = buckets[bi].remove(di); // remove is built in
            n--;
            return data.value;
        }
        public void clear(){
            for (int i = 0; i < buckets.length; i++){
                buckets[i].clear();
            }
        }
        public int size(){
            return n;
        }
        public boolean isempty(){
            return n == 0;
        }
        public ArrayList<k> keys(){
            ArrayList<k> keys = new ArrayList<>();
            for (int i = 0; i < buckets.length; i++){
                LinkedList<Node> ll = buckets[i];
                for (int j = 0; j < ll.size(); j++){
                    Node data = ll.get(j);
                    keys.add(data.key);
                }
            }
            return keys;
        }
    }
    public static void main(String[] args) {
        HashMap <Integer,Integer> map = new HashMap <>();
        map.put(0,1);
        map.put(2,2);
        map.put(3,3);
        map.put(4,4);
        ArrayList<Integer> keys = map.keys();
        System.out.println(keys);
    }
}