 
package bankmanagement;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class Admin implements Service,Serializable{
    private static final String fileName = "users.dat";
    private static final String staticFileName = "adminLoginRestriction.dat";
    public static ArrayList<UserAccount> userx = new ArrayList<>();
    private static final long serialVersionUID = 1L;
    static final GuiInput sc = new GuiInput();
    static ArrayList<String> loginHistory = new ArrayList<>();
    private static final int wrongAttemptLimit = 5;
    private static int wrongAttemptCount = 0;

    private static ArrayList<String> loanHandlingHistory = new ArrayList<>();
    private static  final long adminAccountNumber = 123456;
    private static final String adminPassword = "admin123";
    private static LocalDateTime lastAttempTime;

    static {
        //UserInterface.loadUsers();
        loadUsers();
        loadStaticValues();
    }
    public static ArrayList<String> getLoanHandlingHistory()
    {
        return loanHandlingHistory;
    }
   public static Admin admin = new Admin();
    public static Admin getAdmin() {
        return admin;
    }
    //Making Admin Constructor private to prevent creating Object
    private Admin()
    {

    }

    public static UserAccount findUserAccount(long accountNumber)
    {
        for(UserAccount user : userx)
        {
            if(user.getAccountNumber() == accountNumber)
            {
                return user;
            }
        }
        return null;
    }

    public static void saveUsers()
    {
        try(ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fileName)))
        {
            output.writeObject(userx);

        }
        catch(IOException e)
        {
            System.out.println("Error while saving user : "+e.getMessage());
        }
    }

    //TO LOAD THE EXISTING USERS
    public static void loadUsers()
    {

        File file = new File(fileName);
        if(file.exists())
        {
            try(ObjectInputStream input = new ObjectInputStream(new FileInputStream(fileName)))
            {
                userx = (ArrayList<UserAccount>) input.readObject();
            }
            catch(IOException | ClassNotFoundException e)
            {
                System.out.println("Error while loading users: " + e.getMessage());
            }
        }
        else
        {
            System.out.println("No data file found, starting with an empty user list.");
        }
    }
    public void viewAllUsers()
    {
        loadUsers();
        for (UserAccount user : userx)
        {
            System.out.println("User Name : "+user.getName()+ " Account Number : "+user.getAccountNumber());
        }
    }

    @Override
    public void viewAccountAsset(long accountNumber) {
        UserAccount user = findUserAccount(accountNumber);
        if(user==null)
        {
            System.out.println("User Not found");
            return;
        }
        System.out.println("Account Number : "+user.getAccountNumber());
        System.out.println("Account Type : "+user.getAccountType());
        System.out.println("Date Of Creattion : "+user.getCreatedDate());
        System.out.println();
        System.out.println("\033[1mBalance : "+user.getBalance()+"\033[0m");

    }

    @Override
    public void addMoney(long accountNumber, double amount) {
        UserAccount user = findUserAccount(accountNumber);
        if(user==null)
        {
            System.out.println("No user found");
            return;
        }
        user.setBalance(user.getBalance() + amount);
        System.out.println("Amount : "+amount+" added Successfully");
        saveUsers();
    }

    @Override
    public void deductMoney(long accountNumber, double amount) {
     UserAccount user = findUserAccount(accountNumber);
     if(user==null)
     {
         System.out.println("No user found");
         return;
     }
     user.setBalance(user.getBalance() - amount);
     System.out.println("Amount " +amount +" deducted Successfully");
     saveUsers();
    }

    @Override
    public void suspendAccount(long accountNumber) {
      UserAccount user = findUserAccount(accountNumber);
      if (user==null)
      {
          System.out.println("No User Found");
          return;
      }
        System.out.println("\nAccount Suspended Succesfully");
        user.isSuspended = true;

      saveUsers();
    }

    @Override
    public void resumeAccount(long accountNumber) {
    UserAccount user = findUserAccount(accountNumber);
    if(user==null)
    {
        System.out.println("No User found");
        return;
    }
    user.isSuspended =false;
    System.out.println("\nAccount Resumed Successfully");
    saveUsers();
    }

    @Override
    public void deleteAccount(long accountNumber) {
        UserAccount user = findUserAccount(accountNumber);
        if(user==null)
        {
            System.out.println("User Not found");
            return;
        }
        userx.remove(user);
        saveUsers();
    }

    @Override
    public void viewFeedback(long accountNumber) {
        UserAccount user = findUserAccount(accountNumber);
        if(user==null)
        {
            System.out.println("User Not Found");
            return;
        }
        ArrayList<String> feedback = user.feedBack;
        if(feedback.size()==0)
        {
            System.out.println("No FeedBack To Show");
        }
        for (String feedback1 : feedback) {
            System.out.println(feedback1);
        }
    }

    @Override
    public void viewFeedbackALl() {
        for(UserAccount user : userx)
        {
            ArrayList<String> feedback = user.feedBack;
            for (String feedback1 : feedback) {
                System.out.println(feedback1);
            }
        }
    }

    public void viewUserDetails(long accountNumber)
    {
       UserAccount user = findUserAccount(accountNumber);
       if(user==null)
           System.out.println("No User Found with This Account Number");
       else
       {
           user.userProfile();
       }

    }
    public void pushNotification(long accountNumber,String notification)
    {
        UserAccount user = findUserAccount(accountNumber);
        if(user==null)
        {
            System.out.println("No User Found with This Account Number");
        }
        else
        {
            user.notification.add(notification+"\n  Time: "+LocalDateTime.now());
            saveUsers();
        }
    }

    @Override
    public void pushNotificationToAll(String notification) {
        for(UserAccount user : userx)
        {
            user.notification.add(notification+"\n  Time: "+LocalDateTime.now());
        }
        saveUsers();
    }

    public static void saveStaticValues() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(staticFileName))) {
            out.writeInt(wrongAttemptCount);
            out.writeObject(lastAttempTime);
            out.writeObject(loanHandlingHistory);
            out.writeObject(loginHistory);
        } catch (IOException e) {
            e.getMessage();
        }
    }

    public static void loadStaticValues() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(staticFileName))) {
           wrongAttemptCount = in.readInt();
           lastAttempTime = (LocalDateTime) in.readObject();
           loanHandlingHistory = (ArrayList<String>) in.readObject();
           loginHistory = (ArrayList<String>) in.readObject();
        } catch (IOException e) {
            e.getMessage();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public ArrayList<String> getLoginHistory()
    {
        return loginHistory;
    }
   public static void resetWrongAttemp()
   {
       if(lastAttempTime==null)
       {
           return;
       }
       if(LocalDateTime.now().isAfter(lastAttempTime.plusMinutes(15)))
       {
           lastAttempTime = LocalDateTime.now();
           wrongAttemptCount = 0;
           saveStaticValues();
       }
   }
    public static boolean loginAccess(long accountNumber,String password)
    {
        resetWrongAttemp();
        if(wrongAttemptCount>=wrongAttemptLimit) {
            System.out.println();
            System.out.println("Exceeded Maximum Attempts");
            System.out.println("Please Try Again Later");
            return false;
        }
        if(accountNumber==adminAccountNumber && password.equals(adminPassword))
        {
            lastAttempTime = LocalDateTime.now();
            wrongAttemptCount = 0;
            loginHistory.add("Login Successful at "+LocalDateTime.now());
            saveStaticValues();
            return true;
        }
        else {
            wrongAttemptCount++;
            lastAttempTime = LocalDateTime.now();
            if(accountNumber!=adminAccountNumber)
            {
                System.out.println("Incorrect Account Number");
                System.out.println("Attemps left : "+(wrongAttemptLimit-wrongAttemptCount));
                System.out.println();
                saveStaticValues();
            }
            else if(!password.equals(adminPassword) && wrongAttemptCount<=wrongAttemptLimit) {
                System.out.println("Incorrect Password");
                System.out.println("Attemps left : "+(wrongAttemptLimit-wrongAttemptCount));
                System.out.println();
                saveStaticValues();
            }
            return false;
        }
    }
    public  void handleLoanRequest(long accountNumber)
    {
        loadUsers();
        if(UserInterface.findUserAccount(accountNumber)!=null)
        {
            System.out.println();
            UserAccount user = UserInterface.findUserAccount(accountNumber);
            if(user instanceof CurrentAccount )
            {
                CurrentAccount currentAccount = (CurrentAccount) user;
                if(currentAccount.isLoanRequested)
                {
                    System.out.println("Account Number : "+currentAccount.getAccountNumber());
                    System.out.println("Account Type : "+currentAccount.getAccountType());
                    Map.Entry<Integer,Double> values = currentAccount.loanReq.entrySet().iterator().next();
                    System.out.println("Loan Type : "+values.getKey());
                    System.out.println("Loan Amount : "+values.getValue());
                    System.out.println();
                    System.out.println("1.Approve Loan");
                    System.out.println("2.Reject loan");
                    System.out.println("3.Skip");
                    System.out.println();
                    System.out.print("Enter Choice : ");
                    int choice = 0;
                    try{
                        choice=sc.nextInt();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("An Integer is expected");
                    }
                    if(choice==1)
                    {
                        currentAccount.loanNotification.add("Loan Request of amount : "+values.getValue()+" Granted");
                        loanHandlingHistory.add("Loan Request of amount : "+values.getValue()+" Granted to Account : "+accountNumber);
                        currentAccount.setLoan(values.getValue(),values.getKey());
                        currentAccount.isLoanRequested=false;
                        currentAccount.loanReq.clear();
                        UserInterface.saveUsers();
                        saveUsers();
                    }
                    else if(choice==2)
                    {
                        currentAccount.loanNotification.add("Loan Request of amount : "+values.getValue()+" Rejected");
                        loanHandlingHistory.add("Loan Request of amount : "+values.getValue()+" Rejected to Account : "+accountNumber);
                        currentAccount.isLoanRequested=false;
                        currentAccount.loanReq.clear();
                        UserInterface.saveUsers();
                        saveUsers();
                    }
                    else if(choice==3)
                    {
                        System.out.println("Skipped");
                    }
                    else
                        System.out.println("Invalid choice");
                }
                else
                    System.out.println("No Loan request found");
            }
            else if(user instanceof StudentAccount)
            {
                StudentAccount studentAccount = (StudentAccount) user;
                if(studentAccount.isLoanRequested)
                {
                    System.out.println("Account Number : "+studentAccount.getAccountNumber());
                    System.out.println("Account Type : "+studentAccount.getAccountType());
                    Map.Entry<Integer,Double> values = studentAccount.loanReq.entrySet().iterator().next();
                    System.out.println("Loan Type : "+values.getKey());
                    System.out.println("Loan Amount : "+values.getValue());
                    System.out.println();
                    System.out.println("1.Approve Loan");
                    System.out.println("2.Reject loan");
                    System.out.println("3.Skip");
                    System.out.println();
                    System.out.println("Enter Choice : ");
                    int choice = 0;
                    try{
                        choice=sc.nextInt();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("An Integer is expected");
                    }
                    if(choice==1)
                    {
                        studentAccount.loanNotification.add("Loan Request of amount : "+values.getValue()+" Granted");
                        loanHandlingHistory.add("Loan Request of amount : "+values.getValue()+" Granted to Account : "+accountNumber);
                        studentAccount.setLoan(values.getValue(),values.getKey());
                        studentAccount.isLoanRequested=false;
                        studentAccount.loanReq.clear();
                        UserInterface.saveUsers();
                        saveUsers();
                    }
                    else if(choice==2)
                    {
                        studentAccount.loanNotification.add("Loan Request of amount : "+values.getValue()+" Rejected");
                        loanHandlingHistory.add("Loan Request of amount : "+values.getValue()+" Rejected to Account : "+accountNumber);
                        studentAccount.isLoanRequested=false;
                        studentAccount.loanReq.clear();
                        UserInterface.saveUsers();
                        saveUsers();
                    }
                    else if(choice==3) {
                        System.out.println("Skipped");
                    }
                    else
                        System.out.println("Invalid choice");
                }
                else
                    System.out.println("No Loan Request Found");
            }
            else if(user instanceof SavingAccount)
            {
                SavingAccount savingAccount = (SavingAccount) user;
                if(savingAccount.isLoanRequested())
                {
                    System.out.println("Account Number : "+savingAccount.getAccountNumber());
                    System.out.println("Account Type : "+savingAccount.getAccountType());
                    Map.Entry<Integer,Double> values = savingAccount.loanReq.entrySet().iterator().next();
                    System.out.println("Loan Type : "+values.getKey());
                    System.out.println("Loan Amount : "+values.getValue());
                    System.out.println();
                    System.out.println("1.Approve Loan");
                    System.out.println("2.Reject loan");
                    System.out.println("3.Skip");
                    System.out.println();
                    System.out.println("Enter Choice : ");
                    int choice = 0;
                    try{
                        choice=sc.nextInt();
                    }
                    catch (InputMismatchException e)
                    {
                        System.out.println("An Integer is expected");
                    }
                    if(choice==1)
                    {
                        savingAccount.loanNotification.add("Loan Request of amount : "+values.getValue()+" Granted");
                        loanHandlingHistory.add("Loan Request of amount : "+values.getValue()+" Granted to Account : "+accountNumber);
                        savingAccount.setLoan(values.getValue(),values.getKey());
                        savingAccount.isLoanRequested=false;
                        savingAccount.loanReq.clear();
                        UserInterface.saveUsers();
                        saveUsers();
                    }
                    else if(choice==2)
                    {
                        savingAccount.loanNotification.add("Loan Request of amount : "+values.getValue()+" Rejected");
                        loanHandlingHistory.add("Loan Request of amount : "+values.getValue()+" Rejected to Account : "+accountNumber);
                        savingAccount.isLoanRequested=false;
                        savingAccount.loanReq.clear();
                        UserInterface.saveUsers();
                        saveUsers();
                    }
                    else
                        System.out.println("Invalid choice");
                }
                else
                    System.out.println("No Loan Request Found");
            }
            else
            {
                System.out.println("Something went wrong");
            }
            UserInterface.saveUsers();
            saveUsers();
        }
        saveUsers();
        saveStaticValues();
    }
    public static int totalUsers()
    {
        return userx.size();
    }
    public static double totalBalance()
    {
        double totalBalance=0;
        for(UserAccount user:userx)
        {
            totalBalance+=user.getBalance();
        }
        return totalBalance;
    }
    public static double totalDeposited()
    {
        double totalBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                totalBalance+=((CurrentAccount) user).getTotalDeposited();
            }
            else if(user instanceof StudentAccount) {
                totalBalance += ((StudentAccount) user).getTotalDeposited();
            }
            else if(user instanceof SavingAccount) {
                totalBalance += ((SavingAccount) user).getTotalDeposited();
            }
            else {
                System.out.println("Something went wrong");
                return 0;
            }
        }
        return totalBalance;
    }
    public static double totalWithdrawn()
    {
        double totalBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                totalBalance+=((CurrentAccount) user).getTotalWithdrawn();
            }
            else if(user instanceof StudentAccount) {
                totalBalance += ((StudentAccount) user).getTotalWithdrawn();
            }
            else if(user instanceof SavingAccount) {
                totalBalance += ((SavingAccount) user).getTotalWithdrawn();
            }
            else {
                System.out.println("Something went wrong");
                return 0;
            }
        }
        return totalBalance;
    }
    public static double totalTransferred()
    {
        double totalBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                totalBalance+=((CurrentAccount) user).getTotalTransferred();
            }
            else if(user instanceof StudentAccount) {
                totalBalance += ((StudentAccount) user).getTotalTransferred();
            }
            else if(user instanceof SavingAccount) {
                totalBalance += ((SavingAccount) user).getTotalTransferred();
            }
            else {
                System.out.println("Something went wrong");
                return 0;
            }
        }
        return totalBalance;
    }
    public static double totalBillPaid()
    {
        double totalBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                totalBalance+=((CurrentAccount) user).getTotalBillPaid();
            }
            else if(user instanceof StudentAccount) {
                totalBalance += ((StudentAccount) user).getTotalBillPaid();
            }
            else if(user instanceof SavingAccount) {
                totalBalance += ((SavingAccount) user).getTotalBillPaid();
            }
            else {
                System.out.println("Something went wrong");
                return 0;
            }
        }
        return totalBalance;
    }
    public static double totalInvestment()
    {
        double totalBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                totalBalance+=((CurrentAccount) user).getTotalInvestment();
            }
            else if(user instanceof StudentAccount) {
                totalBalance += ((StudentAccount) user).getTotalInvestment();
            }
            else if(user instanceof SavingAccount) {
                totalBalance += ((SavingAccount) user).getTotalInvestment();
            }
            else {
                System.out.println("Something went wrong");
                return 0;
            }
        }
        return totalBalance;
    }
    public static double totalLoanTaken()
    {
        double totalBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                totalBalance+=((CurrentAccount) user).getTotalLoanTaken();
            }
            else if(user instanceof StudentAccount) {
                totalBalance += ((StudentAccount) user).getTotalLoanTaken();
            }
            else if(user instanceof SavingAccount) {
                totalBalance += ((SavingAccount) user).getTotalLoanTaken();
            }
            else {
                System.out.println("Something went wrong");
                return 0;
            }
        }
        return totalBalance;
    }
    public static long totalTransactionsNumber()
    {
        long totalTransactionsNumber=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                totalTransactionsNumber+=((CurrentAccount) user).getTotalDepositedNumber();
                totalTransactionsNumber+=((CurrentAccount) user).getTotalWithdrawnNumber();
                totalTransactionsNumber+=((CurrentAccount) user).getTotalTransferredNumber();
                totalTransactionsNumber+=((CurrentAccount) user).getTotalBillPaidNumber();

            }
            else if(user instanceof StudentAccount) {
                totalTransactionsNumber += ((StudentAccount) user).getTotalDepositedNumber();
                totalTransactionsNumber += ((StudentAccount) user).getTotalWithdrawnNumber();
                totalTransactionsNumber += ((StudentAccount) user).getTotalTransferredNumber();
                totalTransactionsNumber += ((StudentAccount) user).getTotalBillPaidNumber();
            }
            else if(user instanceof SavingAccount) {
                totalTransactionsNumber += ((SavingAccount) user).getTotalDepositedNumber();
                totalTransactionsNumber += ((SavingAccount) user).getTotalWithdrawnNumber();
                totalTransactionsNumber += ((SavingAccount) user).getTotalTransferredNumber();
                totalTransactionsNumber += ((SavingAccount) user).getTotalBillPaidNumber();
            }
            else {
                System.out.println("Something went wrong");
                return 0;
            }

        }
        return totalTransactionsNumber;
    }
    public static int savingAccountUsers()
    {
        int savingAccountUsers=0;
        for(UserAccount user:userx)
        {
            if(user instanceof SavingAccount)
            {
                savingAccountUsers++;
            }
        }
        return savingAccountUsers;
    }
    public static int currentAccountUsers()
    {
        int currentAccountUsers=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                currentAccountUsers++;
            }
        }
        return currentAccountUsers;
    }
    public static int studentAccountUsers()
    {
        int studentAccountUsers=0;
        for(UserAccount user:userx)
        {
            if(user instanceof StudentAccount)
            {
                studentAccountUsers++;
            }
        }
        return studentAccountUsers;
    }
    public static double currentAccountBalance()
    {
        double currentAccountBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
            {
                currentAccountBalance+=user.getBalance();
            }
        }
        return currentAccountBalance;
    }
    public static double savingAccountBalance()
    {
        double savingAccountBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof SavingAccount)
            {
                savingAccountBalance+=user.getBalance();
            }
        }
        return savingAccountBalance;
    }
    public static double studentAccountBalance()
    {
        double studentAccountBalance=0;
        for(UserAccount user:userx)
        {
            if(user instanceof StudentAccount) {
                studentAccountBalance += user.getBalance();
            }
        }
        return studentAccountBalance;
    }
    public static int currentAccountTransactionCount()
    {
        int currentAccountTransactionCount=0;
        for (UserAccount user:userx)
        {
            if(user instanceof CurrentAccount)
                currentAccountTransactionCount+=((CurrentAccount) user).getTotalDepositedNumber()+((CurrentAccount) user).getTotalWithdrawnNumber()+((CurrentAccount) user).getTotalTransferredNumber()+((CurrentAccount) user).getTotalBillPaidNumber();
        }
        return currentAccountTransactionCount;
    }
    public static int savingAccountTransactionCount()
    {
        int savingAccountTransactionCount=0;
        for (UserAccount user:userx)
        {
            if(user instanceof SavingAccount)
                savingAccountTransactionCount+=((SavingAccount) user).getTotalDepositedNumber()+((SavingAccount) user).getTotalWithdrawnNumber()+((SavingAccount) user).getTotalTransferredNumber()+((SavingAccount) user).getTotalBillPaidNumber();
        }
        return savingAccountTransactionCount;
    }
    public static int studentAccountTransactionCount()
    {
        int studentAccountTransactionCount=0;
        for (UserAccount user:userx)
        {
            if(user instanceof StudentAccount)
                studentAccountTransactionCount+=((StudentAccount) user).getTotalDepositedNumber()+((StudentAccount) user).getTotalWithdrawnNumber()+((StudentAccount) user).getTotalTransferredNumber()+((StudentAccount) user).getTotalBillPaidNumber();
        }
        return studentAccountTransactionCount;
    }
}

