package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book\n2. View Books\n3. Add User\n4. Issue Book\n5. Return Book\n6. View Users\n7. Exit");
            System.out.print("Choose: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: lib.addBook(); break;
                case 2: lib.viewBooks(); break;
                case 3: lib.addUser(); break;
                case 4: lib.issueBook(); break;
                case 5: lib.returnBook(); break;
                case 6: lib.viewUsers(); break;

                case 7:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid Choice!");
            }
        }
    }
}