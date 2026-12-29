import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 different numbers:");

        for (int i = 0; i < numbers.length; i++) {
            boolean duplicate;

            do {
                System.out.print("Number " + (i + 1) + ": ");
                int number = input.nextInt();
                duplicate = false;

                for (int j = 0; j < i; j++) {
                    if (numbers[j] == number) {
                        duplicate = true;
                        System.out.println("Enter a different number.");
                        break;
                    }
                }

                if (!duplicate) {
                    numbers[i] = number;
                }

            } while (duplicate);
        }

        processArray(numbers);
        input.close();
    }

    public static void processArray(int[] numbers) {

        // Bubble sort
        sortArray(numbers);

        System.out.print("Sorted array: ");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();
findSecondNumbers(numbers);
       
    }
    public static void sortArray(int[] numbers) {
    for (int i = 0; i < numbers.length - 1; i++) {
        for (int j = 0; j < numbers.length - 1 - i; j++) {
            if (numbers[j] > numbers[j + 1]) {
                int temp = numbers[j];
                numbers[j] = numbers[j + 1];
                numbers[j + 1] = temp;
            }
        }
    }
}
    public static void findSecondNumbers(int[] numbers) {
    System.out.println("Second lowest: " + numbers[1]);
    System.out.println("Second highest: " + numbers[numbers.length - 2]);
}
}
