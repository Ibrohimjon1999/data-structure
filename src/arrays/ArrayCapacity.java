package arrays;

public class ArrayCapacity {

    public static void main(String[] args) {
        DVD[] array = new DVD[6];
        int capacity = array.length;
        System.out.println("The Array has a capacity of " + capacity);

        int[] arrays = new int[6];

        int length = 0;
        for (int i = 0; i < 3; i++) {
            arrays[i] = i * i;
            // Each time we add an element, the length goes up by one.
            length++;
        }

        System.out.println("The Array has a capacity of " + arrays.length);
        System.out.println("The Array has a length of " + length);
    }
}
