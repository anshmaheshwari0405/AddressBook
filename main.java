import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Contact c = new Contact();

        System.out.print("First Name: ");
        c.setFirstName(sc.nextLine());

        System.out.print("Last Name: ");
        c.setLastName(sc.nextLine());

        System.out.print("Address: ");
        c.setAddress(sc.nextLine());

        System.out.print("City: ");
        c.setCity(sc.nextLine());

        System.out.print("State: ");
        c.setState(sc.nextLine());

        System.out.print("Zip: ");
        c.setZip(sc.nextLine());

        System.out.print("Phone: ");
        c.setPhone(sc.nextLine());

        System.out.print("Email: ");
        c.setEmail(sc.nextLine());

        System.out.println();
        System.out.println(c);

        sc.close();
    }
}