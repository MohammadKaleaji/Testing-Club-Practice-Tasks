import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        System.out.println("===== Java Practice Tasks =====");

        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
    }

    // -----------------------------
    // Task 1: Print Student Info
    // -----------------------------
    static void task1() {
        System.out.println("\n--- Task 1: Student Info ---");
        String name = "Sara";
        int age = 20;
        String major = "Computer Science";

        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
        System.out.println("Major: " + major);
    }

    // -----------------------------
    // Task 2: isEven()
    // -----------------------------
    static void task2() {
        System.out.println("\n--- Task 2: isEven ---");

        int[] numbers = { -4, -3, 0, 17, 22 };
        for (int n : numbers) {
            boolean isEven = (n % 2 == 0);
            System.out.println(n + " -> even? " + isEven);
        }
    }

    // -----------------------------
    // Task 3: Largest of 3 numbers
    // -----------------------------
    static void task3() {
        System.out.println("\n--- Task 3: Largest Number ---");

        int a = 12, b = 35, c = 7;
        int largest = a;
        if (b > largest) largest = b;
        if (c > largest) largest = c;

        System.out.println("Numbers: " + a + ", " + b + ", " + c);
        System.out.println("Largest: " + largest);
    }

    // -----------------------------
    // Task 4: Grade Calculator
    // -----------------------------
    static void task4() {
        System.out.println("\n--- Task 4: Grade Calculator ---");

        int[] scores = {95, 83, 50, 101};
        for (int s : scores) {
            String grade;
            if (s < 0 || s > 100) grade = "Invalid";
            else if (s >= 90) grade = "A";
            else if (s >= 80) grade = "B";
            else grade = "Fail";

            System.out.println("Score " + s + " -> " + grade);
        }
    }

    // -----------------------------
    // Task 5: Calculator
    // -----------------------------
    static void task5() {
        System.out.println("\n--- Task 5: Calculator ---");

        System.out.println("Enter two numbers: ");
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        //double a = 10, b = 5;
        System.out.println("Add: " + (a + b));
        System.out.println("Subtract: " + (a - b));
        System.out.println("Multiply: " + (a * b));
        System.out.println("Divide: " + (a / b));
    }

    // -----------------------------
    // Task 6: String Utils
    // -----------------------------
    static void task6() {
        System.out.println("\n--- Task 6: String Utils ---");

        String sentence = "Java makes automation fun";
        String word = "Java";

        System.out.println("Length of 'hello': " + "hello".length());
        System.out.println("Sentence: " + sentence);
        System.out.println("Contains word '" + word + "'? " + sentence.contains(word));

        String reversed = new StringBuilder("Selenium").reverse().toString();
        System.out.println("Reverse of 'Selenium': " + reversed);
    }
}
