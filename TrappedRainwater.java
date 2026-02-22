import java.util.Arrays;

/**
 * CS146 - Assignment 3
 * Trapped Rainwater Problem (Elevation Map)
 *
 * Given an array height[] where height[i] is the elevation at index i,
 * compute how much water is trapped after raining.
 *
 * Approach used here: Two pointers
 * Time:  O(n)
 * Space: O(1)
 */
public class TrappedRainwater {

    /**
     * Computes trapped rainwater using two pointers.
     *
     * Idea:
     *  - Maintain left and right pointers
     *  - Track max heights seen so far from left (leftMax) and right (rightMax)
     *  - Water trapped at a position depends on the smaller boundary max
     */
    public static int trap(int[] height) {
        if (height == null || height.length == 0) return 0;

        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] <= height[right]) {
                // Process left side
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                // Process right side
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }

        return water;
    }

    // ---------------------------
    // Main Demo
    // ---------------------------
    public static void main(String[] args) {

        int[] elevation = {1, 2, 1, 4, 1, 2, 1, 5, 0, 0, 2, 1, 5};

        System.out.printf("Elevation Map: %s%n", Arrays.toString(elevation));
        System.out.printf("Trapped Water: %d units%n", trap(elevation));
        System.out.printf("Expected (prompt): 26 units%n");
    }
}