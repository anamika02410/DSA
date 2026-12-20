package lecture_45;

import java.util.Stack;

public class stock_span {
    public static void main(String[] args) {
        int []arr={30,35,40,38,35};
        solve(arr);
    }
    public static void solve(int[]arr){
        int[]ans=new int[arr.length];
        Stack<Integer>st=new Stack<>();
        for(int i=0;i< arr.length;i++){
            while(!st.empty() && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            if(st.empty()){
                ans[i]=i+1;
            }
            else{
                ans[i]=i- st.peek();
            }
            st.push(i);
        }
        for(int i=0;i< ans.length;i++){
            System.out.println(ans[i]);
        }
    }
}
