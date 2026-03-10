
public class Maxsumconstantwindow {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int k = 3;
        int maxsum=0;
        int sum=0;
        int l=0;
        int r=k-1;
        for(int i=l;i<=r;i++){
            sum+=arr[i];
        }
        maxsum=Math.max(maxsum, sum);
        while(r<arr.length-1){
            sum=sum-arr[l];
             l++;
            r++;
            sum=sum+arr[r];
            maxsum=Math.max(maxsum, sum);
           
        }
        System.out.println(maxsum);
    }
}
