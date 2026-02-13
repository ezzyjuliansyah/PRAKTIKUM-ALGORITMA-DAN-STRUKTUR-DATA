import java.util.Scanner;

public class Perulangan {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Masukkan NIM: ");
    long NIM = input.nextLong();
    int lastTwoDigitNIM = (int) (NIM % 100);

    if (lastTwoDigitNIM < 10) {
      lastTwoDigitNIM += 10;
    }

    for (int i = 1; i <= lastTwoDigitNIM; i++) {
      if (i == 10 || i == 15) {
        continue;
      } 

      if (i % 3 == 0) {
        System.out.print("# ");
      } else if (i % 2 == 0 && !(i % 3 == 0)) {
        System.out.print(i + " ");
      } else if (i % 2 != 0 && !(i % 3 == 0)) {
        System.out.print("* ");
      }
    }

    input.close();
  }
}