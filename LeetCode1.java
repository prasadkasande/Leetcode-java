import java.util.Arrays;
import java.util.Scanner;

public class LeetCode1 {

    public static void main(String[] args) {
        int [] nums = {1,4,2,6,7};
        int [] numsTwo = new int[2];
        int target = new Scanner(System.in).nextInt();
        for(int i = 0 ; i<nums.length;i++){
            for(int j = 0 ; j< nums.length ; j++){
                if(i==j){
                    continue;

                }
                if(nums[i] + nums[j]==target){
                    numsTwo[0] = i;
                    numsTwo[1] = j;
                    break;
                }
            }
        }
        System.out.println(Arrays.toString(numsTwo));
    }
    
}


