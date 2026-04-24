package Day1;
import java.util.*;

public class MajorityElement {

    public int majorityElement(int[] nums) {
        return sol(nums);
    }

    public static int sol(int arr[]) {
        int cnt = 0;
        int val = 0;
        int i = 0;

        while (i < arr.length) {
            if (cnt == 0) {
                cnt = 1;
                val = arr[i];
            } 
            else if (arr[i] == val) {
                cnt++;
            } 
            else {
                cnt--;
            }
            i++;
        }

        return val;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        // Input elements
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        MajorityElement obj = new MajorityElement();

        int result = obj.majorityElement(nums);

        // Output
        System.out.println("Majority Element: " + result);

        sc.close();
    }
}