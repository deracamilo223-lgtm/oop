/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraydata;



import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Joan
 */
public class ArrayData {

    public static void mainMenu(){ 
        System.out.println("::: MAIN MENU :::\n"
                + "[1]. Create/register users \n"
                + "[2]. List users \n"
                + "[3]. Search user \n"
                + "[4]. Update user \n"
                + "[5]. Delete user \n"
                + "[6]. Exit \n"
                + ".::: Press an option: ");
    }

    public static void main(String[] args) {

        Scanner data = new Scanner(System.in);

        ArrayList<String> identNumbers = new ArrayList<>();
        ArrayList<String> firstNames = new ArrayList<>();
        ArrayList<String> lastNames = new ArrayList<>();
        ArrayList<String> emails = new ArrayList<>();
        ArrayList<Integer> ages = new ArrayList<>();

        String firstname, lastname, email, key, ident_number;
        int age, opt;
        boolean menu_status = true;

        while(menu_status){

            mainMenu();
            opt = data.nextInt();
            data.nextLine();

            switch(opt){

                case 1:

                    System.out.println("::: REGISTER NEW USER :::");
                    System.out.println("\nUser Nro.: " + (firstNames.size()+1));

                    System.out.print("Identification number: ");
                    ident_number = data.nextLine();

                    if(identNumbers.contains(ident_number)){
                        System.out.println("User already exists. Identification number repeated.");
                        System.out.println("\nPress any key to back to main menu.");
                        key = data.nextLine();
                        break;
                    }

                    System.out.print("First name: ");
                    firstname = data.nextLine();

                    System.out.print("Last name: ");
                    lastname = data.nextLine();

                    System.out.print("Email: ");
                    email = data.nextLine();

                    if(emails.contains(email)){
                        System.out.println("User already exists. Email repeated.");
                        System.out.println("\nPress any key to back to main menu.");
                        key = data.nextLine();
                        break;
                    }

                    System.out.print("Age: ");
                    age = data.nextInt();
                    data.nextLine();

                    identNumbers.add(ident_number);
                    firstNames.add(firstname);
                    lastNames.add(lastname);
                    emails.add(email);
                    ages.add(age);

                    System.out.println("\nUser has been registered successfully !!!");
                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 2:

                    System.out.println("Total users: " + firstNames.size());

                    if(firstNames.size() == 0){

                        System.out.println("No users !!!");

                    }else{

                        System.out.println("-------------------------------------------------------------");
                        System.out.println("ID\tNAME\tLASTNAME\tEMAIL\t\tAGE");
                        System.out.println("-------------------------------------------------------------");

                        for(int j = 0; j < firstNames.size(); j++){

                            System.out.println(
                                    identNumbers.get(j) + "\t" +
                                    firstNames.get(j) + "\t" +
                                    lastNames.get(j) + "\t" +
                                    emails.get(j) + "\t" +
                                    ages.get(j));
                        }
                    }

                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 3:

                    System.out.println("::: SEARCH USER :::");
                    System.out.print("Identification number: ");
                    ident_number = data.nextLine();

                    int position = identNumbers.indexOf(ident_number);

                    if(position != -1){

                        System.out.println("-------------------------------------------------------------");
                        System.out.println("ID\tNAME\tLASTNAME\tEMAIL\t\tAGE");
                        System.out.println("-------------------------------------------------------------");

                        System.out.println(
                                identNumbers.get(position) + "\t" +
                                firstNames.get(position) + "\t" +
                                lastNames.get(position) + "\t" +
                                emails.get(position) + "\t" +
                                ages.get(position));

                    }else{

                        System.out.println("User does not exist.");
                    }

                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 4:

                    System.out.println("::: UPDATE USER :::");
                    System.out.print("Identification number: ");
                    ident_number = data.nextLine();

                    int pos = identNumbers.indexOf(ident_number);

                    if(pos != -1){

                        System.out.println("\nWhat do you want to update?");
                        System.out.println("[1]. First Name");
                        System.out.println("[2]. Last Name");
                        System.out.println("[3]. Email");
                        System.out.println("[4]. Age");
                        System.out.print("Option: ");

                        int field = data.nextInt();
                        data.nextLine();

                        switch(field){

                            case 1:
                                System.out.print("New first name: ");
                                firstNames.set(pos, data.nextLine());
                                System.out.println("User updated successfully.");
                                break;

                            case 2:
                                System.out.print("New last name: ");
                                lastNames.set(pos, data.nextLine());
                                System.out.println("User updated successfully.");
                                break;

                            case 3:

                                System.out.print("New email: ");
                                String newEmail = data.nextLine();

                                if(emails.contains(newEmail)){
                                    System.out.println("Email already exists.");
                                }else{
                                    emails.set(pos, newEmail);
                                    System.out.println("User updated successfully.");
                                }
                                break;

                            case 4:

                                System.out.print("New age: ");
                                ages.set(pos, data.nextInt());
                                data.nextLine();

                                System.out.println("User updated successfully.");
                                break;

                            default:
                                System.out.println("Invalid option.");
                        }

                    }else{

                        System.out.println("User does not exist.");
                    }

                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 5:

                    System.out.println("::: DELETE USER :::");
                    System.out.print("Identification number: ");
                    ident_number = data.nextLine();

                    int deletePos = identNumbers.indexOf(ident_number);

                    if(deletePos != -1){

                        identNumbers.remove(deletePos);
                        firstNames.remove(deletePos);
                        lastNames.remove(deletePos);
                        emails.remove(deletePos);
                        ages.remove(deletePos);

                        System.out.println("User deleted successfully.");

                    }else{

                        System.out.println("User does not exist.");
                    }

                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 6:

                    System.out.println("Bye, bye");
                    menu_status = false;
                    break;

                default:

                    System.out.println("Invalid option. Try again.");
                    break;
            }
        }
    }
}
