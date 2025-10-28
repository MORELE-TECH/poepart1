/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart1;
import com.mycompany.poepart.Login;
import java.util.Scanner;

public class Poepart {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== User Registration ===");

        
        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

       
        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        
        String username;
        while (true) {
            System.out.print("Enter username: ");
            username = input.nextLine();

            if (isValidUsername(username)) {
                System.out.println("Username successfully captured for " + firstName + " " + lastName + ".");
                break;
            } else {
                System.out.println("Username is not correctly formatted. " +
                                   "It must contain an underscore (_) and be no more than 5 characters long.");
            }
        }
        String password;
        while (true) {
            System.out.print("Enter password: ");
            password = input.nextLine();

            if (isValidPassword(password)) {
                System.out.println("Password successfully captured.");
                break;
            } else {
                System.out.println("Password is not correctly formatted. " +
                                   "It must be at least 8 characters, contain a capital letter, a number, and a special character.");
            }
        }

        String cellphone;
        while (true) {
            System.out.print("Enter cellphone number (+27XXXXXXXXX): ");
            cellphone = input.nextLine();

            if (cellphone.matches("\\+27\\d{9}")) {
                System.out.println("Cellphone number successfully added.");
                break;
            } else {
                System.out.println("Cellphone number incorrectly formatted or does not contain international code.");
            }
        }

        Login user = new Login(firstName, lastName, username, password, cellphone);

    
        String registerResult = user.registerUser();
        System.out.println(registerResult);

       
        if (registerResult.equals("The user hasbeen registered successfully")) {
            System.out.println("\n=== User Login ===");

            System.out.print("Enter username to login: ");
            String loginUsername = input.nextLine();

            System.out.print("Enter password to login: ");
            String loginPassword = input.nextLine();

            boolean loginSuccess = (username.equals(loginUsername) && password.equals(loginPassword));
            String loginStatus = loginSuccess
                    ? "Welcome " + firstName + " " + lastName + ", it is great to see you again."
                    : "Username or password is incorrect, please try again.";

            System.out.println(loginStatus);
        }

        input.close();
    }

   
    public static boolean isValidUsername(String username) {
        return username.contains("_") && username.length() <= 5;
    }


    public static boolean isValidPassword(String password) {
        return password.length() >= 8 &&
               password.matches(".[A-Z].") &&    
               password.matches(".\\d.") &&     
               password.matches(".[!@#$%^&()].*"); 
    }                                                                                                                                                                                                                          }