import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AddressBook agenda = new AddressBook();
        agenda.load("contacts.csv");

        Scanner sc = new Scanner(System.in);
        int option = 0;

        while (option != 4) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. List contacts");
            System.out.println("2. Create contact");
            System.out.println("3. Delete contact");
            System.out.println("4. Exit");
            System.out.println("Choose an option: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    agenda.list();
                    break;
                case 2:
                    agenda.create();
                    break;
                case 3:
                    agenda.delete();
                    break;
                case 4:
                    System.out.println("Existing program...");
                    break;
                default:
                    System.out.println("Invalid option");

            }
        }
        sc.close();
    }
}
