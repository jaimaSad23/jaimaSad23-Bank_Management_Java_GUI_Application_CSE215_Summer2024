package bankmanagement;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class UserInterface {

    private static final String fileName = "users.dat";
    public static ArrayList<UserAccount> users = new ArrayList<>();
    private static UserAccount currentUser;
    private static int currentUserAccountType;
    private static final GuiInput sc = new GuiInput();

    static {
        loadUsers();
    }

    public static void saveUsers()
    {
        try(ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fileName)))
        {
            output.writeObject(users);
        }
        catch(IOException e)
        {
            System.out.println("Error while saving user : "+e.getMessage());
        }
    }


    public static void loadUsers()
    {
        File file = new File(fileName);
        if(file.exists())
        {
            try(ObjectInputStream input = new ObjectInputStream(new FileInputStream(fileName)))
            {
                users = (ArrayList<UserAccount>) input.readObject();

            }
            catch(IOException | ClassNotFoundException e)
            {
                System.out.println("Error while loading users: " + e.getMessage());
            }
        }
        else
        {
            System.out.println();
        }
    }


    public static UserAccount findUserAccount(long accountNumber)
    {
        for(UserAccount user : users)
        {
            if(user.getAccountNumber() == accountNumber)
            {
                return user;
            }
        }
        return null;
    }


    public static void deleteUser()
    {
        users.remove(currentUser);
    }

    private static void adminPanel() {
        while(true) {
            GuiIO.scope("Administration");
            int choice=GuiIO.menu("Admin Panel", "Login", "Server Time", "Back", "Exit");
            if(choice==1) { if(adminLogin()) { adminDashboard(); GuiIO.clear(); } }
            else if(choice==2) GuiIO.showMessageDialog(null,"Server Time : "+LocalDateTime.now(),"Server Time",JOptionPane.PLAIN_MESSAGE);
            else if(choice==3) return;
            else { saveUsers(); GuiIO.exit(); }
        }
    }
  
        
    
    private static void adminDashboard() {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mAdmin Dashboard\033[0m");
            System.out.println();
            System.out.println("1.Bank Summary");
            System.out.println("2.Handle Loan Request");
            System.out.println("3.View Users");
            System.out.println("4.Modify Users");
            System.out.println("5.Push Notification");
            System.out.println("6.Feedbacks");
            System.out.println("7.Check Login History");
            System.out.println("8.Logout");
            System.out.println("9.Exit");
            System.out.println();
            System.out.println("**********************************");
            System.out.print("Enter Choice : ");
            int choice = 0;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("\n\033[1m**Warning**\033[0m");
                System.out.println("An Integer is expected");
            }
            if(choice==8)
            {

                System.out.println("Logged Out Successfully");
                break;
            }
            try { switch (choice) {
                case 1:
                    bankSummary();
                    saveUsers();
                    break;
                case 2:
                    handleLoanRequest();
                    saveUsers();
                    break;
                case 3:
                    viewUsers();
                    saveUsers();
                    break;
                case 4:
                    modifyUsers();
                    saveUsers();
                    break;
                case 5:
                    pushNotifications();
                    saveUsers();
                    break;
                case 6:
                    feedBacks();
                    saveUsers();
                    break;
                case 7:
                    System.out.println("**********************************");
                    System.out.println("\033[1mLogin History\033[0m");
                    System.out.println();
                    Admin admin = Admin.getAdmin();
                    ArrayList<String> history = admin.getLoginHistory();
                    for (String part : history) {
                        System.out.println(part);
                    }
                    System.out.println();
                    saveUsers();
                    break;
                case 9:

                    saveUsers();
                    System.exit(0);
                    break;
                    default:
                    System.out.println("Please select a valid option!");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void feedBacks()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mFeedBack\033[0m");
            System.out.println();
            System.out.println("1.View FeedBacks (Specific User)");
            System.out.println("2.View FeedBacks (All Users)");
            System.out.println("3.Back");
            System.out.println("4.Exit");
            System.out.println();
            System.out.print("Enter Choice : ");
            int choice =0;
            try {
                choice=sc.nextInt();
            }
            catch (InputMismatchException e)
            {
                System.out.println("An Integer is Expexted");

            }
            if(choice==3)
                break;
            try { switch (choice)
            {
                case 1:
                    System.out.println("**********************************");
                    System.out.println("\033[1mView FeedBacks (Specific User)");
                    System.out.println();
                    System.out.println("Enter Account Number : ");
                    long acccountNumber=0;
                    try {
                        acccountNumber=sc.nextLong();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("A long Value Expected");

                    }
                    Admin admin = Admin.getAdmin();
                    admin.viewFeedback(acccountNumber);
                    System.out.println();
                    break;
                case 2:
                    System.out.println("**********************************");
                    System.out.println("\033[1mView FeedBacks (All Users)");
                    System.out.println();
                    Admin admin1 = Admin.getAdmin();
                    admin1.viewFeedbackALl();
                    System.out.println();
                    break;
                case 4:

                    System.exit(0);
                    break;
                default:
                    System.out.println("Please select a valid option!");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
   private static void pushNotifications() {
       while (true) {
            GuiIO.markMenu();
           System.out.println("**********************************");
           System.out.println("\033[1mPush Notification\033[0m");
           System.out.println();
           System.out.println("1.Push Notification to Specific User");
           System.out.println("2.Push Notification to ALl User");
           System.out.println("3.Back");
           System.out.println("4.Exit");
           System.out.println();
           System.out.print("Enter Choice : ");
           int choice = 0;
           try {
               choice=sc.nextInt();
           }
           catch (InputMismatchException e)
           {
               System.out.println("An Integer is Expexted");

           }
           if(choice==3)
               break;
           try { switch (choice) {
               case 1:
                   System.out.println("**********************************");
                   System.out.println("\033[1mPush Notification To Specific User\033[0m");
                   System.out.println();
                   System.out.println("Enter Account Number : ");
                   long accountNumber = 0;
                   try{
                       accountNumber=sc.nextLong();
                   }
                   catch (InputMismatchException e)
                   {
                       System.out.println("A long Value Expected");

                   }

                   System.out.println("Enter The Message : ");
                   String message = "";
                   message = sc.nextLine();
                   Admin admin = Admin.getAdmin();
                   admin.pushNotification(accountNumber,message);
                   System.out.println("\nPushed Notification Successfully");
                   break;
                   case 2:
                       System.out.println("**********************************");
                       System.out.println("\033[1mPush Notification To All\033[0m");
                       System.out.println();

                       System.out.println("Enter The Message : ");
                       String message2 = "";
                       message2 = sc.nextLine();
                       Admin admin2 = Admin.getAdmin();
                       admin2.pushNotificationToAll(message2);
                       System.out.println("\nPushed Notification Successfully");
                       break;
               case 4:

                   System.exit(0);
                   break;
               default:
                   System.out.println("Please select a valid option!");
           } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }

       }
   }
    private static void modifyUsers()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mModify Users\033[0m");
            System.out.println();
            System.out.println("1.Add Balance to User");
            System.out.println("2.Deduct Balance From User");
            System.out.println("3.Suspend User");
            System.out.println("4.Remove Suspension");
            System.out.println("5.Delete User");
            System.out.println("6.Back");
            System.out.println("7.Exit");
            System.out.println();
            System.out.println("Enter Choice : ");
            int choice = 0;
            try {
                choice=sc.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.println("An Integer Expected");
            }
            if(choice==6)
                break;
            try { switch (choice) {
                case 1:
                    System.out.println("**********************************");
                    System.out.println("\033[1mAdd Balance\033[0m");
                    System.out.println();
                    System.out.print("Enter Account Number : ");
                    long accountNumber = 0;
                    try {
                        accountNumber = sc.nextLong();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("Long Value Expected ");

                    }
                    System.out.print("Enter Amount : ");
                    double amount =0;
                    try{
                        amount=sc.nextDouble();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("Double Value Expected");

                    }
                    Admin admin = Admin.getAdmin();
                    admin.addMoney(accountNumber,amount);
                    break;
            case 2:
                System.out.println("**********************************");
                System.out.println("\033[1mDeduct Balance\033[0m");
                System.out.println();
                System.out.print("Enter Account Number : ");
                long accountNumber2 = 0;
                try {
                    accountNumber2 = sc.nextLong();
                }
                catch (InputMismatchException e)
                {
                    System.out.println("Long Value Expected ");

                }
                System.out.print("Enter Amount : ");
                double amount2 =0;
                try{
                    amount2=sc.nextDouble();
                }
                catch (InputMismatchException e)
                {
                    System.out.println("Double Value Expected");

                }
                Admin admin2 = Admin.getAdmin();
                admin2.deductMoney(accountNumber2,amount2);
                break;
                case 3:
                    System.out.println("**********************************");
                    System.out.println("\033[1mSuspend Account\033[0m");
                    System.out.println();
                    System.out.print("Enter Account Number : ");
                    long accountNumber3 = 0;
                    try {
                        accountNumber3 = sc.nextLong();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("Long Value Expected ");

                    }
                    Admin admin3 = Admin.getAdmin();
                    admin3.suspendAccount(accountNumber3);
                    break;
                    case 4:
                        System.out.println("**********************************");
                        System.out.println("\033[1mResume Account\033[0m");
                        System.out.println();
                        System.out.print("Enter Account Number : ");
                        long accountNumber4 = 0;
                        try {
                            accountNumber4 = sc.nextLong();
                        }
                        catch (InputMismatchException e)
                        {
                            System.out.println("Long Value Expected ");

                        }
                        Admin admin4 = Admin.getAdmin();
                        admin4.resumeAccount(accountNumber4);
                        break;
                        case 5:
                            System.out.println("**********************************");
                            System.out.println("\033[1mDelete Account\033[0m");
                            System.out.println();
                            System.out.print("Enter Account Number : ");
                            long accountNumber5 = 0;
                            try {
                                accountNumber5 = sc.nextLong();
                            }
                            catch (InputMismatchException e)
                            {
                                System.out.println("Long Value Expected ");

                            }
                            Admin admin5 = Admin.getAdmin();
                            admin5.deleteAccount(accountNumber5);
                            break;
                case 7:

                    System.exit(0);
                    break;
                default:
                    System.out.println("Please select a valid option!");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void viewUsers()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mView Users\033[0m");
            System.out.println();
            System.out.println("1.View All Users (Name + account Number)");
            System.out.println("2.View User Profile(Specific Account)");
            System.out.println("3.View User Assets(Specific Account)");
            System.out.println("4.Back");
            System.out.println("5.Exit");
            System.out.println();
            System.out.print("Enter choice :");
            int choice = 0;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("\n\033[1m**Warning**\033[0m");
                System.out.println("An Integer is expected");

            }
            if(choice==4)
            {
                break;
            }
            try { switch (choice) {
                case 1:
                    System.out.println("**********************************");
                    System.out.println("\033[1mView All Users\033[0m");
                    System.out.println();
                    Admin admin = Admin.getAdmin();
                    admin.viewAllUsers();
                    System.out.println();
                    break;
                case 2:
                    System.out.println("**********************************");
                    System.out.println("\033[1mView User\033[0m");
                    System.out.println();
                    System.out.println("Enter Account Number : ");
                    long accountNumber = 0;
                    try {
                        accountNumber = sc.nextLong();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("A Long number is expected");

                    }
                    Admin account = Admin.getAdmin();
                    account.viewUserDetails(accountNumber);
                    System.out.println();
                    break;
                case 3:
                    System.out.println("**********************************");
                    System.out.println("\033[1mView Asset\033[0m");
                    System.out.println();
                    System.out.println("Enter Account Number : ");
                    long accountNumber2 =0;
                    try {
                        accountNumber2 = sc.nextLong();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("A Long number is expected");

                    }
                    Admin account2 = Admin.getAdmin();
                    account2.viewAccountAsset(accountNumber2);
                    System.out.println();
                    break;
                case 5:

                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice");

            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void handleLoanRequest() {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mHandle Loan Request\033[0m");
            System.out.println();
            System.out.println("1.Handle Specific Loan Request");
            System.out.println("2.Handle All Loan Requests (One by One)");
            System.out.println("3.Loan Handling History");
            System.out.println("4.back");
            System.out.println("5.Exit");
            System.out.println();
            System.out.println("**********************************");
            int choice = 0;
            System.out.print("Enter Choice :");
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("\n\033[1m**Warning**\033[0m");
                System.out.println("An Integer is expected");
            }
            if (choice == 4) {
                break;
            }
            try { switch (choice) {
                case 1:
                    handleSpecificLoanRequest();
                    break;
                 case 2:
                     handleAllLoanRequests();
                     break;
                case 3:
                    handleLoanHistory();
                    break;
                case 5:

                    System.exit(0);
                    break;
                    default:
                    System.out.println("Please select a valid option!");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void handleAllLoanRequests() {
        System.out.println("**********************************");
        System.out.println("\033[1mHandle All Loan Requests\033[0m");
        System.out.println();
        for (UserAccount user : users)
        {
            if(user instanceof CurrentAccount )
            {
                CurrentAccount currentAccount = (CurrentAccount) user;
                if(currentAccount.isLoanRequested==true)
                {
                    Admin admin = Admin.getAdmin();
                    admin.handleLoanRequest(currentAccount.getAccountNumber());
                    saveUsers();
                }
            }
            if(user instanceof StudentAccount)
            {
                StudentAccount studentAccount = (StudentAccount) user;
                if(studentAccount.isLoanRequested==true)
                {
                    Admin admin = Admin.getAdmin();
                    admin.handleLoanRequest(studentAccount.getAccountNumber());
                    saveUsers();
                }
            }
            if(user instanceof SavingAccount)
            {
                SavingAccount savingAccount = (SavingAccount) user;
                if(savingAccount.isLoanRequested==true)
                {
                    Admin admin = Admin.getAdmin();
                    admin.handleLoanRequest(savingAccount.getAccountNumber());
                    saveUsers();
                }
            }
        }
    }
    private static void handleLoanHistory() {
        System.out.println("**********************************");
        System.out.println("\033[1mLoan Handling History\033[0m");
        System.out.println();
        ArrayList<String> history = Admin.getLoanHandlingHistory();
        if (history.size() == 0) {
            System.out.println("No History Found");
        }
        for (String s : history) {
            System.out.println(s);
        }
        System.out.println();
    }
    private static void handleSpecificLoanRequest() {
        System.out.println("**********************************");
        System.out.println("\033[1mHandle Specific Loan Request\033[0m");
        System.out.println();
        System.out.println("Enter Account Number : ");
        long accountNumber = 0;
        try {
            accountNumber = sc.nextLong();
        } catch (InputMismatchException e) {
            System.out.println("\n\033[1m**Warning**\033[0m");
            System.out.println("An Integer is expected");
        }
        if (findUserAccount(accountNumber) == null) {
            System.out.println("Account Not Found");
            return;
        }
        Admin admin = Admin.getAdmin();
        admin.handleLoanRequest(accountNumber);
        saveUsers();
    }
    private static void bankSummary()
    {   GuiIO.showMessageDialog(null, "\t \033Bank Summary\033 \t \n\n \033Overall\033\n"
            + "Total Users : "+Admin.totalUsers()+ "\n Total Balance : "+Admin.totalBalance()+ 
            "\n Total Transactions : "+Admin.totalTransactionsNumber()+
            "\n Total Deposited : "+Admin.totalDeposited()+ 
            "\n Total Withdrawn : "+Admin.totalWithdrawn()+
            "\n Total Transferred : "+Admin.totalTransferred()+
            "\n Total Bill Paid : "+Admin.totalBillPaid()+
            "\n **********************************"+
            "\n\n \033Current Account \033"+
            "\nTotal Users : "+Admin.currentAccountUsers()+
            "\nTotal Balance : "+Admin.currentAccountBalance()+
            "\nTotal Transactions : "+Admin.currentAccountTransactionCount()+
            "\n **********************************"+
            "\n\n \033Saving Account \033"+
            "\nTotal Users : "+Admin.savingAccountUsers()+
            "\nTotal Balance : "+Admin.savingAccountBalance()+
            "\nTotal Transactions : "+Admin.savingAccountTransactionCount()+
            "\n **********************************"+
            "\n\n \033Student Account\033"+
            "\nTotal Users : "+Admin.studentAccountUsers()+
            "\nTotal Balance : "+Admin.studentAccountBalance()+
            "\nTotal Transactions : "+Admin.studentAccountTransactionCount()+
            "\n\nServer Time : "+LocalDateTime.now()+
            "\n\n","Bank Summary", JOptionPane.PLAIN_MESSAGE);
        
    }

    private static boolean adminLogin() {
        Login.Credentials credentials=Login.prompt(true);
        if(credentials==null) return false;
        if(Admin.loginAccess(credentials.accountNumber,credentials.password)) {
            GuiIO.showMessageDialog(null,"Logged In Successfully!","Success",JOptionPane.INFORMATION_MESSAGE);
            return true;
        }
        GuiIO.showMessageDialog(null,"Logged In Failed!","Error",JOptionPane.ERROR_MESSAGE);
        return false;
    }

    /* CENTRAL MENU */

    public static void centerMenu() {
        while (true) {
            GuiIO.scope("Banking workspace");
            int choice=GuiIO.menu("Welcome to NS Bank", "Admin Panel", "User Panel", "Exit");
            if(choice==1) { adminPanel(); saveUsers(); }
            else if(choice==2) MainMenu();
            else { saveUsers(); GuiIO.exit(); }
            GuiIO.clear();
        }
    }

    public static void forgetPassword()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mForget Password\033[0m");
        System.out.println();
        System.out.println("Enter Account Number ");
        long accountNumber = sc.nextLong();

        if(findUserAccount(accountNumber) != null)
        {
            System.out.println("Your Security Qs : ");
            System.out.println(findUserAccount(accountNumber).getSecurityQuestion());
            System.out.println("Enter Security Answer : ");
            String securityQuestion = sc.nextLine();
            if(securityQuestion.equals( findUserAccount(accountNumber).getSecurityAnswer()))
            {
                System.out.println("Enter New Password : ");
                String newPassword;
                newPassword = sc.nextLine();
                findUserAccount(accountNumber).setPassword(newPassword);
                System.out.println("Password Changed Successfully");
                saveUsers();

            }
            else
            {
                System.out.println("Wrong Answer Given");
                System.out.println("Password Cannot Be Chaged");
            }
        }
        else {
            System.out.println("Invalid Account Number");
        }
    }

    public static void changePassword()
    {
        if(currentUser != null) {
            System.out.println("**********************************");
            System.out.println("\033[1mChange Password\033[0m");
            System.out.println();
            System.out.println("Enter Old Password : ");
            String oldPassword = sc.nextLine();
            if (currentUser.getPassword().equals(oldPassword)) {
                System.out.println("Enter New Password : ");
                String newPassword = sc.nextLine();
                currentUser.setPassword(newPassword);
                System.out.println("Password Changed Successfully");
                saveUsers();
            }
            else
            {
                System.out.println("Password does not match");
            }
        }
        else {
            System.out.println("Account Not found");
        }
    }
    public static void changePin()
    {
        if(currentUser != null) {
            
            
            String password = GuiIO.showInputDialog(null, "Enter Password : ");
            
              if(password== null)
                {
                    GuiIO.showMessageDialog(null, "Operation Cancelled!");
                }
               
    
            if (currentUser.getPassword().equals(password)) {
               
                int newPin = Integer.parseInt(GuiIO.showInputDialog(null, "Enter New Pin : "));
                currentUser.setPin(newPin);
                System.out.println("Pin Changed Successfully");
                 GuiIO.showMessageDialog(null,"Pin Changed Successfully!" , "Success" , JOptionPane.INFORMATION_MESSAGE);
                
                saveUsers();
            }
            else
            {
                
                GuiIO.showMessageDialog(null,"Password does not match!" , "Error" , JOptionPane.ERROR_MESSAGE);
            }
        }
        else {
            
            GuiIO.showMessageDialog(null,"Account Not found!" , "Error" , JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void changeSecurityQs()
    {
        if(currentUser != null) {
            System.out.println("**************************");
            System.out.println("\033[1mChange Security Qs\033[0m");
            System.out.println();
            System.out.print("Enter Password : ");
            String password = sc.nextLine();
            if (currentUser.getPassword().equals(password)) {
                System.out.print("Enter New Security Qs : ");
                String newSecurityQs = sc.nextLine();
                currentUser.setSecurityQuestion(newSecurityQs);
                System.out.print("Enter New Security Answer : ");
                String newSecurityAnswer = sc.nextLine();
                currentUser.setSecurityAnswer(newSecurityAnswer);
                System.out.println("Security Question Changed Successfully");
                saveUsers();
            }
            else
            {
                System.out.println("Password does not match");
            }
        }
        else {
            System.out.println("Account Not found");
        }
    }

    private static void createAccount() {
        Register.Details d=Register.prompt();
        if(d==null) { System.out.println("Account creation cancelled"); return; }
        UserAccount account;
        if(d.accountType==1) account=new SavingAccount(d.name,d.dateOfBirth,d.age,d.gender,d.nationality,d.city,d.address,d.phoneNumber,d.email,d.nationalIdNumber,d.birthCertificateNumber,d.password,d.pin,d.securityQuestion,d.securityAnswer);
        else if(d.accountType==2) account=new CurrentAccount(d.name,d.dateOfBirth,d.age,d.gender,d.nationality,d.city,d.address,d.phoneNumber,d.email,d.nationalIdNumber,d.birthCertificateNumber,d.password,d.pin,d.securityQuestion,d.securityAnswer);
        else if(d.accountType==3) account=new StudentAccount(d.name,d.dateOfBirth,d.age,d.gender,d.nationality,d.city,d.address,d.phoneNumber,d.email,d.nationalIdNumber,d.birthCertificateNumber,d.password,d.pin,d.securityQuestion,d.securityAnswer);
        else { System.out.println("Invalid Account Type"); return; }
        users.add(account);
        saveUsers();
        GuiIO.showMessageDialog(null,"Account created successfully\n\nYour Account Number : "+account.getAccountNumber()+"\nYour Password : "+account.getPassword(),"Account created",JOptionPane.INFORMATION_MESSAGE);
    }

    private static void BankTransaction()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1m\nBankTransaction\033[0m");
            System.out.println();
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Transfer");
            System.out.println("4.Go Back");
            System.out.println("5.Exit");
            System.out.println();
            System.out.println("**********************************");
            int choice = 0;
            System.out.print("Enter Choice : ");
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");

                break;
            }
            if(choice == 4)
                break;
            try { switch (choice)
            {
                case 1:
                    Deposit();
                    break;
                case 2:
                    Withdraw();
                    break;
                    case 3:
                    TransferMoney();
                    break;
                    case 5:

                     System.exit(0);
                    default:
                        System.out.println("Invalid Choice");
                        break;

            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void balanceAndTransactionsSummary()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1m\nBalance & Transactions Summary \033[0m");
            System.out.println("1.Account Balance");
            System.out.println("2.Transaction Summary");
            System.out.println("3.Tansaction History");
            System.out.println("4.Back");
            System.out.println("5.Exit");
            System.out.println();
            System.out.println("**********************************");
            int choice = 0;
            System.out.print("Enter Choice : ");
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("An Input Mismatch Occurred");
            }
            if(choice == 4)
                break;
            try { switch (choice)
            {
                case 1:
                    CheckBalance();
                    break;
                    case 2:
                    transactionSummary();
                    break;
                case 3:
                    CheckTransactionHistory();
                    break;
                    case 5:

                        System.exit(0);
                        break;
                        default:
                        System.out.println("Invalid Choice");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void transactionSummary()
    {
        System.out.println("**********************************");
        System.out.println("\033[1m\nTransaction Summary\033[0m");
        System.out.println();
        if(currentUserAccountType==1)
        {
            SavingAccount savingAccount = (SavingAccount) currentUser;
            System.out.println("Number of Transaction : "+(savingAccount.getTotalDepositedNumber()+savingAccount.getTotalWithdrawnNumber()+savingAccount.getTotalTransferredNumber()+savingAccount.getTotalRecievedMoneyNumber()+savingAccount.getTotalBillPaidNumber()));
            System.out.println("Total Transaction : "+(savingAccount.getTotalDeposited()+savingAccount.getTotalWithdrawn()+savingAccount.getTotalTransferred()+savingAccount.getTotalRecievedMoney()+savingAccount.getTotalBillPaid()));
            System.out.println("Number of Deposit : "+savingAccount.getTotalDepositedNumber());
            System.out.println("Total Deposited : "+savingAccount.getTotalDeposited());
            System.out.println("Number of Withdrawn : "+savingAccount.getTotalWithdrawnNumber());
            System.out.println("Total Withdrawn : "+savingAccount.getTotalWithdrawn());
            System.out.println("Number of Transfer : "+savingAccount.getTotalTransferredNumber());
            System.out.println("Total Transferred "+savingAccount.getTotalTransferred());
            System.out.println("Number of Time Money Recieved : "+savingAccount.getTotalRecievedMoneyNumber());
            System.out.println("Total Money Recieved : "+savingAccount.getTotalRecievedMoney());
            System.out.println("Number of Bills Paid : "+savingAccount.getTotalBillPaidNumber());
            System.out.println("Total Bills Paid : "+savingAccount.getTotalBillPaid());

            System.out.println();
            System.out.println("Server Time : "+ LocalDateTime.now());
        }
        else if(currentUserAccountType==2)
        {
            CurrentAccount currentAccount = (CurrentAccount) currentUser;
            System.out.println("Number of Transaction : "+(currentAccount.getTotalDepositedNumber()+currentAccount.getTotalWithdrawnNumber()+currentAccount.getTotalTransferredNumber()+currentAccount.getTotalRecievedMoneyNumber()+currentAccount.getTotalBillPaidNumber()));
            System.out.println("Total Transaction : "+(currentAccount.getTotalDeposited()+currentAccount.getTotalWithdrawn()+currentAccount.getTotalTransferred()+currentAccount.getTotalRecievedMoney()+currentAccount.getTotalBillPaid()));
            System.out.println("Number of Deposit : "+currentAccount.getTotalDepositedNumber());
            System.out.println("Total Deposited : "+currentAccount.getTotalDeposited());
            System.out.println("Number of Withdrawn : "+currentAccount.getTotalWithdrawnNumber());
            System.out.println("Total Withdrawn : "+currentAccount.getTotalWithdrawn());
            System.out.println("Number of Transfer : "+currentAccount.getTotalTransferredNumber());
            System.out.println("Total Transferred "+currentAccount.getTotalTransferred());
            System.out.println("Number of Time Money Recieved : "+currentAccount.getTotalRecievedMoneyNumber());
            System.out.println("Total Money Recieved : "+currentAccount.getTotalRecievedMoney());
            System.out.println("Number of Bills Paid : "+currentAccount.getTotalBillPaidNumber());
            System.out.println("Total Bills Paid : "+currentAccount.getTotalBillPaid());
            System.out.println();
            System.out.println("Server Time : "+ LocalDateTime.now());


        }
        else if(currentUserAccountType==3)
        {
            StudentAccount studentAccount = (StudentAccount) currentUser;
            System.out.println("Number of Transaction : "+(studentAccount.getTotalDepositedNumber()+studentAccount.getTotalWithdrawnNumber()+studentAccount.getTotalTransferredNumber()+studentAccount.getTotalRecievedMoneyNumber()+studentAccount.getTotalBillPaidNumber()));
            System.out.println("Total Transaction : "+(studentAccount.getTotalDeposited()+studentAccount.getTotalWithdrawn()+studentAccount.getTotalTransferred()+studentAccount.getTotalRecievedMoney()+studentAccount.getTotalBillPaid()));
            System.out.println("Number of Deposit : "+studentAccount.getTotalDepositedNumber());
            System.out.println("Total Deposited : "+studentAccount.getTotalDeposited());
            System.out.println("Number of Withdrawn : "+studentAccount.getTotalWithdrawnNumber());
            System.out.println("Total Withdrawn : "+studentAccount.getTotalWithdrawn());
            System.out.println("Number of Transfer : "+studentAccount.getTotalTransferredNumber());
            System.out.println("Total Transferred "+studentAccount.getTotalTransferred());
            System.out.println("Number of Time Money Recieved : "+studentAccount.getTotalRecievedMoneyNumber());
            System.out.println("Total Money Recieved : "+studentAccount.getTotalRecievedMoney());
            System.out.println("Number of Bills Paid : "+studentAccount.getTotalBillPaidNumber());
            System.out.println("Total Bills Paid : "+studentAccount.getTotalBillPaid());
            System.out.println();
            System.out.println("Server Time : "+ LocalDateTime.now());

        }
        else
        {
            System.out.println("Invalid Account Type");
        }
    }
    private static void profileAndSecurity()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1m\nProfile And Security\033[0m");
            System.out.println();
            System.out.println("1.User Profile Summary");
            System.out.println("2.Security");
            System.out.println("3.Go Back");
            System.out.println("4.Exit");
            System.out.println();
            System.out.println("**********************************");
            int choice = 0;
            System.out.print("Enter Choice : ");
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");
            }
            if(choice == 3)
                break;
            try { switch (choice)
            {
                case 1:
                    userProfileSummary();
                    break;
                case 2:
                    security();
                    break;
                case 4:

                default:
                    System.out.println("Invalid Choice");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }

        }
    }
    private static void security()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1m\nSecurity\033[0m");
            System.out.println();
            System.out.println("1.Login History");
            System.out.println("2.Change Pin");
            System.out.println("3.Change Password");
            System.out.println("4.Change Security Question");
            System.out.println("5.Go Back");
            System.out.println("6.Exit");
            System.out.println();
            System.out.println("**********************************");
            int choice = 0;
            System.out.print("Enter Choice : ");
            try {
                choice = sc.nextInt();

            } catch (InputMismatchException e) {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");
            }
            if (choice == 5)
                break;
            try { switch (choice)
            {
                case 1:
                    System.out.println("**********************************");
                    System.out.println("\033[1mLogin History\033[0m");
                    System.out.println();
                    ArrayList<String> loginHistory = currentUser.getLoginHistory();
                    for (String login : loginHistory) {
                        System.out.println(login);
                    }
                    break;
                case 2:
                    changePin();
                    break;
                case 3:
                    changePassword();
                    break;
                case 4:
                    changeSecurityQs();
                    break;
                case 6:

                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }

    }
    private static void userProfileSummary()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1m\nUser Profile Summary\033[0m");
            System.out.println();
            System.out.println("1.Personal Information");
            System.out.println("2.Account Details");
            System.out.println("3.Daily Usage Limits");
            System.out.println("4.Go Back");
            System.out.println("5.Exit");
            System.out.println();
            System.out.println("**********************************");
            int choice = 0;
            System.out.print("Enter Choice : ");
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");
            }
            if(choice==4)
                break;
            try { switch (choice)
            {
                case 1:
                    System.out.println("**********************************");
                    System.out.println("\033[1mPersonal Information\033[0m");
                    System.out.println();
                    System.out.println(currentUser.userProfile());
                    break;
                case 2:
                    accountDetails();
                    break;
                case 3:
                    DailyUsageLimits();
                    break;
                case 5:

                    System.exit(0);
                    break;
                    default:
                        System.out.println("Invalid Choice");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void DailyUsageLimits() {
        System.out.println("**********************************");
        System.out.println("\033[1m\nDaily Usage Limits\033[0m");
        System.out.println();
        if (currentUserAccountType == 1) {
            SavingAccount savingAccount = (SavingAccount) currentUser;
            System.out.println("Account Type : " + currentUser.getAccountType());
            System.out.println();
            System.out.println("Daily Max Transaction Count : " + SavingAccount.getMaxTransactionPerDay());
            System.out.println("Today's Transaction Count : " + savingAccount.getCurrentDayTransactionCount());
            System.out.println();
            System.out.println("Daily Max Transaction Amount : " + SavingAccount.getMaxTransactionsAmountPerDay());
            System.out.println("Today's Transaction Amount : " + savingAccount.getCurrentDayTransactionAmount());
            System.out.println();
            System.out.println("Server Time : " + LocalDateTime.now());
        } else if (currentUserAccountType == 2) {
            CurrentAccount currentAccount = (CurrentAccount) currentUser;
            System.out.println("Account Type : " + currentUser.getAccountType());
            System.out.println();
            System.out.println("There is No Limitation of Daily Transaction ");
            System.out.println();
            System.out.println("Server Time : " + LocalDateTime.now());
        } else if (currentUserAccountType == 3) {
            StudentAccount studentAccount = (StudentAccount) currentUser;
            System.out.println("Account Type : " + currentUser.getAccountType());
            System.out.println();
            System.out.println("Daily Max Transaction Count : " + StudentAccount.getMaxTransactionPerDay());
            System.out.println("Today's Transaction Count : " + studentAccount.getCurrentDayTransactionCount());
            System.out.println();
            System.out.println("Daily Max Transaction Amount : " + StudentAccount.getMaxTransactionsAmountPerDay());
            System.out.println("Today's Transaction Amount : " + studentAccount.getCurrentDayTransactionAmount());
            System.out.println();
            System.out.println("Server Time : " + LocalDateTime.now());
        } else {
            System.out.println("Invalid Account Type");
        }
    }
    private static void accountDetails()
    {
        System.out.println("**********************************");
        System.out.println("\033[1m\nAccount Details\033[0m");
        System.out.println();
        System.out.println("User Name : "+currentUser.getName());
        System.out.println("Account Number : "+currentUser.getAccountNumber());
        System.out.println("User Id : "+currentUser.getUserId());
        System.out.println("Account Type : "+currentUser.getAccountType());
        System.out.println("Account Type (Number) : "+currentUser.getAccountTypeNumber());
        System.out.println("Account Creation Date : "+currentUser.getCreatedDate());
        System.out.println("Account Status : "+currentUser.getAccountStatus());
    }
    private static void interestOverview()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1m\nInterest Overview\033[0m");
            System.out.println();
            System.out.println("1.Interest Info");
            System.out.println("2.Interest History");
            System.out.println("3.Interest Tracker");
            System.out.println("4.Go Back");
            System.out.println("5.Exit");
            System.out.println();
            int choice = 0;
            System.out.print("Enter Choice : ");
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");
            }
            if (choice == 4)
                break;
            try { switch (choice) {
                case 1:
                    interestInfo();
                    break;
                case 2:
                    System.out.println("**********************************");
                    System.out.println("\033[1mInterest History\033[0m");
                    System.out.println();
                    if (currentUserAccountType == 1) {
                        SavingAccount savingAccount = (SavingAccount) currentUser;
                        ArrayList<String> interestHistory = savingAccount.getInterestHistory();
                        if(interestHistory.size()==0)
                            System.out.println("There is Interest History as of now\n");
                        for (String interest : interestHistory) {
                            System.out.println(interest);
                        }
                    }
                    else if (currentUserAccountType == 2) {
                        System.out.println("Current Account does not contain Interest");
                    }
                    else if (currentUserAccountType == 3) {

                        StudentAccount studentAccount = (StudentAccount) currentUser;
                        ArrayList<String> interestHistory = studentAccount.getInterestHistory();
                        if(interestHistory.size()==0)
                            System.out.println("There is Interest History as of now");
                        for (String interest : interestHistory) {
                            System.out.println(interest);
                        }
                    }
                    else {
                        System.out.println("Invalid Account Type");
                    }
                    break;
                case 3:
                    System.out.println("**********************************");
                    System.out.println("\033[1mInterest Tracker\033[0m");
                    System.out.println();
                    calculateFutureBalance();
                    break;
                case 5:

                    System.exit(0);
                    break;
                    default:
                        System.out.println("Invalid Choice");

            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void interestInfo()
    {
        System.out.println("**********************************");
        System.out.println("\033[1m\nInterest Info\033[0m");
        System.out.println();
        if(currentUserAccountType==1) {
            SavingAccount savingAccount = (SavingAccount) currentUser;
            System.out.println("Account Type : " + currentUser.getAccountType());
            System.out.println("Interest rate : "+savingAccount.getInterestRate()*100+"% per month");
            System.out.println();
            System.out.println("Account Number : " + currentUser.getAccountNumber());
            System.out.println("Total Interest Recieved : "+savingAccount.getTotalInterest());
            System.out.println("Number of Time Interest Recieved : "+savingAccount.getTotalInterestNumber());
            System.out.println();
            System.out.println("Server Time : " + LocalDateTime.now());
        }
        else if(currentUserAccountType==2) {
            System.out.println("Account Type : " + currentUser.getAccountType());
            System.out.println("Interest rate : 0.00");
            System.out.println();
            System.out.println("\033[1mCurrent Account Does Not Contain Interest\033[0m");
            System.out.println();
            System.out.println("Server Time : " + LocalDateTime.now());
        }
        else if(currentUserAccountType==3) {
            StudentAccount studentAccount = (StudentAccount) currentUser;
            System.out.println("Account Type : " + currentUser.getAccountType());
            System.out.println("Interest rate : "+studentAccount.getInterestRate()*100+"% per month");
            System.out.println();
            System.out.println("Account Number : " + currentUser.getAccountNumber());
            System.out.println("Total Interest Recieved : "+studentAccount.getTotalInterest());
            System.out.println("Number of Time Interest Recieved : "+studentAccount.getTotalInterestNumber());
            System.out.println();
            System.out.println("Server Time : " + LocalDateTime.now());

        }
        else
        {
            System.out.println("Invalid Account Type");
        }
    }
    private static void userAccountMenu()
    {
        GuiIO.scope("Customer banking");
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1m\nUser Dashboard\033[0m");
            System.out.println();
            System.out.println("1.Profile And Security");
            System.out.println("2.Bank Transaction");
            System.out.println("3.Balance & Transactions Summary");
            System.out.println("4.Interest Overview");
            System.out.println("5.Bills & Payments");
            System.out.println("6.Loan Management");
            System.out.println("7.Fixed deposit management");
            System.out.println("8.Notifications");
            System.out.println("9.Feedback");
            System.out.println("10.Delete Account");
            System.out.println("11.Log Out");
            System.out.println("12.Exit");
            System.out.println();
            System.out.println("**********************************");
            int choice = 0;
            boolean loggedIn = true;
            System.out.print("Enter Choice : ");
            try{
                choice = sc.nextInt();
            }
            catch (InputMismatchException e)
            {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");

            }
            if(choice==10)
            {
                    System.out.println("\033[1mDelete Account\033[0m");
                    System.out.println();
                    try {
                        if(securityMenu()) {
                            deleteUser();
                            saveUsers();
                            GuiIO.showMessageDialog(null,"Account Deleted Successfully","Account deleted",JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            GuiIO.showMessageDialog(null,"Pin Is Incorrect","Incorrect PIN",JOptionPane.ERROR_MESSAGE);
                        }
                        saveUsers();
                        break;
                    } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); continue; }
            }
            try { switch (choice) {
                case 1:
                    profileAndSecurity();
                    break;
                case 2:
                    BankTransaction();
                    break;
                case 3:
                    balanceAndTransactionsSummary();
                    break;
                case 4:
                    interestOverview();
                    break;
                case 5:
                    billingAndPayments();
                    break;
                case 6:
                    loanManagement();
                    break;
                case 7:
                    fixedDepositManagement();
                    break;
                case 8:
                    System.out.println("**********************************");
                    System.out.println("\033[1mNotifications\033[0m");
                    System.out.println();
                    ArrayList<String> notifications = currentUser.notification;
                    if(notifications.size()==0)
                    {
                        System.out.println("No Notifications To Show");
                    }
                    for (String notification : notifications) {
                        System.out.println(notification);
                    }
                    System.out.println();
                    saveUsers();
                    break;
                case 9:
                    System.out.println("**********************************");
                    System.out.println("\033[1mFeedBack\033[0m");
                    System.out.println();
                    System.out.println("Write a feedback :");

                    String feedback = sc.nextLine();
                    currentUser.feedBack.add(feedback+"\nAccount Number :"+currentUser.getAccountNumber()+"\nTime : "+LocalDateTime.now());
                    System.out.println("\n Your Feedback Submitted Successfully");
                    saveUsers();
                    break;
                case 11:

                    System.out.println("Logged Out Successfully");
                    currentUser = null;
                    loggedIn = false;
                    break;

                case 12:

                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
            if(loggedIn == false)
                break;
        }
    }
    private static void MainMenu()
    {
        GuiIO.scope("Customer access");
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mCustomer Access\033[0m");
            System.out.println();
            System.out.println("1.Log In");
            System.out.println("2.Create Account");
            System.out.println("3.Forget Password");
            System.out.println("4.Go Back <-");
            System.out.println("5.Exit");
            System.out.println();
            System.out.println("**********************************");
            int choice = 0;
            try {
                System.out.print("Enter Choice : ");
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("\n\033[1m**Warning**\033[0m");
                System.out.println("An Integer is expected");

            }
            if(choice==4)
            {
                break;
            }
            try { switch (choice) {
                case 1:
                    while (true){
                        
                    currentUser = null;
                    currentUserAccountType = 0;
                    Login.Credentials credentials = Login.prompt(false);
                    if(credentials == null) break;
                    long accountNumber=credentials.accountNumber;
                    String password=credentials.password;
                    if (findUserAccount(accountNumber) != null) {
                        currentUser = findUserAccount(accountNumber);
                        if(currentUser.isSuspended)
                        {
                            
                             GuiIO.showMessageDialog(null,"Account Suspended!", "Suspended" , JOptionPane.ERROR_MESSAGE);
                            break;
                        }
                        if (currentUser.getPassword().equals(password)) {
                            if (currentUser instanceof StudentAccount) {
                                currentUserAccountType = 3;
                            } else if (currentUser instanceof CurrentAccount) {
                                currentUserAccountType = 2;
                            } else if (currentUser instanceof SavingAccount) {
                                currentUserAccountType = 1;
                            }
                           
                            String timestamp = LocalDateTime.now().toString();
                            GuiIO.showMessageDialog(null,"Logged In Successfully!" , "Success" , JOptionPane.INFORMATION_MESSAGE);
                            currentUser.addLoginHistory("Logged In Successfully at " + timestamp);

                            try {
                                userAccountMenu();
                            } finally {
                                saveUsers();
                                currentUser = null;
                                currentUserAccountType = 0;
                                GuiIO.clear();
                                GuiIO.scope("Customer access");
                            }
                        } else
                            
                        GuiIO.showMessageDialog(null,"Invalid Password or Account Number!", "Error" , JOptionPane.ERROR_MESSAGE);
                        break;
                    } else {
                        GuiIO.showMessageDialog(null,"Invalid Password or Account Number!", "Error" , JOptionPane.ERROR_MESSAGE);
           
                        break;
                    }
                    }
                    currentUser = null;
                    currentUserAccountType = 0;
                   break;
                case 2:
                    createAccount();
                    break;
                case 3:
                    forgetPassword();
                    saveUsers();
                    break;
                case 5:

                    System.exit(0);
                default:
                    System.out.println("Please select a valid option!");

            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
   private static void calculateFutureBalance()
    {  
        
       int months = Integer.parseInt(GuiIO.showInputDialog(null, "Enter number of months: "));
        currentUser.calculateFutureBalance(months);
    }

    private static boolean securityMenu()
    {
        
        int pin = Integer.parseInt(GuiIO.showInputDialog(null, "Enter Pin:: "));
        
        if(pin == currentUser.getPin())
        {
            return true;
        }
        else
            return false;

    }


   private static void Deposit()
{
    
    if (currentUser != null) {
        if(currentUser instanceof StudentAccount) {
            double amount = Double.parseDouble(GuiIO.showInputDialog(null, "Enter Amount : "));
            
            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            if(securityMenu())
            {
                currentStudentAccount.deposit(amount);
                saveUsers();
            }
            else
                GuiIO.showMessageDialog(null,"Pin is incorrect! Please try again!" , "Failed" , JOptionPane.ERROR_MESSAGE);

        }
        else if(currentUser instanceof CurrentAccount) {
            double amount = Double.parseDouble(GuiIO.showInputDialog(null, "Enter Amount : "));
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            if(securityMenu())
            {
                currentCurrentAccount.deposit(amount);
                saveUsers();
            }
            else
                GuiIO.showMessageDialog(null,"Pin is incorrect! Please try again!" , "Failed" , JOptionPane.ERROR_MESSAGE);
        }
        else if(currentUser instanceof SavingAccount) {
            double amount = Double.parseDouble(GuiIO.showInputDialog(null, "Enter Amount : "));
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            if(securityMenu())
            {
                currentSavingAccount.deposit(amount);
                saveUsers();
            }
            else
              GuiIO.showMessageDialog(null,"Pin is incorrect! Please try again!" , "Failed" , JOptionPane.ERROR_MESSAGE);
        }

        }
        else {
       GuiIO.showMessageDialog(null,"No current user logged in! Please log in first!" , "Failed" , JOptionPane.ERROR_MESSAGE);
    }
    
}
    
    
    private static void Withdraw()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mWithdraw\033[0m");
        System.out.println();
        if (currentUser != null) {
            if(currentUser instanceof StudentAccount) {
                System.out.print("Enter Amount : ");
                double amount = sc.nextDouble();
                StudentAccount currentStudentAccount = (StudentAccount) currentUser;
                if(securityMenu())
                {
                    currentStudentAccount.withdraw(amount);
                    saveUsers();
                }
                else
                    System.out.println("Pin is incorrect. Please try again.");

            }
            else if(currentUser instanceof CurrentAccount) {
                System.out.print("Enter Amount : ");
                double amount = sc.nextDouble();
                CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
                if(securityMenu())
                {
                    currentCurrentAccount.withdraw(amount);
                    saveUsers();
                }
                else
                    System.out.println("Pin is incorrect. Please try again.");
            }
            else if(currentUser instanceof SavingAccount) {
                System.out.print("Enter Amount : ");
                double amount = sc.nextDouble();
                SavingAccount currentSavingAccount = (SavingAccount) currentUser;
                if(securityMenu())
                {
                    currentSavingAccount.withdraw(amount);
                    saveUsers();
                }
                else
                    System.out.println("Pin is incorrect. Please try again.");
            }

        }
        else {
            System.out.println("No current user logged in. Please log in first.");
        }

    }
    private static void TransferMoney()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mTransfer Money\033[0m");
        System.out.println();
        if(currentUserAccountType == 1)
        {
            System.out.print("Enter Account Number : ");
            long accountNumber = sc.nextLong();
            System.out.print("Enter Amount : ");
            double amount = sc.nextDouble();

            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            if(securityMenu())
            {

                UserAccount targetAccount = findUserAccount(accountNumber);
                if (targetAccount != null) {
                    if (currentUser != null) {
                        currentSavingAccount.transferMoney(targetAccount, amount);
                        saveUsers();
                    } else {
                        System.out.println("No current user logged in. Please log in first.");
                    }
                } else {
                    System.out.println("Target account not found. Transfer failed.");
                }

            }
            else {
                System.out.println("Pin is incorrect. Please try again.");
            }
        }
        else if(currentUserAccountType == 2)
        {
            System.out.print("Enter Account Number : ");
            long accountNumber = sc.nextLong();
            System.out.print("Enter Amount : ");
            double amount = sc.nextDouble();

            CurrentAccount currentCurrentAccount = (CurrentAccount)  currentUser;
            if(securityMenu())
            {

                UserAccount targetAccount = findUserAccount(accountNumber);
                if (targetAccount != null) {
                    if (currentUser != null) {
                        currentCurrentAccount.transferMoney(targetAccount, amount);
                        saveUsers();
                    } else {
                        System.out.println("No current user logged in. Please log in first.");
                    }
                } else {
                    System.out.println("Target account not found. Transfer failed.");
                }

            }
            else {
                System.out.println("Pin is incorrect. Please try again.");
            }
        }
        else if(currentUserAccountType == 3)
        {
            System.out.print("Enter Account Number : ");
            long accountNumber = sc.nextLong();
            System.out.print("Enter Amount : ");
            double amount = sc.nextDouble();

            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            if(securityMenu())
            {

                UserAccount targetAccount = findUserAccount(accountNumber);
                if (targetAccount != null) {
                    if (currentUser != null) {
                        currentStudentAccount.transferMoney(targetAccount, amount);
                        saveUsers();
                    } else {
                        System.out.println("No current user logged in. Please log in first.");
                    }
                } else {
                    System.out.println("Target account not found. Transfer failed.");
                }

            }
            else {
                System.out.println("Pin is incorrect. Please try again.");
            }
        }
        else {
            System.out.println("Something going wrong");
        }

    }
    private static void CheckBalance()
    {
        if (currentUser != null) {
            System.out.println("**********************************");
            System.out.println("\033[1mBalance Info : \033[0m");
            System.out.println();
            System.out.println("Account Number : " + currentUser.getAccountNumber());
            System.out.println("Account Type : " + currentUser.getAccountType());
            System.out.println("Balance : " + currentUser.getBalance());
            System.out.println();
            System.out.println("Server Time : " + LocalDateTime.now());
            saveUsers();
        } else {
            System.out.println("No current user logged in. Please log in first.");
        }
    }
    private static void CheckTransactionHistory()
    {
        if (currentUser != null) {
            System.out.println("Transaction History : ");
            ArrayList<String> transactions = (ArrayList<String>) currentUser.getTransactionHistory();
            if(transactions.size()==0)
                System.out.println("No transactions has been made yet");
            for (String transaction : currentUser.getTransactionHistory()) {
                System.out.println(transaction);
            }
        } else {
            System.out.println("No current user logged in. Please log in first.\n");
        }
    }
    public static void loanManagement()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mLoan Management\033[0m");
            System.out.println("");
            System.out.println("1.Request Loan");
            System.out.println("2.Loan Summary");
            System.out.println("3.Pay Loan");
            System.out.println("4.Loan History");
            System.out.println("5.Notification");
            System.out.println("6.Back");
            System.out.println("7.Exit");
            System.out.println();
            System.out.println("**********************************");
            System.out.print("Enter Choice : ");
            int choice = 0;
            try {
                choice = sc.nextInt();
            }
            catch (InputMismatchException e)
            {
                System.out.println("An Integer Is Expected");

            }
            if(choice==6)
                break;
            try { switch (choice) {
                case 1:
                    requestLoan();
                    saveUsers();
                    break;
                case 2:
                    loanSummary();
                    saveUsers();
                    break;
                case 3:
                    payLoan();
                    saveUsers();
                    break;
                case 4:
                    loanHistory();
                    saveUsers();
                    break;
                case 5:
                    loanNotification();
                    saveUsers();
                    break;

                case 7:

                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice");
                    userAccountMenu();
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void loanNotification()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mLoan Notification\033[0m");
        System.out.println();
        if(currentUserAccountType==2)
        {
            CurrentAccount currentAccount = (CurrentAccount) currentUser;
            ArrayList<String> notification = currentAccount.getLoanNotification();
            if(notification.size()==0)
            {
                System.out.println("No notification as of now");
            }
            for (String lines : notification)
            {
                System.out.println(lines);
            }
        }
        else if(currentUserAccountType==1)
        {
            SavingAccount savingAccount = (SavingAccount) currentUser;
            ArrayList<String> notification = savingAccount.getLoanNotification();
            if (notification.size() == 0)
            {
                System.out.println("No notification as of now");
            }
            for (String lines : notification)
            {
                System.out.println(lines);
            }
        }
        else if(currentUserAccountType==3)
        {
            StudentAccount studentAccount = (StudentAccount) currentUser;
            ArrayList<String> notification = studentAccount.getLoanNotification();
            if(notification.size()==0)
            {
                System.out.println("No notification as of now");
            }
            for (String lines : notification)
            {
                System.out.println(lines);
            }
        }
       else
            System.out.println("Something went wrong");
    }
    public static void payLoan()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mPay Loan\033[0m");
        System.out.println();
        System.out.println("Account Number :"+currentUser.getAccountNumber());
        System.out.println("Account Type : "+currentUser.getAccountType());
        System.out.println("Current Balance : "+currentUser.getBalance());
        System.out.println();

        if(currentUserAccountType == 1)
        {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            System.out.println("Loan To Pay : "+currentSavingAccount.getLoanBalance());
            System.out.println();
            System.out.println("**********************************");
            System.out.print("Enter Amount : ");
            double amount =0;
            try{
                amount = sc.nextDouble();
            }
            catch (InputMismatchException e)
            {
                System.out.println("Double Is Expected");

            }
            currentSavingAccount.payLoan(amount);
            saveUsers();
        }
        else if(currentUserAccountType == 2)
        {
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            System.out.println("Loan To Pay : "+currentCurrentAccount.getLoanBalance());
            System.out.println();
            System.out.println("**********************************");
            System.out.print("Enter Amount : ");
            double amount = 0;
            try {
                amount = sc.nextDouble();
            }
            catch (InputMismatchException e)
            {
                System.out.println("Double Is Expected");

            }

            currentCurrentAccount.payLoan(amount);
            saveUsers();
        }
        if(currentUserAccountType == 3)
        {
            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            System.out.println("Loan To Pay : "+currentStudentAccount.getLoanBalance());
            System.out.println();
            System.out.println("Enter Amount : ");
            double amount = 0;
            try {
                amount = sc.nextDouble();
            }
            catch (InputMismatchException e)
            {
                System.out.println("Double Is Expected");

            }

            currentStudentAccount.payLoan(amount);
            saveUsers();
        }
    }
    public static void requestLoan()
    {
        GuiIO.markMenu();
        System.out.println("**********************************");
        System.out.println("\033[1mLoan Request Window \033[0m");
        System.out.println();
        if(currentUserAccountType == 1)
        {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            if(currentSavingAccount.loanElligibility()==false)
            {
                return;
            }
            System.out.println("Loan Options : ");
            System.out.println("\033[1m1.Personal Loan\033[0m");
            System.out.println("Loan Range : (10,000 - 500,000)");
            System.out.println("Loan Interest Rate : 11% per Month");
            System.out.println();

            System.out.println("\033[1m2.Family Loan\033[0m");
            System.out.println("Loan Range : (500,000 - 1,000,000)");
            System.out.println("Loan Interest Rate : 9% per Month");
            System.out.println();
            System.out.println("\033[1m3.Health Loan\033[0m");
            System.out.println("Loan Range : (50,000 - 500,000)");
            System.out.println("Loan Interest Rate : 8% per Month");
            System.out.println();
            System.out.print("Enter Choice : ");

            int choice = 0;
            try {
                choice = sc.nextInt();
            }
            catch (InputMismatchException e)
            {
                System.out.println("Integer Is Expected");

            }
            if(choice == 1 || choice == 2 || choice == 3)
            {
                System.out.println("Enter Amount : ");
                double amount = 0;
                try {
                    amount = sc.nextDouble();
                }
                catch (InputMismatchException e)
                {
                    System.out.println("Double Is Expected");

                }
                currentSavingAccount.requestLoan(amount,choice);
                saveUsers();
            }
            else
                {
                System.out.println("Invalid Choice");
                }
        }
        else if(currentUserAccountType == 2)
        {
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            if(currentCurrentAccount.loanElligibility()==false)
            {
                return;
            }
            System.out.println("Loan Options : ");
            System.out.println("\033[1m1.Home Loan\033[0m");
            System.out.println("Loan Range : (50,000 - 1,000,000)");
            System.out.println("Loan Interest Rate : 10% per Month");
            System.out.println();
            System.out.println("\033[1m2.Business Loan\033[0m");
            System.out.println("Loan Range : (1,000,000 - 2,000,000)");
            System.out.println("Loan Interest Rate : 10% per Month");
            System.out.println();

            System.out.println("\033[1m3.Investment Loan\033[0m");
            System.out.println("Loan Range : (10,000 - 400,000)");
            System.out.println("Loan Interest Rate : 9% per Month");
            System.out.println();
            System.out.print("Enter Choice : ");
            int choice = 0;
            try {
                choice = sc.nextInt();
            }
            catch (InputMismatchException e)
            {
                System.out.println("Integer Is Expected");

            }
            if(choice==1||choice==2||choice==3)
            {
                System.out.println("Enter Amount : ");
                double amount = 0;
                try {
                    amount = sc.nextDouble();
                }
                catch (InputMismatchException e)
                {
                    System.out.println("Double Is Expected");

                }
                currentCurrentAccount.requestLoan(amount,choice);
                saveUsers();
            }
            else {
                System.out.println("Invalid Choice");
            }
        } else if (currentUserAccountType == 3) {
            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            if(currentStudentAccount.loanElligibility()==false)
            {
                return;
            }
            System.out.println("Loan Options : ");
            System.out.println("\033[1m1.Educational Loan\033[0m");
            System.out.println("Loan Range : (10,000 - 700,000)");
            System.out.println("Loan Interest Rate : 8% per Month");
            System.out.println();
            System.out.print("Enter Choice");
            int choice = 0;
            try {
                choice = sc.nextInt();
            }
            catch (InputMismatchException e)
            {
                System.out.println("Integer Is Expected");

            }
            if(choice == 1) {
                System.out.println("Enter Amount : ");
                double amount = 0;
                try {
                    amount = sc.nextDouble();
                }
                catch (InputMismatchException e){
                    System.out.println("Double value Is Expected");

                }
                currentStudentAccount.requestLoan(amount,choice);
                saveUsers();
            }
            else {
                System.out.println("Invalid Choice");
            }

        }
        System.out.println();
    }
    public static void loanHistory()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mLoan History\033[0m");

        if(currentUserAccountType == 1)
        {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            ArrayList<String> loanHistory = currentSavingAccount.loanHistory();
            for(String loan :loanHistory )
            {
                System.out.print(loan);
            }
            System.out.println();
        }
        else if(currentUserAccountType == 2)
        {
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            ArrayList<String> loanHistory = currentCurrentAccount.loanHistory();
            for(String loan :loanHistory )
            {
                System.out.print(loan);
            }
            System.out.println();
        }
        else if(currentUserAccountType == 3)
        {
            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            ArrayList<String> loanHistory = currentStudentAccount.loanHistory();
            for(String loan :loanHistory )
            {
                System.out.print(loan);
            }
            System.out.println();
        }
        else
        {
            System.out.println("Something went wrong");
        }
    }
    public static void loanSummary()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mLoan Summary\033[0m");
        System.out.println();
        if(currentUserAccountType == 1)
        {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            System.out.println("Account Number : "+currentSavingAccount.getAccountNumber());
            System.out.println("Account Type : "+currentSavingAccount.getAccountType());
            System.out.println("Number of  time Loan Taken : "+currentSavingAccount.getTotalLoanTakenNumber());
            System.out.println("Total Loan Taken : "+currentSavingAccount.getTotalLoanTaken());
            System.out.println("Current Loan Status : "+currentSavingAccount.getLoanStatus());
            System.out.println();
            if(currentSavingAccount.getLoanStatus()) {
                System.out.println("Loan Type : "+currentSavingAccount.getLoanType());
                System.out.println("Loan Type (Number) : "+currentSavingAccount.getLoanTypeNumber());
                System.out.println("Loan Taken Date : "+currentSavingAccount.getLoanDate());
                System.out.println("Loan Taken Amount : "+currentSavingAccount.loanTakenAmount());
                System.out.println("Loan Rate : "+currentSavingAccount.loanRate()*100+"% Per Month");
                System.out.println("Remaining Loan Amount :" + currentSavingAccount.getLoanBalance());
            }
        }
        else if(currentUserAccountType == 2)
        {
                CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
                System.out.println("Account Number : "+currentCurrentAccount.getAccountNumber());
                System.out.println("Account Type : "+currentCurrentAccount.getAccountType());
                System.out.println("Number of  time Loan Taken : "+currentCurrentAccount.getTotalLoanTakenNumber());
                System.out.println("Total Loan Taken : "+currentCurrentAccount.getTotalLoanTaken());
                System.out.println("Current Loan Status : "+currentCurrentAccount.getLoanStatus());
                System.out.println();
                if(currentCurrentAccount.getLoanStatus()) {
                    System.out.println("Loan Type : "+currentCurrentAccount.getLoanType());
                    System.out.println("Loan Type (Number) : "+currentCurrentAccount.getLoanTypeNumber());
                    System.out.println("Loan Taken Date : "+currentCurrentAccount.getLoanDate());
                    System.out.println("Loan Taken Amount : "+currentCurrentAccount.loanTakenAmount());
                    System.out.println("Loan Rate : "+currentCurrentAccount.loanRate()*100+"% Per Month");
                    System.out.println("Remaining Loan Amount :" + currentCurrentAccount.getLoanBalance());
                }
        }
        else if(currentUserAccountType == 3)
        {
                StudentAccount currentStudentAccount = (StudentAccount) currentUser;
                System.out.println("Account Number : "+currentStudentAccount.getAccountNumber());
                System.out.println("Account Type : "+currentStudentAccount.getAccountType());
                System.out.println("Number of  time Loan Taken : "+currentStudentAccount.getTotalLoanTakenNumber());
                System.out.println("Total Loan Taken : "+currentStudentAccount.getTotalLoanTaken());
                System.out.println("Current Loan Status : "+currentStudentAccount.getLoanStatus());
                System.out.println();
                if(currentStudentAccount.getLoanStatus()) {
                    System.out.println("Loan Type : "+currentStudentAccount.getLoanType());
                    System.out.println("Loan Type (Number) : "+currentStudentAccount.getLoanTypeNumber());
                    System.out.println("Loan Taken Date : "+currentStudentAccount.getLoanDate());
                    System.out.println("Loan Taken Amount : "+currentStudentAccount.loanTakenAmount());
                    System.out.println("Loan Rate : "+currentStudentAccount.loanRate()*100+"% Per Month");
                    System.out.println("Remaining Loan Amount :" + currentStudentAccount.getLoanBalance());
                }
        }
        else
        {
            System.out.println("Something went wrong");
        }
    }
    private static void billingAndPayments()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mBilling and Payments\033[0m");
            System.out.println();
            System.out.println("1.Pay Bills");
            System.out.println("2.Billing History");
            System.out.println("3.Billing Stats");
            System.out.println("4.Back");
            System.out.println("5.Exit");
            System.out.println();
            System.out.print("Enter Choice : ");
            int choice = 0;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");

            }
            if (choice == 4) {
                break;
            }
            try { switch (choice) {
                case 1:
                    payBills();
                    break;
                case 2:
                    getPayBillHistory();
                    break;
                case 3:
                    billingStats();
                    break;
                case 5:

                    System.exit(0);
                default:
                    System.out.println("Please select a valid option!");
            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    private static void billingStats()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mBilling Stats\033[0m");
        System.out.println();
        System.out.println("Account Number : " + currentUser.getAccountNumber());
        System.out.println("Account Type : " + currentUser.getAccountType());
        System.out.println();
        if (currentUserAccountType==1) {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            System.out.println("Numbers of Bills Paid : " + currentSavingAccount.getTotalBillPaidNumber());
            System.out.println("Total Amount of Bills Paid :"+currentSavingAccount.getTotalBillPaid());
        }
        else if(currentUserAccountType==2)
        {
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            System.out.println("Numbers of Bills Paid : " + currentCurrentAccount.getTotalBillPaidNumber());
            System.out.println("Total Amount of Bills Paid :"+currentCurrentAccount.getTotalBillPaid());

        }
        else if(currentUserAccountType==3)
        {
            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            System.out.println("Numbers of Bills Paid : " + currentStudentAccount.getTotalBillPaidNumber());
            System.out.println("Total Amount of Bills Paid :"+currentStudentAccount.getTotalBillPaid());
        }
        else
        {
            System.out.println("Something went wrong");
        }
        System.out.println();
        System.out.println("Server Time : "+LocalDateTime.now());
    }
    private static void payBills()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mPay Bills\033[0m");
            System.out.println();

            System.out.println("1.Electricity Bill");
            System.out.println("2.Water Bill");
            System.out.println("3.Phone Bill");
            System.out.println("4.Internet Bill");
            System.out.println("5.Gas Bill");
            System.out.println("6.Tution Fees");
            System.out.println("7.Pay Tax");
            System.out.println("8.Pay Insurance");
            System.out.println("9.Pay Housing Bill");
            System.out.println("10.Pay Medical Bill");
            System.out.println();
            System.out.println("11.Back");
            System.out.println("12.Exit");
            System.out.println();
            System.out.println("**********************************");
            System.out.print("Enter Choice : ");
            int choice = 0;
            double amount = 0;

            try {
                choice = sc.nextInt();

            }
            catch (InputMismatchException e) {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");

            }
            if(choice == 11)
                break;
            if(choice==12)
            {

                    System.exit(0);
            }
            System.out.print("Enter Amount : ");
            try {
                amount = sc.nextDouble();

            }
            catch (InputMismatchException e)
            {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("A Double is expected");

            }
            System.out.print("Enter (Recipient/Billing) Account Number : ");
            String accountNumber = sc.next();
            if (currentUserAccountType == 1) {
                SavingAccount currentSavingAccount = (SavingAccount) currentUser;
                try { switch (choice) {
                    case 1:

                        currentSavingAccount.payBills(1, amount, accountNumber);
                        saveUsers();
                        break;
                    case 2:
                        currentSavingAccount.payBills(2, amount, accountNumber);
                        saveUsers();
                        break;
                    case 3:
                        currentSavingAccount.payBills(3, amount, accountNumber);
                        saveUsers();
                        break;
                    case 4:
                        currentSavingAccount.payBills(4, amount, accountNumber);
                        saveUsers();
                        break;
                    case 5:
                        currentSavingAccount.payBills(5, amount, accountNumber);
                        saveUsers();
                        break;
                    case 6:
                        currentSavingAccount.payBills(6, amount, accountNumber);
                        break;
                    case 7:
                        currentSavingAccount.payBills(7, amount, accountNumber);
                        saveUsers();
                        break;
                    case 8:
                        currentSavingAccount.payBills(8, amount, accountNumber);
                        saveUsers();
                        break;
                    case 9:
                        currentSavingAccount.payBills(9, amount, accountNumber);
                        saveUsers();
                        break;
                    case 10:
                        currentSavingAccount.payBills(10, amount, accountNumber);
                        saveUsers();
                        break;
                    default:
                        System.out.println("Invalid Choice");
                        break;


                } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
            }
            if (currentUserAccountType == 2) {
                CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
                try { switch (choice) {
                    case 1:
                        currentCurrentAccount.payBills(1, amount, accountNumber);
                        saveUsers();
                        break;
                    case 2:
                        currentCurrentAccount.payBills(2, amount, accountNumber);
                        saveUsers();
                        break;
                    case 3:
                        currentCurrentAccount.payBills(3, amount, accountNumber);
                        saveUsers();
                        break;
                    case 4:
                        currentCurrentAccount.payBills(4, amount, accountNumber);
                        saveUsers();
                        break;
                    case 5:
                        currentCurrentAccount.payBills(5, amount, accountNumber);
                        saveUsers();
                        break;
                    case 6:
                        currentCurrentAccount.payBills(6, amount, accountNumber);
                        saveUsers();
                        break;
                    case 7:
                        currentCurrentAccount.payBills(7, amount, accountNumber);
                        saveUsers();
                        break;
                    case 8:
                        currentCurrentAccount.payBills(8, amount, accountNumber);
                        saveUsers();
                        break;
                    case 9:
                        currentCurrentAccount.payBills(9, amount, accountNumber);
                        saveUsers();
                        break;
                    case 10:
                        currentCurrentAccount.payBills(10, amount, accountNumber);
                        saveUsers();
                        break;
                    default:
                        System.out.println("Invalid Choice");
                        break;
                } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
                if (currentUserAccountType == 3) {
                    StudentAccount currentStudentAccount = (StudentAccount) currentUser;
                    try { switch (choice) {
                        case 1:
                            currentStudentAccount.payBills(1, amount, accountNumber);
                            saveUsers();
                            break;
                        case 2:
                            currentStudentAccount.payBills(2, amount, accountNumber);
                            saveUsers();
                            break;
                        case 3:
                            currentStudentAccount.payBills(3, amount, accountNumber);
                            saveUsers();
                            break;
                        case 4:
                            currentStudentAccount.payBills(4, amount, accountNumber);
                            saveUsers();
                            break;
                        case 5:
                            currentStudentAccount.payBills(5, amount, accountNumber);
                            saveUsers();
                            break;
                        case 6:
                            currentStudentAccount.payBills(6, amount, accountNumber);
                            saveUsers();
                            break;
                        case 7:
                            currentStudentAccount.payBills(7, amount, accountNumber);
                            saveUsers();
                            break;
                        case 8:
                            currentStudentAccount.payBills(8, amount, accountNumber);
                            saveUsers();
                            break;
                        case 9:
                            currentStudentAccount.payBills(9, amount, accountNumber);
                            saveUsers();
                            break;
                        case 10:
                            currentStudentAccount.payBills(10, amount, accountNumber);
                            saveUsers();
                            break;
                        default:
                            System.out.println("Invalid Choice");
                            break;
                    } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
                } else {
                    System.out.println("Something went wrong");
                }
            }
        }
    }
    private static void getPayBillHistory()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mPay Bill History\033[0m");
        System.out.println();
      if (currentUserAccountType == 1) {
          SavingAccount currentSavingAccount = (SavingAccount) currentUser;
          ArrayList<String> history = currentSavingAccount.getPayBillHistory();
          if(history.size()==0)
          {
              System.out.println("No Bill History Found");
              System.out.println();
          }
          for (String bill : history) {
              System.out.println(bill);
          }
      }
      else if (currentUserAccountType == 2) {
          CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
          ArrayList<String> history = currentCurrentAccount.getPayBillHistory();
          if(history.size()==0) {
              System.out.println("No Bill History Found");
              System.out.println();
          }

          for (String bill : history) {
              System.out.println(bill);
          }
      }
      else if (currentUserAccountType == 3) {
          StudentAccount currentStudentAccount = (StudentAccount) currentUser;
          ArrayList<String> history = currentStudentAccount.getPayBillHistory();
          if(history.size()==0) {
              System.out.println("No Bill History Found");
              System.out.println();
          }
          for (String bill : history) {
              System.out.println(bill);
          }
      }

      else {
          System.out.println("Something went wrong");
      }
    }
    private static void fixedDepositManagement()
    {
        while (true) {
            GuiIO.markMenu();
            System.out.println("**********************************");
            System.out.println("\033[1mFixed Deposit Management\033[0m");
            System.out.println("");
            System.out.println("1.Open Fixed Deposit");
            System.out.println("2.Fixed Deposit Status");
            System.out.println("3.Recieve Payment");
            System.out.println("4.History");
            System.out.println("5.Back");
            System.out.println("6.Exit");
            System.out.println();
            System.out.print("Enter Choice : ");
            int choice = 0;
            try{
                choice = sc.nextInt();
            }
            catch (InputMismatchException e)
            {
                System.out.println("An Input Mismatch Occurred");
                System.out.println("An Integer is expected");

            }
            if (choice==5)
            {
                break;
            }
            try { switch (choice) {
                case 1:
                    openFixedDeposit();
                    saveUsers();
                    break;
                case 2:
                    investmentStatus();
                    saveUsers();
                    break;
                case 3:
                    recieveInvestment();
                    saveUsers();
                    break;
                case 4:
                    investmentHistory();
                    saveUsers();
                    break;
                case 6:

                    System.out.println("Logged Out Successfully");
                System.exit(0);
                break;
                default:
                    System.out.println("Invalid Choice");
                    break;


            } } catch (GuiIO.Cancelled cancelled) { GuiIO.cancelled(); }
        }
    }
    public static void openFixedDeposit()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mOpen Fixed Deposit\033[0m");
        System.out.println();
        System.out.println("For (1-12) Months | Interest Rate : 4% Per Month");
        System.out.println("For (13-24) Months | Interest Rate : 5% Per Month");
        System.out.println("For (25-36) Months | Interest Rate : 6% Per Month");
        System.out.println("For > 36 Months | Interest Rate : 7% Per Month");
        System.out.println("");

        System.out.print("Enter the amount you want to invest : ");
        double amount = 0;
        try {
            amount = sc.nextDouble();
        }
        catch (InputMismatchException e)
        {
            System.out.println("An Input Mismatch Occurred");
            System.out.println("A Double is expected");

        }
        System.out.print("Enter the duration (Months) : ");
        int duration = 0;
        try {
            duration = sc.nextInt();
        }
        catch (InputMismatchException e)
        {
            System.out.println("An Input Mismatch Occurred");
            System.out.println("An Integer is expected");

        }
        if(currentUserAccountType==1)
        {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            currentSavingAccount.setInvestment(amount, duration);

        }
        else if(currentUserAccountType == 2) {
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            currentCurrentAccount.setInvestment(amount, duration);
        }
        else if(currentUserAccountType == 3) {
            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            currentStudentAccount.setInvestment(amount, duration);
        }
        else {
            System.out.println("Something went wrong");
        }
    }
    public static void recieveInvestment()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mRecieve Investment\033[0m");
        System.out.println();
        if(currentUserAccountType==1)
        {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            System.out.println("Account Number : "+currentSavingAccount.getAccountNumber());
            System.out.println("Account Type : "+currentSavingAccount.getAccountType());
            System.out.println("Investment Status : "+currentSavingAccount.investStatus());
            System.out.println();
            if(currentSavingAccount.investStatus()) {
                System.out.println("Amount To Recieve : "+currentSavingAccount.recieveInvestmentAmount());
                System.out.println("Reciving Date : "+currentSavingAccount.recieveInvestmentDate());
                System.out.println("Today's Date : "+ LocalDate.now());
                System.out.println();
                currentSavingAccount.recieveInvestment();

            }
            else
            {
                System.out.println();
                System.out.println("Please Invest First");
                System.out.println();
            }

        }
        else if(currentUserAccountType == 2) {
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            System.out.println("Account Number : "+currentCurrentAccount.getAccountNumber());
            System.out.println("Account Type : "+currentCurrentAccount.getAccountType());
            System.out.println("Investment Status : "+currentCurrentAccount.investStatus());
            System.out.println();
            if(currentCurrentAccount.investStatus()) {
                System.out.println("Amount To Recieve : "+currentCurrentAccount.recieveInvestmentAmount());
                System.out.println("Reciving Date : "+currentCurrentAccount.recievInvestmentDate());
                System.out.println("Today's Date : "+ LocalDate.now());
                System.out.println();
                currentCurrentAccount.recieveInvestment();

            }
            else
            {
                System.out.println();
                System.out.println("Please Invest First");
                System.out.println();
            }
        }
        else if(currentUserAccountType == 3) {
            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            System.out.println("Account Number : "+currentStudentAccount.getAccountNumber());
            System.out.println("Account Type : "+currentStudentAccount.getAccountType());
            System.out.println("Investment Status : "+currentStudentAccount.investStatus());
            System.out.println();
            if(currentStudentAccount.investStatus()) {
                System.out.println("Amount To Recieve : "+currentStudentAccount.recieveInvestmentAmount());
                System.out.println("Reciving Date : "+currentStudentAccount.recievInvestmentDate());
                System.out.println("Today's Date : "+ LocalDate.now());
                System.out.println();
                currentStudentAccount.recieveInvestment();

            }
            else
            {
                System.out.println();
                System.out.println("Please Invest First");
                System.out.println();
            }
        }
    }
    public static void investmentHistory()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mInvestment History\033[0m");
        System.out.println();
        if(currentUserAccountType==1)
        {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            ArrayList<String> history = currentSavingAccount.getInvestmentHistory();
            if (history.size() == 0) {
                System.out.println("No Investment History Found");
            }
            for (String line : history) {
                System.out.println(line);
            }
        }
        else if(currentUserAccountType == 2) {
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            ArrayList<String> history = currentCurrentAccount.getInvestmentHistory();
            if (history.size() == 0) {
                System.out.println("No Investment History Found");
            }
            for (String line : history) {
                System.out.println(line);
            }
        }
        else if(currentUserAccountType == 3) {
            StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            ArrayList<String> history = currentStudentAccount.getInvestmentHistory();
            if (history.size() == 0) {
                System.out.println("No Investment History Found");
            }
            for (String line : history) {
                System.out.println(line);
            }
        }
    }
    public static void investmentStatus()
    {
        System.out.println("**********************************");
        System.out.println("\033[1mInvestment Status\033[0m");
        System.out.println();
        if(currentUserAccountType==1)
        {
            SavingAccount currentSavingAccount = (SavingAccount) currentUser;
            System.out.println("Account Number : "+currentSavingAccount.getAccountNumber());
            System.out.println("Account Type : "+currentSavingAccount.getAccountType());
            System.out.println("Investment Status : "+currentSavingAccount.investStatus());
            if(currentSavingAccount.investStatus())
            {
                System.out.println("Invsested Amount : "+currentSavingAccount.investedAmount());
                System.out.println("Investing Duration : "+currentSavingAccount.investdDuration());
                System.out.println("Investing Date : "+currentSavingAccount.getInvestingDate());
                System.out.println("Interest Rate : "+currentSavingAccount.investedInterest()+"% Per Month");
            }
        }
       else if(currentUserAccountType == 2) {
            CurrentAccount currentCurrentAccount = (CurrentAccount) currentUser;
            System.out.println("Account Number : "+currentCurrentAccount.getAccountNumber());
            System.out.println("Account Type : "+currentCurrentAccount.getAccountType());
            System.out.println("Investment Status : "+currentCurrentAccount.investStatus());

            if(currentCurrentAccount.investStatus()) {
                System.out.println("Invsested Amount : "+currentCurrentAccount.investedAmount());
                System.out.println("Investing Duration : "+currentCurrentAccount.investdDuration());
                System.out.println("Investing Date : "+currentCurrentAccount.getInvestingDate());
                System.out.println("Interest Rate : "+currentCurrentAccount.investedInterest()+"% Per Month");
            }
        } else if (currentUserAccountType == 3) {
           StudentAccount currentStudentAccount = (StudentAccount) currentUser;
            System.out.println("Account Number : "+currentStudentAccount.getAccountNumber());
            System.out.println("Account Type : "+currentStudentAccount.getAccountType());
            System.out.println("Investment Status : "+currentStudentAccount.investStatus());

           if(currentStudentAccount.investStatus()) {
               System.out.println("Invsested Amount : "+currentStudentAccount.investedAmount());
               System.out.println("Investing Duration : "+currentStudentAccount.investdDuration());
               System.out.println("Investing Date : "+currentStudentAccount.getInvestingDate());
               System.out.println("Interest Rate : "+currentStudentAccount.investedInterest()+"% Per Month");
           }

        }
             System.out.println("**********************************");
    }


   
}