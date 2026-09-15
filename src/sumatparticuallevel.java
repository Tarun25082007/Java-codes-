import java.util.*;
public class sumatparticuallevel {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;

        }
    }
    static class Binarytree {
        static int idx = -1;
        public static Node buildtree1(int nodes[]){
            idx++;
            if (nodes[idx] == -1){
                return null;
            }
            Node newnode = new Node(nodes[idx]);
            newnode.left = buildtree1(nodes);
            newnode.right = buildtree1(nodes);
            return newnode;

        }

    }
    public static  void leveltraversal(Node node,int level){
        if (node == null)
        {
            return;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.add(node);
        queue.add(null);
        int y = 1;
        while (!queue.isEmpty()){

            Node temp = queue.poll();
            if (temp == null){
                if(queue.isEmpty()){
                    return;
                }
                else{
                    y++;
                    queue.add(null);
                }
            }
            else{

                if(y==level){
                    x += temp.data;
                }
              if (temp.left!=null){  queue.add(temp.left);}
                if(temp.right != null){queue.add(temp.right);}
            }
        }

    }
    public static int x = 0;
    public static void main(String[] args) {
        int[] nodes = {1, 2, 4, -1, -1, 5,  -1, -1, 3, -1, 6,-1,-1};
        Binarytree tree = new Binarytree();
        Node root = tree.buildtree1(nodes);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter level ");
        int n = sc.nextInt();
        leveltraversal(root,n);
        System.out.println(x);

    }
}