package asror_uz;

import asror_uz.model.Users;
import asror_uz.service.Database;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        CRUD --> amallari

//        1 - Create

        Scanner scannerInt = new Scanner(System.in);
        Scanner scannerString = new Scanner(System.in);

        while (true) {

            System.out.println("""
                    1. Create
                    2. Read
                    3. Update
                    4. Delete
                    """);


            int tanlash = scannerInt.nextInt();

            switch (tanlash) {
                case 1 -> {
                    System.out.println(" Enter id :");
                    Long userid = scannerInt.nextLong();

                    System.out.println(" Enter firstname : ");
                    String ism = scannerString.nextLine();

                    System.out.println(" Enter lastname : ");
                    String familiya = scannerString.nextLine();

                    System.out.println(" Enter age : ");
                    int yosh = scannerInt.nextInt();

                    Users users = new Users(userid, ism, familiya, yosh);
                    Database database = new Database();
                    database.createUser(users);
                }

                //        2 - Red

                case 2 -> {
                    Database database = new Database();
                    database.redUser();
                }

                //        3 - Update

                case 3 -> {
                    System.out.println("Qaysi ID ni yangilaysiz?");
                    long id = scannerInt.nextLong();

                    System.out.println("Yangi firstname:");
                    String firstname = scannerString.nextLine();

                    System.out.println("Yangi lastname:");
                    String lastname = scannerString.nextLine();

                    System.out.println("Yangi age:");
                    int age = scannerInt.nextInt();

                    Users users = new Users(id, firstname, lastname, age);
                    Database database = new Database();
                    database.updateUser(users);
                }

                //        4 - Delete

                case 4 -> {
                    System.out.println("Qaysi ID ni o‘chirasiz?");
                    long id = scannerInt.nextLong();

                    Database database = new Database();
                    database.deleteUser(id);
                }

            }


        }
    }
}