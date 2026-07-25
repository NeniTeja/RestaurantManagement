package com.project;

import java.util.Scanner;

public class RestaurantMain {
    public static void main(String[] args) {
        RestaurantMethods obj = new RestaurantMethods();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("*************************************");
            System.out.println("*************************************");
            System.out.println("*************************************");
            System.out.println("*******1. Add Menu Item  ************");
            System.out.println("*******2. View All Menu Items  ******");
            System.out.println("*******3. Update Item Price  ********");
            System.out.println("*******4. Search Item   *************");
            System.out.println("*******5. Delete Item  **************");
            System.out.println("*******6. Exit   ********************");
            System.out.println("*******7.Search Item by Name ********");
            System.out.println("*************************************");
            System.out.println("*************************************");
            System.out.println("**************************************");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Enter Item Name");
                    String name = sc.next();

                    System.out.println("Enter Category");
                    String category = sc.next();

                    System.out.println("Enter Price");
                    double price = sc.nextDouble();
                    obj.addMenuItem(name, category, price);
                    break;
                case 2:
                    obj.viewAllItems();
                    break;
                case 3:
                    System.out.println("Enter Item ID");
                    int id = sc.nextInt();

                    System.out.println("Enter New Price");
                    double newPrice = sc.nextDouble();
                    obj.updatePrice(id, newPrice);
                    break;
                case 4:
                    System.out.println("Enter Item ID");
                    id = sc.nextInt();
                    obj.searchItem(id);
                    break;
                case 5:
                    System.out.println("Enter Item ID");
                    id = sc.nextInt();
                    obj.deleteItem(id);
                    break;
                case 6:
                    System.out.println("Thank You");
                    return;
                case 7:
                    System.out.println("Enter Item Name");
                    name = sc.next();
                    obj.searchItemByName(name);
                default:
                    System.out.println("Invalid Choice");
            }

        }

    }

}