
package bankmanagement;
import java.io.*;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;

public class StudentAccount extends UserAccount implements Serializable {
    public List<String> transactionHistory;
    ArrayList<String> loanNotification = new ArrayList<>();
    Map<Integer,Double> loanReq = new LinkedHashMap<>();
    InvestOption investOptions;
    ArrayList<String> investmentHistory;
    ArrayList<String> interestHistory;
    private static long accountNumber=300000001;
    private static long userId=1;
    private double interestRate;
    private final int accountTypeNumber = 3;
    private static final long serialVersionUID = 1L;
    PayBills payBills;

    private double totalDeposited;
    private double totalWithdrawn;
    private double totalTransferred;
    private double totalInterest;
    private double totalBillPaid;
    private double totalInvestment;
    private double totalReievedInvestment;
    private double totalLoanTaken;
    private double interestDue;
    public boolean isLoanRequested;
    LocalDate lastDueAdded = LocalDate.now();
    private double totalDepositedNumber;
    private double totalWithdrawnNumber;
    private double totalTransferredNumber;
    private double totalInterestNumber;
    private double totalBillPaidNumber;
    private double totalInvestmentNumber;
    private double totalReievedInvestmentNumber;
    private double totalLoanTakenNumber;
    private double totalRecievedMoneyNumber;
    private double totalRecievedMoney;
    private static final int MAX_TRANSACTIONS_PER_DAY = 5;
    private static final double MAX_TRANSACTIONS_AMOUNT_PER_DAY = 500000;
    private int currentDayTransactionCount;
    private LocalDate lastTransactionDate;
    private double currentDayTransactionAmount;
    private String openingDate;
    
    
    public List<String> getTransactionHistory() {
        return transactionHistory;
    }
    public PayBills getPayBills() {
        return payBills;
    }
    public ArrayList<String> getInterestHistory()
    {
        return interestHistory;
    }
    public ArrayList<String> getLoanNotification()
    {
        return loanNotification;
    }

   
    public void setTotalRecievedMoney(double totalRecievedMoney) {
        this.totalRecievedMoney = totalRecievedMoney;
    }
    public double getTotalRecievedMoney() {
        return totalRecievedMoney;
    }
    public void setTotalRecievedMoneyNumber(double totalRecievedMoneyNumber) {
        this.totalRecievedMoneyNumber = totalRecievedMoneyNumber;

    }

    public double getTotalRecievedMoneyNumber() {
        return totalRecievedMoneyNumber;
    }
   
    public double getTotalDeposited() {
        return totalDeposited;
    }

    public void setTotalDeposited(double totalDeposited) {
        this.totalDeposited = totalDeposited;
    }

    public double getTotalWithdrawn() {
        return totalWithdrawn;
    }

    public void setTotalWithdrawn(double totalWithdrawn) {
        this.totalWithdrawn = totalWithdrawn;
    }

    public double getTotalTransferred() {
        return totalTransferred;
    }

    public void setTotalTransferred(double totalTransferred) {
        this.totalTransferred = totalTransferred;
    }

    public double getTotalInterest() {
        return totalInterest;
    }

    public void setTotalInterest(double totalInterest) {
        this.totalInterest = totalInterest;
    }

    public double getTotalBillPaid() {
        return totalBillPaid;
    }

    public void setTotalBillPaid(double totalBillPaid) {
        this.totalBillPaid = totalBillPaid;
    }

    public double getTotalInvestment() {
        return totalInvestment;
    }

    public void setTotalInvestment(double totalInvestment) {
        this.totalInvestment = totalInvestment;
    }

    public double getTotalReievedInvestment() {
        return totalReievedInvestment;
    }

    public void setTotalReievedInvestment(double totalReievedInvestment) {
        this.totalReievedInvestment = totalReievedInvestment;
    }

    public double getTotalLoanTaken() {
        return totalLoanTaken;
    }

    public void setTotalLoanTaken(double totalLoanTaken) {
        this.totalLoanTaken = totalLoanTaken;
    }

