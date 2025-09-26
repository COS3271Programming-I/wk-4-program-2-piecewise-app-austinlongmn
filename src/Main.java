import java.util.Scanner;

public class Main {

  private static int f(int x) {
    if (x < 0) {
      return 3 * x + 7;
    } else if (x <= 10) {
      return (int) Math.pow(x, 2) + 8;
    } else {
      return (int) Math.pow(x, 3) - 6 * (int) Math.pow(x, 2);
    }
  }

  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      System.out.print("Enter a number: ");

      int x = scanner.nextInt();
      scanner.nextLine();

      System.out.format("The answer is: %d\n", f(x));
    }
  }
}
