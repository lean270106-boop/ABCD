package BaiHinh;

import java.util.Scanner;

public class CircleTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so luong hinh tron: ");
        int n = sc.nextInt();

        Circle[] ds = new Circle[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n Hinh tron thu " + (i + 1) + ": ");

            System.out.print("Nhập toa do tam x:" );
            int x = sc.nextInt();
            System.out.print("Nhập toa do tam y:" );
            int y = sc.nextInt();
            

            System.out.print("Nhap ban kinh: ");
            double r = sc.nextDouble();

            ds[i] = new Circle(x, y, r);
        }

        System.out.println("\nDanh sach: ");
        for (Circle c : ds) {
            System.out.println(c);
            System.out.printf("Duong kinh: %.2f\n", c.getDiameter());
            System.out.printf("Chu vi: %.2f\n", c.getCircumference());
            System.out.printf("Dien Tich: %.2f\n", c.getArea());
            System.out.println("----------------------");
        }

        sc.close();
    }
}