    public double getTotalDepositedNumber() {
        return totalDepositedNumber;
    }

    public void setTotalDepositedNumber(double totalDepositedNumber) {
        this.totalDepositedNumber = totalDepositedNumber;
    }

    public double getTotalWithdrawnNumber() {
        return totalWithdrawnNumber;
    }

    public void setTotalWithdrawnNumber(double totalWithdrawnNumber) {
        this.totalWithdrawnNumber = totalWithdrawnNumber;
    }

    public double getTotalTransferredNumber() {
        return totalTransferredNumber;
    }

    public void setTotalTransferredNumber(double totalTransferredNumber) {
        this.totalTransferredNumber = totalTransferredNumber;
    }

    public double getTotalInterestNumber() {
        return totalInterestNumber;
    }

    public void setTotalInterestNumber(double totalInterestNumber) {
        this.totalInterestNumber = totalInterestNumber;
    }

    public double getTotalBillPaidNumber() {
        return totalBillPaidNumber;
    }

    public void setTotalBillPaidNumber(double totalBillPaidNumber) {
        this.totalBillPaidNumber = totalBillPaidNumber;
    }

    public double getTotalInvestmentNumber() {
        return totalInvestmentNumber;
    }

    public void setTotalInvestmentNumber(double totalInvestmentNumber) {
        this.totalInvestmentNumber = totalInvestmentNumber;
    }

    public double getTotalReievedInvestmentNumber() {
        return totalReievedInvestmentNumber;
    }

    public void setTotalReievedInvestmentNumber(double totalReievedInvestmentNumber) {
        this.totalReievedInvestmentNumber = totalReievedInvestmentNumber;
    }

    public double getTotalLoanTakenNumber() {
        return totalLoanTakenNumber;
    }

    public void setTotalLoanTakenNumber(double totalLoanTakenNumber) {
        this.totalLoanTakenNumber = totalLoanTakenNumber;
    }

