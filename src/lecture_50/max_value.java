package lecture_50;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class max_value {
    public class Node {
        int val;
        Node left;
        Node right;
    }

    private Node root;

    public max_value() {
        root = createTree();
    }
    Scanner sc=new Scanner(System.in);
    private Node createTree(){
        int item= sc.nextInt();
     Node main=new Node();
        main.val=item;
        Boolean hasleftChild=sc.nextBoolean();
        if(hasleftChild){
            main.left=createTree();
        }
        Boolean hasrightChild=sc.nextBoolean();
        if(hasrightChild){
            main.right=createTree();
        }
        return main;
    }
    public int max()
    {
         return max(this.root);
    }
    private int max(Node nn){
        if(nn==null){
            return Integer.MIN_VALUE;
        }
        int maximum=nn.val;
        int left=max(nn.left);
        int right=max(nn.right);
return Math.max(Math.max(left,right),maximum);
    }
    public int ht(){
        return ht(this.root);
    }
    private int ht(Node nn){
        int left=ht(nn.left);
        int right=ht(nn.right);
        return Math.max(left,right)+1;
    }
    public void preorder(){
        preorder(this.root);
        System.out.println();
    }
    private void preorder(Node nn){
        if(nn==null){
            return;
        }
        System.out.print(nn.val+" ");
        preorder(nn.left);
        preorder(nn.right);
    }
    public void postorder(){
        postorder(this.root);
        System.out.println();
    }
    private void postorder(Node nn){
        if(nn==null){
            return;
        }
        postorder(nn.left);
        postorder(nn.right);
        System.out.print(nn.val+" ");
    }
    public void inorder(){
        inorder(this.root);
        System.out.println();
    }
    private void inorder(Node nn){
        if(nn==null){
            return;
        }
        inorder(nn.left);
        System.out.print(nn.val+" ");
        inorder(nn.right);
    }
    public void levelorder(){
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node remove=q.poll();
            System.out.println(remove.val+" ");
            if(remove.left!=null){
                q.add(remove.left);
            }
            if(remove.right!=null){
                q.add(remove.right);
            }

        }
    }
    public static void main(String[] args) {
        max_value value=new max_value();
        System.out.println( value.max());
        value.preorder();
        value.postorder();
        value.inorder();
    }
}
