import java.util.Scanner;

public class StudentBody {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so luong sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] ds = new Student[n];

        for( int i = 0; i<n; i++){
            System.out.println("Nhap sinh vien thu " + (i+1) +": ");
            System.out.print("First name: ");
            String firstName = sc.nextLine();
            System.out.print("Last name: ");
            String lastName = sc.nextLine();

            System.out.println("Nhập địa chỉ nhà:");
            System.out.print("Street: ");
            String street1 = sc.nextLine();
            System.out.print("City: ");
            String city1 = sc.nextLine();
            System.out.print("State: ");
            String state1 = sc.nextLine();
            System.out.print("ZipCode: ");
            long zip1 = Long.parseLong(sc.nextLine());

            Address home = new Address(street1, city1, state1, zip1);

            System.out.println("Nhập địa chỉ trường:");
            System.out.print("Street: ");
            String street2 = sc.nextLine();
            System.out.print("City: ");
            String city2 = sc.nextLine();
            System.out.print("State: ");
            String state2 = sc.nextLine();
            System.out.print("ZipCode: ");
            long zip2 = Long.parseLong(sc.nextLine());

            Address school = new Address(street2, city2, state2, zip2);

            ds[i] = new Student(firstName, lastName, home, school);
        
        }
        System.out.println("\nDANH SACH SINH VIÊN ");
                for (Student s : ds) {
                System.out.println(s);
                System.out.println("----------------------");
            }

        sc.close();
    }
}
