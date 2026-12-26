package lecture_50;

import java.util.Scanner;

public class binary_tree {
    public class Node{
        int val;
        Node left;
        Node right;
    }
    private Node root;
    public binary_tree(){
        root=createTree();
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
    public void display(){
        display(root);
    }
   private void display(Node main){
        if(main==null){
            return;
        }
        String s="";
        s="<--"+main.val+"-->";
        if(main.left!=null){
            s=main.left.val+s;
        }
        else{
            s="."+s;
        }
        if(main.right!=null){
            s=s+main.right.val;
        }
        else{
            s=s+".";
        }
        System.out.println(s);
        display(main.left);
        display(main.right);
    }
    public boolean find(int item){
        return find(this.root,item);
    }
    private boolean find(Node main,int item){
        if(main==null){
            return false;
        }
        if(main.val==item){
            return true;
        }
        boolean left=find(main.left,item);
        boolean right=find(main.right,item);
        return left || right;
    }
}
