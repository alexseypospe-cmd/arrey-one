import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // int [] weights = {80,81,82,83,84,85,86,87,0,0,0,0};
        //  weights[0] = 80;
        //int decemberWeight = weights[0];
        // System.out.println(decemberWeight);
        // System.out.println(weights[0]);
        // System.out.println(weights[5]);
        //int december = 0;
        //System.out.println(weights[0]);
        // for (int i = 0; i < weights.length; i++) {
        //     System.out.println(weights[i]);
        //}
        // Задание 1
        System.out.println("Задание 1");
        int[] whole = new int[3]; // целые числа
        double[] fractional = {1.57, 7.654, 9.986};// дробные числа
        int[] namba = {7, 5, 3};
        // Задиние 2
        System.out.println("Задание 2");
        whole[0] = 1;
        whole[1] = 2;
        whole[2] = 3;
        // System.out.print(whole[0]+","+whole [1]+","+whole [2]);
        for (int i = 0; i < whole.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            System.out.print(whole[i]);
        }
        System.out.println();
        for (int i = 0; i < fractional.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            System.out.print(fractional[i]);
        }
        System.out.println();
        for (int i = 0; i < namba.length; i++) {
            if (i > 0) {
                System.out.print(",");
            }
            System.out.print(namba[i]);
        }
        System.out.println();

        // Задание 3
        System.out.println("Задание 3");
        for (int i = whole.length - 1; i >= 0; i--) {
            if (i < whole.length - 1) {
                System.out.print(",");
            }
            System.out.print(whole[i]);
        }

        System.out.println();
        for (int i = fractional.length - 1; i >= 0; i--) {
            if (i < fractional.length - 1) {
                System.out.print(",");
            }
            System.out.print(fractional[i]);
        }
        System.out.println();

        // Задание 4
        System.out.println("Задание 4");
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