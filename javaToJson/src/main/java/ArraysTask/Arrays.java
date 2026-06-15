package ArraysTask;
public class Arrays {
    public static int[] squareArray() {
        int[] numbers = {8, 6, 2, 5, 1};
        int[] squared = new int[numbers.length];
        for (int count = 0; count < numbers.length; count++) {
            squared[count] = numbers[count] * numbers[count];
        }
        return squared;
    }
}