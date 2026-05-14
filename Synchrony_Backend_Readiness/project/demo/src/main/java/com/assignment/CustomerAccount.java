package com.assignment;


public class CustomerAccount {
    private String id;
    private String email;
    private String status;
    private String balance;

    public CustomerAccount(String id, String email, String status, String balance) {
        this.id = id;
        this.email = email;
        this.status = status;
        this.balance = balance;
    }
    public static void main(String[] args) {
        CustomerAccount account = new CustomerAccount("001", "john.doe@example.com", "Active", "5000.00");
        System.out.println("Account created!");
    }

}
