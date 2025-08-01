package arrays;

public class ArrayInserting {
    public static void main(String[] args) {
//        insertStartOfArray();
//        duplicateZeros(new int[]{1, 0, 2, 3, 0, 4, 5, 0});
    }


    public static void insertEndOfArray() {
        int[] intArray = new int[6];
        for (int i = 0; i < 3; i++) {
            intArray[i] = i;
        }

        for (int i = 0; i < intArray.length; i++) {
            System.out.println("Index " + i + " contains " + intArray[i]);
        }
    }

    public static void insertStartOfArray() {
        int[] intArray = new int[6];
        for (int i = 3; i >= 0; i--) {
            intArray[i + 1] = intArray[i];
        }
        intArray[0] = 20;
    }

    public static void insertAnyPositionOfArray() {
        int[] intArray = new int[6];
        for (int i = 4; i >= 2; i--) {
            intArray[i + 1] = intArray[i];
        }
        intArray[2] = 30;
    }

    public void duplicateZeros(int[] arr) {
        int possibleDups = 0;
        int length = arr.length - 1;

        for (int left = 0; left <= length - possibleDups; left++) {
            if (arr[left] == 0) {
                if (left == length - possibleDups) {
                    arr[length] = 0;
                    length -= 1;
                    break;
                }
                possibleDups++;
            }
        }

        int last = length - possibleDups;

        for (int i = last; i >= 0; i--) {
            if (arr[i] == 0) {
                arr[i + possibleDups] = 0;
                possibleDups--;
                arr[i + possibleDups] = 0;
            } else {
                arr[i + possibleDups] = arr[i];
            }
        }
    }


}
