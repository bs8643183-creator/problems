import java.util.*;

public class problem1 {
    public static int maxUniqueCyclicSum(String S) {
        int n = S.length();
        int[] vals = new int[n];
        for (int i = 0; i < n; i++) {
            vals[i] = S.charAt(i) - 'a' + 1;
        }

        
        int[] doubled = new int[2 * n];
        for (int i = 0; i < n; i++) {
            doubled[i] = vals[i];
            doubled[i + n] = vals[i];
        }

        Set<Integer> seen = new HashSet<>();
        int left = 0, currSum = 0, maxSum = 0;

        for (int right = 0; right < doubled.length; right++) {
            while (seen.contains(doubled[right])) {
                seen.remove(doubled[left]);
                currSum -= doubled[left];
                left++;
            }

            seen.add(doubled[right]);
            currSum += doubled[right];

            
            if (right - left + 1 > n) {
                seen.remove(doubled[left]);
                currSum -= doubled[left];
                left++;
            }

            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String S = sc.nextLine();
        System.out.println(maxUniqueCyclicSum(S));
    }
}
