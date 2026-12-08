
package bankmanagement;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public abstract class UserAccount extends UserInformation implements Serializable{
    protected LoanManagement loanManagement;
    public ArrayList<String> feedBack=new ArrayList<>();
    private long userId;
    public boolean isSuspended = false;
    private LocalDate createdDate;
    private long accountNumber;
    private double balance;
    private String accountType;
    private String accountStatus ="Inactive";
    private static double totalBalance = 0;
    private int accountTypeNumber;
    private static final long serialVersionUID = 1L;
    private ArrayList<String> loginHistory;
    ArrayList<String> notification = new ArrayList<>();
    Security security = new Security();
    
    
    
    public static double getTotalBalance() {
        return totalBalance;
    }
    public int getAccountTypeNumber() {
        return accountTypeNumber;
    }
    public void setAccountTypeNumber(int accountTypeNumber) {
        this.accountTypeNumber = accountTypeNumber;
    }
    public static void setTotalBalance(double totalBalance) {
        UserAccount.totalBalance = totalBalance;
    }
    
    public String getPassword() {
        return security.getPassword();
    }

    public void setPassword(String password) {
        security.setPassword(password);
    }

    public int getPin() {
        return security.getPin();
    }

    public void setPin(int pin) {
        security.setPin(pin);
    }
    public String getName()
    {
        return super.getName();
    }
    public String getSecurityQuestion() {
        return security.getSecurityQuestion();
    }

    public void setSecurityQuestion(String securityQuestion) {
        security.setSecurityQuestion(securityQuestion);
    }

    public String getSecurityAnswer() {
        return security.getSecurityAnswer();
    }

    public void setSecurityAnswer(String securityAnswer) {
        security.setSecurityAnswer(securityAnswer);
    }
    
    public UserAccount(String password, int pin, String securityQuestion, String securityAnswer) {
      this.setPassword(password);
      this.setPin(pin);
      this.setSecurityQuestion(securityQuestion);
      this.setSecurityAnswer(securityAnswer);
    }
    public UserAccount(String name, String dateOfBirth, int age, String gender, String nationality, String city, String address, String phoneNumber, String email, long nationalIdNumber, String birthCertificateNumber,String password, int pin, String securityQuestion, String securityAnswer) {
       this(password, pin, securityQuestion, securityAnswer);
        super.setName(name);
       super.setDateOfBirth(dateOfBirth);
       super.setAge(age);
       super.setGender(gender);
       super.setNationality(nationality);
       super.setCity(city);
       super.setAddress(address);
       super.setPhoneNumber(phoneNumber);
       super.setEmail(email);
       super.setNationalIdNumber(nationalIdNumber);
       super.setBirthCertificateNumber(birthCertificateNumber);
       loginHistory = new ArrayList<>();
       createdDate = LocalDate.now();
    }
    public LocalDate getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }
    public ArrayList<String> getLoginHistory() {
        return loginHistory;
    }
    public void addLoginHistory(String loginHistory) {
        this.loginHistory.add(loginHistory);
    }
    public void setLoginHistory(ArrayList<String> loginHistory) {
        this.loginHistory = loginHistory;
    }
    public String userProfile() {
        return "Name: " + super.getName() + "\n" +
               "Date of Birth: " + super.getDateOfBirth() + "\n" +
               "Age: " + super.getAge() + "\n" +
               "Gender: " + super.getGender() + "\n" +
               "Nationality: " + super.getNationality() + "\n" +
               "City: " + super.getCity() + "\n" +
               "Address: " + super.getAddress() + "\n" +
               "Phone Number: " + super.getPhoneNumber() + "\n" +
               "Email: " + super.getEmail() + "\n" +
               "National ID Number: " + super.getNationalIdNumber() + "\n" +
               "Birth Certificate Number: " + super.getBirthCertificateNumber() + "\n";

    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }
    public long getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    public String getAccountStatus() {
        return accountStatus;
    }
    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract void transferMoney(Object o,double amount);
    public abstract List<String> getTransactionHistory();
    public abstract double calculateFutureBalance(int months);

    public abstract void payBills(int i, double amount, String accountNumber);
}
