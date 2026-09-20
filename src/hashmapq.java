import java.util.*;
public class hashmapq {
    public static void func1(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements in the array");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        List<Integer> list = new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if (entry.getValue()>n/3){
                list.add(entry.getKey());}
        }
        System.out.println(list);
    }
    public static void func2(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements in the array");
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
            set.add(arr[i]);
        }
        System.out.println("Enter the number of elements in 2nd the array");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        System.out.println("Enter the elements 2nd in the array");
        for(int i=0;i<n2;i++){
            arr2[i] = sc.nextInt();
        }

        for(int i=0;i<n2;i++){
                            set.add(arr2[i]);
                    }

            System.out.println(set);
        for (Integer x : set){
            System.out.println(x);
        }
    }
    public static void func3(){
        HashMap<Integer,Integer> map1 = new HashMap<>();// i will use int rather than string too lazy to type
        map1.put(1,2);
        map1.put(2,3);
        map1.put(3,4);
        map1.put(4,5);
        // logically i will imagine
        HashMap<Integer,Integer> map2 = new HashMap<>();
        for(Map.Entry<Integer,Integer> entry:map1.entrySet()){
            map2.put(entry.getValue(),entry.getKey());
        }
        int n = 0;
        for(Map.Entry<Integer,Integer> entry:map1.entrySet()){ // could have used an hash set
            if(!map2.containsKey(entry.getKey())){
                System.out.println(entry.getKey());
                n=entry.getKey();
            }
        }
        while(map1.containsKey(n)){
            System.out.println(map1.get(n) );
            n=map1.get(n);

        }

    }
    public static void main(String[] args){
        //majority element
      //  func1();
       //union of elements
      //  func2();
        //iternary tickets
        func3();


    }
}
