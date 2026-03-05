import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.*;

public class Bai1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print(" ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("");
            return;
        }
        List<Double> mucvanchuyen = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print(" " + (i + 1) + ": ");
            double diem = sc.nextDouble();
            mucvanchuyen.add(diem);
        }
        double max = mucvanchuyen.get(0);
        double min = mucvanchuyen.get(0);
        double tong = 0;
        int diemgioi = 0;

        for (int i = 0; i < mucvanchuyen.size(); i++) {

            double diem = mucvanchuyen.get(i);

            if (diem > max) {
                max = diem;
            }

            if (diem < min) {
                min = diem;
            }

            if (diem >= 8.5) {
                diemgioi++;
            }

            tong += diem;
        }

        double trungbinh = tong / n;

        System.out.println(" " + max);
        System.out.println("" + min);

        for (int i = 0; i < mucvanchuyen.size() - 1; i++) {
            for (int j = i + 1; j < mucvanchuyen.size(); j++) {
                if (mucvanchuyen.get(i) < mucvanchuyen.get(j)) {
                    double temp = mucvanchuyen.get(i);
                    mucvanchuyen.set(i, mucvanchuyen.get(j));
                    mucvanchuyen.set(j, temp);
                }
            }
        }
        System.out.println("");
        for (int i = 0; i < mucvanchuyen.size(); i++) {
            System.out.println(mucvanchuyen.get(i));
        }

        sc.close();
    }
}