package arrays;

import java.util.Arrays;

public class SquaresSorted {

    public static void main(String[] args) {
        SquaresSorted squaresSorted = new SquaresSorted();
        squaresSorted.sortedSquares2(new int[]{-4, -1, 0, 3, 10});
    }

    public int[] sortedSquares1(int[] nums) {
        int[] squares = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            squares[i] = nums[i] * nums[i];
        }
        //Arrays.sort() methodi uchun qilingan
        for (int i = 0; i < squares.length - 1; i++) {
            for (int j = 0; j < squares.length - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        return nums;
    }

    public int[] sortedSquares2(int[] nums) {
        int[] result = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            result[i] = nums[i] * nums[i];
        }

        Arrays.sort(result);
        return result;
    }
}
