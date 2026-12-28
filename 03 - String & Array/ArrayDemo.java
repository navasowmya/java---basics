public class ArrayDemo {
    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25};

        System.out.println("Array Elements:");
        for (int num : arr) {
            System.out.println(num);
        }

        int sum = 0;
        for (int num : arr) sum += num;

        System.out.println("Sum of Array = " + sum);
    }
}