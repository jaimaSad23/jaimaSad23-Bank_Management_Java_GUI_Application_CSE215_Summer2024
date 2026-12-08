
package bankmanagement;
import java.io.*;
import java.time.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import javax.swing.*;

public class CurrentAccount extends UserAccount implements Serializable {
    ArrayList<String> investmentHistory;
    Map<Integer,Double> loanReq = new LinkedHashMap<>();
    protected List<String> transactionHistory;
    ArrayList<String> loanNotification=new ArrayList<>();
    InvestOption investOptions;
    private static final long serialVersionUID = 1L;
   
    private static long accountNumber = 200000001;
    private static long userId=1;
    private final int accountTypeNumber = 2;
    public double getBalance(){ 
        return super.getBalance();
    }
    private String openingDate;
    private final double interestRate = 0.00;
    LoanManagement loanManagement;
    PayBills payBills;
    boolean isLoanRequested = false;
    private int currentDayTransactionCount;
    private double currentDayTransactionAmount;
    LocalDate lastTransactionDate;
    private double totalDeposited;
    private double totalWithdrawn;
    private double totalTransferred;
    private double totalInterest=0;
    private double totalBillPaid;
    private double totalInvestment;
    private double totalReievedInvestment;
    private double totalLoanTaken;
    private double totalDepositedNumber;
    private double totalWithdrawnNumber;
    private double totalTransferredNumber;
    private double totalInterestNumber=0;
    private double totalBillPaidNumber;
    private double totalInvestmentNumber;
    private double totalReievedInvestmentNumber;
    private double totalLoanTakenNumber;
    private double totalRecievedMoneyNumber;
    private double totalRecievedMoney;
    
    
    
    
     public List<String> getTransactionHistory() {
        return transactionHistory;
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

    public String getOpeningDate() {
        return openingDate;
    }

    public CurrentAccount(String name, String dateOfBirth, int age, String gender, String nationality, String city, String address, String phoneNumber, String email, long nationalIdNumber, String birthCertificateNumber,String password, int pin, String securityQuestion, String securityAnswer) {
        super(name, dateOfBirth, age, gender, nationality, city, address, phoneNumber, email, nationalIdNumber, birthCertificateNumber,password,pin, securityQuestion, securityAnswer);
        long[] staticValues = loadStaticValues();
        if(!(staticValues[0] == 0 && staticValues[1] == 0)) {
            accountNumber = staticValues[0];
            userId = staticValues[1];
        }
        super.setAccountNumber(accountNumber++);
        super.setUserId(userId++);
        super.setAccountStatus("Active");
        this.transactionHistory = new ArrayList<>();
        openingDate=LocalDate.now().toString();
        this.setAccountType( "Current Account");
        super.setAccountTypeNumber(2);
        saveStaticValues(accountNumber,userId);
        loanManagement=new LoanManagement(2);
        payBills = new PayBills();
        investOptions = new InvestOption();
        investmentHistory=new ArrayList<>();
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
        System.out.println("Interest rate : "+this.interestRate);
        System.out.println("There is no interest on Current Accounts");
        return futureBalance;
    }
    
    public void deposit(double amount) {
    resetTransactionCountIfNewDay();
    resetTransactionAmountIfNewDay();
    if(amount <= 0) {
         GuiIO.showMessageDialog(null,"Invalid amount!" , "Failed" , JOptionPane.ERROR_MESSAGE);
        return;
    }
   GuiIO.showMessageDialog(null,"Deposited : " + amount + " successfully" , "Success" , JOptionPane.INFORMATION_MESSAGE);
    super.setBalance(super.getBalance() + amount);
    String timeStamp = LocalDateTime.now().toString();
    this.transactionHistory.add("Deposited : "+timeStamp + " : " + amount);
    super.setTotalBalance(super.getTotalBalance() + amount);
    totalDepositedNumber += 1;
    totalDeposited += amount;
    currentDayTransactionCount += 1;
    currentDayTransactionAmount += amount;

}
    @Override
    public void withdraw(double amount) {
        resetTransactionCountIfNewDay();
        resetTransactionAmountIfNewDay();
        if(amount <= super.getBalance()) {
            super.setBalance(super.getBalance() - amount);
            String timeStamp = LocalDateTime.now().toString();
            this.transactionHistory.add("\nWithdrawn : " + timeStamp + " : " + amount);
            super.setTotalBalance(super.getTotalBalance() - amount);
            totalWithdrawnNumber += 1;
            totalWithdrawn += amount;
            currentDayTransactionCount += 1;
            currentDayTransactionAmount += amount;
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public void transferMoney(Object o, double amount) {
        if(amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        if(amount <= super.getBalance()) {
            System.out.println("Invalid amount.");
        }
        resetTransactionCountIfNewDay();
        resetTransactionAmountIfNewDay();
        if (!(o instanceof UserAccount)) {
            System.out.println("Invalid account type.");
            return;
        }
        UserAccount targetAccount = (UserAccount) o;
        if(amount <= super.getBalance()) {
            totalTransferredNumber += 1;
            totalTransferred += amount;
            currentDayTransactionCount += 1;
            currentDayTransactionAmount += amount;
            super.setBalance(super.getBalance() - amount);
            targetAccount.setBalance(targetAccount.getBalance() + amount);
            String timeStamp = LocalDateTime.now().toString();
            this.transactionHistory.add("Transferred : " + timeStamp + " : " + amount+" to :"+targetAccount.getUserId());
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
    }
    private static final String staticFileName = "staticValuesCurrent.dat";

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
            e.getMessage();
        }
        return staticValues;
    }
    public  boolean loanElligibility()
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
    public void requestLoan(double amount,int choice)
    {
        if(loanManagement.loanElligibility(amount,choice)){
            loanReq.put(choice,amount);
            System.out.println("Your request have been submitted successfully");
            isLoanRequested=true;
            loanNotification.add("A loan Amount of : "+amount+" has been requested succesfully on "+LocalDate.now());
        }

    }
    public void setLoan(double loanAmount,int choice)
    {
        if (loanManagement != null && loanManagement.loanRequest(loanAmount,choice))
        {
            this.setBalance(this.getBalance() + loanAmount);
            totalLoanTakenNumber += 1;
            totalLoanTaken += loanAmount;

        }
        else {System.out.println("Something Wrong");
        }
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
        if(loanManagement.getLoanStatus()==true)
        {
            if(loanManagement.payLoan(amount))
            {
                this.setBalance(this.getBalance() - amount);
            }
            else System.out.println("nah man");
        }
        else
            System.out.println("No Loan to pay" );
    }
    public void payBills(int choice,double amount,String accountNumber)
    {
        resetTransactionCountIfNewDay();
        resetTransactionAmountIfNewDay();
        boolean signal = false;

        if (this.getBalance() >= amount) {
            this.setBalance(this.getBalance() - amount);
            String timeStamp = LocalDateTime.now().toString();
            this.transactionHistory.add("Paid Bill : "+timeStamp + " : " + amount);
            System.out.println("Paid : "+ amount+" successfully");
            signal = true;
            currentDayTransactionCount += 1;
            currentDayTransactionAmount += amount;
            totalBillPaidNumber += 1;
            totalBillPaid += amount;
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
    public ArrayList<String> getLoanNotification()
    {
        return loanNotification;
    }
    public void setInvestment(double amount,int durationMonth)
    {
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
        System.out.println("**************************************");
        System.out.println("Requested Investment Amout : "+amount);
        System.out.println("Duration Month : "+durationMonth);
        System.out.println("Status : Failed");
        System.out.println("Reason : Insufficient balance");
        System.out.println();
        System.out.println("Please Deposit First");
        System.out.println();
    }
    public void recieveInvestment()
    {
        if(investOptions.isInvestment==false)
        {
            System.out.println("Investment not found");
            return;
        }
        double balance = investOptions.recieveMoney();
        if(balance == 0)
        {
            System.out.println("Time has not completed");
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
