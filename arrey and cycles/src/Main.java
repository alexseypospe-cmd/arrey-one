import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        // Задание 1
        System.out.println("Задание 1");
        int[] whole = new int[3]; // целые числа
        double[] fractional = {1.57, 7.654, 9.986};// дробные числа
        int[] namba = {7, 5, 3};// целые объявленые
        // Задиние 2
        System.out.println("Задание 2");

        whole[0] = 1;
        whole[1] = 2;
        whole[2] = 3;
        // целые в строку через запятую
        for (int i = 0; i < whole.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            System.out.print(whole[i]);
        }
        System.out.println();
        // дробные в строку через запятую
        for (int i = 0; i < fractional.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            System.out.print(fractional[i]);
        }
        System.out.println();
        // произволные в строку через запятую
        for (int i = 0; i < namba.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            System.out.print(namba[i]);
        }
        System.out.println();

        // Задание 3
        System.out.println("Задание 3");
        // целые числа обратный порядок
        for (int i = whole.length - 1; i >= 0; i--) {
            if (i < whole.length - 1) {
                System.out.print(",");
            }
            System.out.print(whole[i]);
        }
        // дробные числа братный порядок
        System.out.println();
        for (int i = fractional.length - 1; i >= 0; i--) {
            if (i < fractional.length - 1) {
                System.out.print(",");
            }
            System.out.print(fractional[i]);
        }

        // произвольные числа обратный порядок
        System.out.println();
        for (int i = namba.length - 1; i >= 0 ; i--) {
            if (i < namba.length -1){
                System.out.print(",");
            }
                System.out.print(namba[i]);
        }
        System.out.println();

        // Задание 4
        System.out.println("Задание 4");
        // нечетные + 1
        whole[0] = 1;
        whole[1] = 2;
        whole[2] = 3;
        for (int i = 0; i < whole.length; i++) {
            if (whole[i] % 2 != 0) {
                whole[i]++;
            }
        }
            System.out.print(Arrays.toString(whole));
    }
}