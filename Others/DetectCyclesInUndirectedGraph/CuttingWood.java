package Others.DetectCyclesInUndirectedGraph;

import java.util.Arrays;

public class CuttingWood {
    public static int maxWoodLength(int[] woods, int k) {
        int low = 1;
        int high = Arrays.stream(woods).max().getAsInt();
        // run a binary search to find the best value of m which makes k m-pieces
        int res = 0;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(possibleToCut(woods, k, mid)){
                res = mid;
                low = mid+1;
            } else {
                high = mid - 1;
            }
        }
        return res;
    }
    public static boolean possibleToCut(int[] woods, int k, int m){
        int count = 0;
        for(int wood : woods){
            count +=  wood/m;
            if(count >= k) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int k = 7;
        int woods[] = new int[]{232, 124, 456};
        System.out.println(maxWoodLength(woods, k)); 
    }
}


// [15, 10, 7] ; k = 8
// low = 1 ; high = max
// [232, 124, 456] with k = 7 gives 114