package bank;

import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        ConsoleOperationLogger logger = new ConsoleOperationLogger();
        AccountService accountService = new AccountService(logger);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Basit Banka Yonetim Sistemine Hosgeldiniz!");
        while (true) {
            System.out.println(" ");
            System.out.println("Lutfen yapmak istediginiz islemi secin:");
            System.out.println("1- Yeni Musteri Ekle");
            System.out.println("2- Vadesiz Hesap Ac (Checking)");
            System.out.println("3- Vadeli Hesap Ac (Savings)");
            System.out.println("4- Hesaba Para Yatir");
            System.out.println("5- Hesaptan Para Cek");
            System.out.println("6- Hesap Bakiyesi Goruntule");
            System.out.println("7- Hesap Islem Gecmisi Goruntule");
            System.out.println("0- Cikis");
            System.out.println("Seciminiz:");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Yeni Musteri Ekle");
                    System.out.println("Yemi musteri idsini girin: ");
                    int customerId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Yemi musteri ismini girin: ");
                    String firstName = scanner.nextLine();
                    System.out.println("Yemi musteri soyismini girin: ");
                    String lastName = scanner.nextLine();
                    Customer customer = new Customer(customerId, firstName, lastName);
                    accountService.addCustomer(customer);
                    break;
                case 2:
                    System.out.println("Vadesiz Hesap Ac (Checking)");
                    System.out.println("Yeni hesap numarasini girin (Long");
                    long checkingAccountNumber = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Hesap sahibinin musteri idsini girin: ");
                    int checkingCustomerId = scanner.nextInt();
                    scanner.nextLine();
                    accountService.openCheckingAccount(checkingAccountNumber, checkingCustomerId);
                    break;
                case 3:
                    System.out.println("Vadeli Hesap Ac (Savings)");
                    System.out.println("Yeni hesap numarasini girin (Long");
                    long savingAccountNumber = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Hesap sahibinin musteri idsini girin: ");
                    int savingCustomerId = scanner.nextInt();
                    scanner.nextLine();
                    accountService.openSavingAccount(savingAccountNumber, savingCustomerId);
                    break;
                case 4:
                    System.out.println("Hesaba Para Yatir");
                    System.out.println("Hesap numarasini girin (Long");
                    long depositAccountNumber = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Yatirilacak miktari girin: ");
                    double depositAmount = scanner.nextDouble();
                    scanner.nextLine();
                    accountService.depositToAccount(depositAccountNumber, depositAmount);
                    break;
                case 5:
                    System.out.println("Hesaptan Para Cek");
                    System.out.println("Hesap numarasini girin (Long");
                    long withdrawAccountNumber = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Cekilecek miktari girin: ");
                    double withdrawAmount = scanner.nextDouble();
                    scanner.nextLine();
                    accountService.withdrawFromAccount(withdrawAccountNumber, withdrawAmount);
                    break;
                case 6:
                    System.out.println("Hesap bakiyesi Goruntule");
                    System.out.println("Hesap numarasini girin (Long");
                    long balanceAccountNumber = scanner.nextLong();
                    scanner.nextLine();
                    accountService.printBalances(balanceAccountNumber);
                    break;
                case 7:
                    System.out.println("Hesap islem gecmisi Goruntule");
                    System.out.println("Hesap numarasini girin (Long");
                    long transactionAccountNumber = scanner.nextLong();
                    scanner.nextLine();
                    accountService.printTransactions(transactionAccountNumber);
                    break;
                case 0:
                    System.out.println("Programdan cikiliyor, Iyi gunler!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Gecersiz secim, lutfen menudeki seceneklerden birini kullanin");
                    break;
            }

        }


    }
}