    public double getInterestRate() {
        return interestRate;
    }
    public double getBalance() {
        addInterest();
        return super.getBalance();
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    
    public String getOpeningDate() {
        return openingDate;
    }
    private double trnsactionLimit;

    public double getTransactionLimit() {
        return trnsactionLimit;
    }
    private LocalDate lastInterestAdded;

    public LocalDate getLastInterestAdded() {
        return lastInterestAdded;
    }

    public void setLastInterestAdded(LocalDate lastInterestAdded) {
        this.lastInterestAdded = lastInterestAdded;
    }
    

    public StudentAccount(String name, String dateOfBirth, int age, String gender, String nationality, String city, String address, String phoneNumber, String email, long nationalIdNumber, String birthCertificateNumber,String password, int pin, String securityQuestion, String securityAnswer) {
        super(name, dateOfBirth, age, gender, nationality, city, address, phoneNumber, email, nationalIdNumber, birthCertificateNumber, password, pin, securityQuestion, securityAnswer);
        long[] staticValues = loadStaticValues();
        if (!(staticValues[0] == 0 && staticValues[1] == 0)) {

        accountNumber = staticValues[0];
        userId = staticValues[1];
    }
        super.setAccountNumber(accountNumber++);
        super.setUserId(userId++);
        super.setAccountStatus("Active");
        this.transactionHistory = new ArrayList<>();
        lastInterestAdded = LocalDate.now();
        this.interestRate = 0.05;
        openingDate=LocalDate.now().toString();
        this.setAccountType("Student Account");
        super.setAccountTypeNumber(3);
        saveStaticValues(accountNumber,userId);
        loanManagement = new LoanManagement(3);
        payBills = new PayBills();
        investOptions=new InvestOption();
        investmentHistory=new ArrayList<>();
        interestHistory=new ArrayList<>();
    }
    private void resetTransactionCountIfNewDay() {
        LocalDate today = LocalDate.now();
        if (!today.equals(lastTransactionDate)) {
            lastTransactionDate = today;
            currentDayTransactionCount = 0;
            resetTransactionAmountIfNewDay();
        }
    }
    private void resetTransactionAmountIfNewDay() {
        LocalDate today = LocalDate.now();
        if (!today.equals(lastTransactionDate)) {
            lastTransactionDate = today;
            currentDayTransactionAmount = 0;
        }
    }
     public double calculateFutureBalance(int months) {
        double futureBalance = super.getBalance();
        for (int i = 0; i < months; i++) {
            futureBalance += futureBalance * interestRate;
        }
        System.out.println("Current Balance :"+this.getBalance());
        System.out.println("Interest rate : "+((this.interestRate)*100)+"% per month");
        System.out.println("Future Balance after " + months + " months: " + futureBalance);
        return futureBalance;
    }
    public int getCurrentDayTransactionCount() {
        return currentDayTransactionCount;
    }
    public double getCurrentDayTransactionAmount() {
        return currentDayTransactionAmount;
    }
    public static int getMaxTransactionPerDay()
    {
        return MAX_TRANSACTIONS_PER_DAY;
    }
    public static double getMaxTransactionsAmountPerDay()
    {
        return MAX_TRANSACTIONS_AMOUNT_PER_DAY;
    }
    @Override

public void deposit(double amount) {
    addInterest();
    if(amount <= 0) {
        
        GuiIO.showMessageDialog(null,"Invalid amount!" , "Failed" , JOptionPane.ERROR_MESSAGE);
        return;
    }

    resetTransactionCountIfNewDay();
    resetTransactionAmountIfNewDay();
    if (currentDayTransactionCount >= MAX_TRANSACTIONS_PER_DAY) {
        
        GuiIO.showMessageDialog(null,"Transaction limit reached for the day!" , "Failed" , JOptionPane.ERROR_MESSAGE);
        return;
    }
    if(currentDayTransactionAmount + amount > MAX_TRANSACTIONS_AMOUNT_PER_DAY) {
        
        GuiIO.showMessageDialog(null,"Transaction amount limit reached for the day!" , "Failed" , JOptionPane.ERROR_MESSAGE);
        return;
    }
    if(amount <= 0) {
        
        GuiIO.showMessageDialog(null,"Invalid amount!" , "Failed" , JOptionPane.ERROR_MESSAGE);
        
        return;
    }
    else{
    GuiIO.showMessageDialog(null,"Deposited : " + amount + " successfully" , "Success" , JOptionPane.INFORMATION_MESSAGE);
    currentDayTransactionAmount += amount;
    currentDayTransactionCount++;
    String timeStamp = LocalDateTime.now().toString();
    this.transactionHistory.add("Deposited : "+timeStamp + " : " + amount);
    super.setBalance(super.getBalance() + amount);
    super.setTotalBalance(super.getTotalBalance() + amount);
    totalDepositedNumber += 1;
    totalDeposited += amount;
    }

}
    public void addInterest() {
        LocalDate currentDate = LocalDate.now();
        if (currentDate.isAfter(lastDueAdded.plusDays(1))) {
            long daysDifference = ChronoUnit.DAYS.between(lastDueAdded, currentDate);
            double interest = 0;
            double totalInterestToAdd = 0;
            double balance = super.getBalance();
            for (int i = 0; i < daysDifference; i++) {
                interest = balance * (interestRate / 30);
                balance += interest;
                totalInterestToAdd += interest;
            }
            interestDue += totalInterestToAdd;
            lastDueAdded = currentDate;

            if (currentDate.isAfter(lastInterestAdded.plusMonths(1))) {
                System.out.println("came here too");
                double interestToAddInAccount = interestDue;
                String timeStamp = LocalDateTime.now().toString();
                transactionHistory.add("Interest added : " + interestToAddInAccount + " on :" + currentDate);
                interestHistory.add("Interest added : " + interestToAddInAccount + " on :" + currentDate);
                lastInterestAdded = currentDate;
                super.setBalance(super.getBalance() + interestDue);
                super.setTotalBalance(super.getTotalBalance() + interestDue);
                totalInterest += interestToAddInAccount;
                totalInterestNumber += 1;
                interestDue = 0;

            }
        }
    }

    @Override
    public void withdraw(double amount) {
        addInterest();
        if(amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        if(amount>super.getTotalBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }
        resetTransactionCountIfNewDay();
        resetTransactionAmountIfNewDay();
        if (currentDayTransactionCount >= MAX_TRANSACTIONS_PER_DAY) {
            System.out.println("Transaction limit reached for the day.");
            return;
        }
        if(currentDayTransactionAmount + amount > MAX_TRANSACTIONS_AMOUNT_PER_DAY) {
            System.out.println("Transaction amount limit reached for the day.");
            return;
        }
        if(amount <= super.getBalance()) {
            currentDayTransactionAmount += amount;
            currentDayTransactionCount++;
            String timeStamp = LocalDateTime.now().toString();
            this.transactionHistory.add("\nWithdrawn : " + timeStamp + " : " + amount);
            super.setBalance(super.getBalance() - amount);
            super.setTotalBalance(super.getTotalBalance() - amount);
            totalWithdrawnNumber += 1;
            totalWithdrawn += amount;
        }
        else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public void transferMoney(Object o, double amount) {
        addInterest();
        if(amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        if(amount>super.getTotalBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }
        if (!(o instanceof UserAccount)) {
            System.out.println("Invalid account type.");
            return;
        }
        UserAccount targetAccount = (UserAccount) o;
        resetTransactionCountIfNewDay();
        if (currentDayTransactionCount >= MAX_TRANSACTIONS_PER_DAY) {
            System.out.println("Transaction limit reached for the day.");
            return;
        }
        if(currentDayTransactionAmount + amount > MAX_TRANSACTIONS_AMOUNT_PER_DAY) {
            System.out.println("Transaction amount limit reached for the day.");
            return;
        }
        if(amount <= super.getBalance()) {
            currentDayTransactionAmount += amount;
            currentDayTransactionCount++;
            totalTransferredNumber += 1;
            totalTransferred += amount;
            super.setBalance(super.getBalance() - amount);
            targetAccount.setBalance(targetAccount.getBalance() + amount);
            String timeStamp = LocalDateTime.now().toString();
            this.transactionHistory.add("\nTransferred : " + timeStamp + " : " + amount+" to :"+targetAccount.getAccountNumber());
            if (targetAccount instanceof SavingAccount) {
                SavingAccount savingAccount = (SavingAccount) targetAccount;
                savingAccount.setTotalRecievedMoneyNumber(savingAccount.getTotalRecievedMoneyNumber() + 1);
                savingAccount.setTotalRecievedMoney(savingAccount.getTotalRecievedMoney() + amount);
                ((SavingAccount) targetAccount).transactionHistory.add("\nReceived : " + timeStamp + " : " + amount+" from :"+super.getAccountNumber());
            }
            if (targetAccount instanceof CurrentAccount) {
                CurrentAccount currentAccount = (CurrentAccount) targetAccount;
                currentAccount.setTotalRecievedMoneyNumber(currentAccount.getTotalRecievedMoneyNumber() + 1);
                currentAccount.setTotalRecievedMoney(currentAccount.getTotalRecievedMoney() + amount);

                ((CurrentAccount) targetAccount).transactionHistory.add("\nReceived : " + timeStamp + " : " + amount+" from :"+super.getAccountNumber());
            }
            if (targetAccount instanceof StudentAccount) {
                StudentAccount studentAccount = (StudentAccount) targetAccount;
                studentAccount.setTotalRecievedMoneyNumber(studentAccount.getTotalRecievedMoneyNumber() + 1);
                studentAccount.setTotalRecievedMoney(studentAccount.getTotalRecievedMoney() + amount);
                ((StudentAccount) targetAccount).transactionHistory.add("\nReceived : " + timeStamp + " : " + amount+" from :"+super.getAccountNumber());
            }

        }
        else
            System.out.println("Insufficient balance.");
    }



    private static final String staticFileName = "staticValuesStudent.dat";

    public static void saveStaticValues(long accountNumber, long userId) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(staticFileName))) {
            out.writeLong(accountNumber);
            out.writeLong(userId);
        } catch (IOException e) {
            System.out.println("Error saving static values: " + e.getMessage());
        }
    }

    public static long[] loadStaticValues() {
        long[] staticValues = new long[2];
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(staticFileName))) {
            staticValues[0] = in.readLong();
            staticValues[1] = in.readLong();

        } catch (IOException e) {
            System.out.println("Error loading static values: " + e.getMessage());
        }
        return staticValues;
    }
    public boolean loanElligibility()
    {
        if(isLoanRequested==true)
        {
            System.out.println("You have a request pending already");
            return false;
        }
        else if(loanManagement.getLoanStatus()==true)
        {
            System.out.println("You have a existing loan Already (pay it first )");
            return false;
        }
        else
            return true;
    }
    public void setLoan(double loanAmount,int choice)
    {
        if (loanManagement != null && loanManagement.loanRequest(loanAmount,choice))
        {
            this.setBalance(this.getBalance() + loanAmount);
            totalLoanTakenNumber += 1;
            totalLoanTaken += loanAmount;
        }
        else System.out.println("Something Wrong");
    }
    public ArrayList<String> loanHistory()
    {
        return loanManagement != null ? loanManagement.getLoanHistory() : new ArrayList<>();
    }
    public double getLoanBalance()
    {
        return loanManagement != null ? loanManagement.getLoanAmount() : 0.0;
    }
    public void payLoan(double amount)
    {
        addInterest();
        if(loanManagement.getLoanStatus()==true)
        {
            if(loanManagement.payLoan(amount))
            {
                this.setBalance(this.getBalance() - amount);
                System.out.println("Paid : "+ amount+" successfully");
                return;
            }
            else System.out.println("nah man");
        }
        else
            System.out.println("No Loan to pay" );
    }
    public void requestLoan(double amount,int choice)
    {
        if(loanManagement.loanElligibility(amount,choice)){
            loanReq.put(choice,amount);
            System.out.println("Your request have been submitted successfully");
            loanNotification.add("A loan Amount of : "+amount+" has been requested succesfully on "+LocalDate.now());
            isLoanRequested=true;
        }

    }
    public void payBills(int choice,double amount,String accountNumber)
    {
        addInterest();
        boolean signal = false;
        resetTransactionCountIfNewDay();
        resetTransactionAmountIfNewDay();
        addInterest();
        resetTransactionCountIfNewDay();
        resetTransactionAmountIfNewDay();
        if (currentDayTransactionCount >= MAX_TRANSACTIONS_PER_DAY) {
            System.out.println("Transaction limit reached for the day.");
            return;
        }
        if(currentDayTransactionAmount + amount > MAX_TRANSACTIONS_AMOUNT_PER_DAY) {
            System.out.println("Transaction amount limit reached for the day.");
            return;
        }
        if (this.getBalance() >= amount) {
            currentDayTransactionAmount += amount;
            currentDayTransactionCount++;
            totalBillPaidNumber += 1;
            totalBillPaid += amount;
            this.setBalance(this.getBalance() - amount);
            String timeStamp = LocalDateTime.now().toString();
            this.transactionHistory.add("Paid Bill : "+timeStamp + " : " + amount);
            System.out.println("Paid : "+ amount+" successfully");
            signal = true;
        }
        if(signal == false)
        {
            System.out.println("Insufficient balance.");
            return;
        }
        switch (choice)
        {
            case 1:
                payBills.payElectricityBill(amount,accountNumber);
                break;
            case 2:
                payBills.payWaterBill(amount,accountNumber);
                break;
            case 3:
                payBills.payPhoneBill(amount,accountNumber);
                break;
            case 4:
                payBills.payInternetBill(amount,accountNumber);
                break;
            case 5:
                payBills.payGasBill(amount,accountNumber);
                break;
            case 6:
                payBills.payTutionFee(amount,accountNumber);
                break;
            case 7:
                payBills.payMedicalBill(amount,accountNumber);
                break;
            case 8:
                payBills.payInsurance(amount,accountNumber);
                break;
            case 9:
                payBills.payRent(amount,accountNumber);
                break;
            case 10:
                payBills.payMedicalBill(amount,accountNumber);
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

    }
    public ArrayList<String> getPayBillHistory()
    {
        return payBills.getBillHistory();
    }
    public void setInvestment(double amount,int durationMonth)
    {
        addInterest();

        if(investOptions.isInvestment==true)
        {
            System.out.println("You have invested already..Let it mature first");
            return;
        }
        if(amount <= 0)
        {
            System.out.println("Invalid amount");
            return;
        }
        if(durationMonth <= 0){
            System.out.println("Invalid duration");
            return;
        }
        if(this.getBalance() >= amount && durationMonth > 0 && amount > 0) {
            investOptions.setInvestmentAmount(amount,durationMonth);
            this.setBalance(this.getBalance() - amount);
            this.investmentHistory.add("Investment : " +amount+"for duration month : " + durationMonth+" is added on "+LocalDate.now());
            this.transactionHistory.add("Invested Amount : "+amount +" on "+LocalDate.now());
            totalInvestment += amount;
            totalInvestmentNumber += 1;
            investOptions.isInvestment = true;
            System.out.println("**************************************");
            System.out.println("Requested Investment Amout : "+amount);
            System.out.println("Duration Month : "+durationMonth);
            System.out.println("Status : Successfull");
            System.out.println();
            System.out.println("Invested Amount : "+amount+" on "+LocalDate.now()+" successfully");
            System.out.println();

        }
        else {
            System.out.println("**************************************");
            System.out.println("Requested Investment Amout : " + amount);
            System.out.println("Duration Month : " + durationMonth);
            System.out.println("Status : Failed");
            System.out.println("Reason : Insufficient balance");
            System.out.println();
            System.out.println("Please Deposit First");
            System.out.println();
        }
    }
    public void recieveInvestment()
    {
        addInterest();
        if(investOptions.isInvestment==false)
        {
            System.out.println("Investment not found");
            return;
        }
        double balance = investOptions.recieveMoney();
        if(balance == 0)
        {
            System.out.println("Time has not completed");
            System.out.println("Wait Patiently");
        }

        else
        {
            this.setBalance(this.getBalance() + balance);
            System.out.println("Recieved Investment : "+balance+" successfully");
            transactionHistory.add("Recieved Investment : "+balance+" on "+LocalDate.now()+"");
            this.investmentHistory.add("Recieved Investment : "+balance+" on "+LocalDate.now()+" ");
            totalReievedInvestment += balance;
            totalReievedInvestmentNumber += 1;
            investOptions.isInvestment = false;
        }
    }
    public ArrayList<String> getInvestmentHistory()
    {
        return investmentHistory;
    }
    public boolean investStatus()
    {
        return investOptions.isInvestment;
    }
    public double investedAmount()
    {
        return investOptions.getInvestmentAmount();

    }
    public int investdDuration()
    {
        return investOptions.investmentDurationMonth;
    }
   public LocalDate getInvestingDate()
    {
        return investOptions.investmentDate;
    }
    public double investedInterest()
    {
        return investOptions.investmentRate*100;
    }
    public double recieveInvestmentAmount()
    {
        return investOptions.moneyToRecieve();
    }
    public LocalDate recievInvestmentDate()
    {
        return investOptions.investmentDate.plusMonths(investOptions.investmentDurationMonth);
    }
    public boolean getLoanStatus()
    {
        return loanManagement.getLoanStatus();
    }
    public double getLoanAmount()
    {
        return loanManagement.getLoanAmount();
    }
    public int getLoanTypeNumber()
    {
        return loanManagement.loanTypeNumber;
    }
    public String getLoanType()
    {
        return loanManagement.loanType;
    }
    public double loanRate()
    {
        return loanManagement.loanRate;
    }
    public LocalDate getLoanDate()
    {
        return loanManagement.loanDate;
    }
    public double loanTakenAmount()
    {
        return loanManagement.loanTakenAmount;
    }

}

