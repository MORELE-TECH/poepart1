/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Login {
    private String firstName;
    private String lastName;
    private String userName;
    private String password;
    private String cellphoneNumber;

   
public Login(String firstName, String lastName, String userName, String password, String cellphoneNumber) {
    this.firstName=firstName;
    this.lastName=lastName;
    this.userName=userName;
    this.password=password;
    this.cellphoneNumber=cellphoneNumber;
   
    
}    
public boolean checkuserName() {
    if (userName.contains("_") && userName.length () <=5) {
        return true;
    }else {
        return false;
    }
}
public boolean checkpassword(String password) {
   boolean hasLength = password.length() >= 8;
   boolean hasUppercase = password.matches(".[A-Z].");
   boolean hasNumber = password.matches(".[0-9].");
   boolean hasSpecialChar = password.matches("^(?=.[A-Z])(?=.[0-9])(?=.*[^a-zA-Z0-9]).{8,}$");
   return hasLength && hasUppercase && hasNumber && hasSpecialChar;
}
public boolean checkcellphoneNumber() {
    boolean startsWithCode = cellphoneNumber.startsWith("+27");
    boolean correctLength = cellphoneNumber.length() == 12;
    return startsWithCode && correctLength;
}

public String registerUser (){
    boolean usernameValid = checkuserName();

    if (!usernameValid) {
        return "The userName is incorrectly formatted (Valid: " + usernameValid + ")";
    } else if (!checkpassword(password)) {
        return "The password does not meet the complexity requirements";
    } else {
        return "The user has been registered successfully (Valid username: " + usernameValid + ")";
    }
}

public boolean loginUser(){
    if (this.userName.equals(userName) && this.password.equals(password)) {
            return true;  
        } else {
            return false;
        }
    }
public String returnLoginStatus() {
    if (this.userName.equals(userName) && this.password.equals(password)) {
        return "Welcome" + firstName + lastName + password + ", it is nice to see you again";
    }else {
        return "userName or password is incorrect, please try again";
    }
}
}    

