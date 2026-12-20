package lecture_44;

import java.util.Stack;

public class next_greater_ele_optimal {
    public static void main(String[] args) {
        int []arr={11,9,13,21,3};
        solve(arr);
    }
    public static void solve(int[]arr){
        int[]ans=new int [arr.length];
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.empty() && arr[st.peek()]<arr[i]){
                ans[st.pop()]=arr[i];
            }
            st.push(i);
        }
        while (!st.isEmpty()){
            ans[st.pop()]=-1;
        }
        for(int i=0;i< ans.length;i++){
            System.out.println(ans[i]);
        }
    }
}
