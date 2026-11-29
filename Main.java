import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccountDAO dao = new BankAccountDAO();

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Account");
            System.out.println("2. Display Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Update Account");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Enter Account Type: ");
                    String type = sc.nextLine();

                    BankAccount a = new BankAccount(
                        0, name, balance, type
                    );

                    dao.insertAccount(a);
                    break;

                case 2:
                    dao.displayAccounts();
                    break;

                case 3:

                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();

                    dao.getAccountById(id);
                    break;

                case 4:

                    System.out.print("Enter Account ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Balance: ");
                    double newBalance = sc.nextDouble();

                    dao.updateAccount(updateId, newBalance);
                    break;

                case 5:

                    System.out.print("Enter Account ID: ");
                    int deleteId = sc.nextInt();

                    dao.deleteAccount(deleteId);
                    break;

                case 6:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}