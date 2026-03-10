import java.util.Arrays;
public class Dpmemoisation {
    static int[] dp;
    static int fibDp(int n){
        if(n==0)
            return 0;
        if(n==1)
            return 1;
        if(dp[n]!=-1)
            return dp[n];
        dp[n]=fibDp(n-1)+fibDp(n-2);
        return dp[n];
    }
    public static void main(String args[]){
        dp=new int [8];
        Arrays.fill(dp,-1);
        int ans=fibDp(7);
        System.out.println(ans);

    }
}
