package arrays;

public class FindNumbersWithEvenNumberOfDigits {

    public int findNumbers(int[] nums) {
        int count = 0;
        for (int num : nums) {
            int digits = 0;
            while (num != 0) {
                num /= 10;
                digits++;
            }
            if (digits % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        FindNumbersWithEvenNumberOfDigits digits = new FindNumbersWithEvenNumberOfDigits();
        System.out.println(digits.findNumbers(new int[]{12, 345, 2, 6, 7896}));
    }
}
