package lecture_44;

public class next_greater_ele_bruteforce {
    public static void main(String[] args) {
        int []arr={11,9,13,21,3};
        int[]ans=new int[arr.length];
        solve(arr,ans);
        for(int i=0;i<arr.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
    public static int[] solve(int []arr,int[]ans){
        for(int i=0;i<arr.length;i++){
            ans[i]=-1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>arr[i]){
                    ans[i]=arr[j];
                    break;
                }
            }
        }
        return ans;
    }
}
