
package bankmanagement;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
public class LoanManagement implements Serializable {

    private double loanAmount;
    public double loanTakenAmount;
    public int loanTypeNumber;
    public String loanType;
    private boolean loanStatus=false;
    private boolean isLoanCleared = true;
    public double loanRate;
    private int accountType;
    public LocalDate loanDate;
    public  ArrayList<String> loanHistory= new ArrayList<>();
    public static final long serialVersionUID = 1L;


    public LoanManagement(int accountType) {
        this.accountType = accountType;

    }

    public ArrayList<String> getLoanHistory() {
        if(loanStatus==true)
        loanInterest();
        return loanHistory;
    }

    public double getLoanAmount() {
        loanInterest();
        return loanAmount;
    }
    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }
    public String getLoanType() {
        return loanType;
    }
    public void setLoanTypeNumber(int loanTypeNumber) {
        this.loanTypeNumber = loanTypeNumber;
    }

    public double getLoanRate()
    {
        return loanRate;
    }


    public void setLoanRate(double loanRate) {
        this.loanRate = loanRate;
    }
    public void setLoanStatus(boolean loanStatus) {
        this.loanStatus = loanStatus;
    }
    public boolean getLoanStatus() {
        return loanStatus;
    }
    private void setAccountType(int accountType)
        {
        this.accountType = accountType;
        }
    public boolean loanElligibility(double loanAmount,int choice)
    {
        if(accountType==2 && loanStatus==false && isLoanCleared==true ) {
            if(choice==1 && !(loanAmount >= 1000000 && loanAmount<= 2000000))
            {
                System.out.println("Loan Amount is not within the range");
                return false;
            }
            if(choice==1 && loanAmount >= 50000 && loanAmount<= 1000000)
            {

                return true;
            }
            if(choice ==2 && !(loanAmount >= 1000000 && loanAmount<= 2000000))
            {
                System.out.println("Loan Amount is not within the range");
                return false;
            }
            if(choice==2 && loanAmount >= 1000000 && loanAmount<= 2000000)
            {

                return true;
            }
            if (choice==3 && !(loanAmount >= 10000 && loanAmount<= 400000))
            {
                System.out.println("Loan Amount is not within the range");
                return false;
            }
            if (choice==3 && loanAmount >= 10000 && loanAmount<= 400000)
            {

                return true;

            }

        }
        if (accountType==1 && loanStatus==false && isLoanCleared==true) {
            if(choice==1 && !(loanAmount >= 10000 && loanAmount<= 500000))
            {
                System.out.println("Loan Amount is not within the range");
                return false;
            }
            if (choice==1 && loanAmount>= 10000 && loanAmount<= 500000) {
                return true;

            }
            if (choice==2 && !(loanAmount >= 500000 && loanAmount<= 1000000))
            {
                System.out.println("Loan Amount is not within the range");
                return false;
            }
            if (choice==2 && loanAmount>= 500000 && loanAmount<= 1000000) {

                return true;
            }
            if(choice==3 && !(loanAmount >= 50000 && loanAmount<= 500000))
            {
                System.out.println("Loan Amount is not within the range");
                return false;
            }
            if(choice==3 && loanAmount>=50000 && loanAmount<=500000)
            {

                return true;
            }

        }
        if(accountType==3 && loanStatus==false && isLoanCleared==true) {
            if (choice==1 && !(loanAmount >= 10000 && loanAmount <= 700000)) {
                System.out.println("Loan Amount is not within the range");
                return false;
            }
            if (choice==1 && loanAmount >= 10000 && loanAmount <= 700000) {

                return true;
            }
        }
        else
        {
            System.out.println("Loan has been Denied");
            if(loanStatus == true)
                System.out.println("Please Pay Current Loan first");
            return false;
        }

        return false;
    }
        public boolean loanRequest(double loanAmount,int choice)
        {
            if(accountType==2 && loanStatus==false && isLoanCleared==true ) {
                if(choice==1 && !(loanAmount >= 1000000 && loanAmount<= 2000000))
                {
                    System.out.println("Loan Amount is not within the range");
                    return false;
                }
                if(choice==1 && loanAmount >= 50000 && loanAmount<= 1000000)
                {
                    setLoanStatus(true);
                    this.loanAmount = loanAmount;
                    loanTakenAmount= loanAmount;
                    System.out.println("Loan has been Granted");
                    LocalDate currentDate = LocalDate.now();
                    loanHistory.add("\nLoan Amount :" + loanAmount + " Granted on " + currentDate);
                    loanTypeNumber = 1;
                    loanType = "Home Loan";
                    loanStatus = true;
                    isLoanCleared = false;
                    loanInterest();
                    loanRate = 0.10;
                    loanDate = currentDate;

                    return true;
                }
                if(choice ==2 && !(loanAmount >= 1000000 && loanAmount<= 2000000))
                {
                    System.out.println("Loan Amount is not within the range");
                    return false;
                }
                if(choice==2 && loanAmount >= 1000000 && loanAmount<= 2000000)
                {
                    setLoanStatus(true);
                    this.loanTakenAmount=loanAmount;
                    this.loanAmount = loanAmount;
                    System.out.println("Loan has been Granted");
                    LocalDate currentDate = LocalDate.now();
                    loanHistory.add("\nLoan Amount :" + loanAmount + " Granted on " + currentDate);
                    loanTypeNumber = 2;
                    loanType = "Business Loan";
                    loanStatus = true;
                    isLoanCleared = false;
                    loanRate = 0.10;
                    loanDate = currentDate;
                    loanInterest();
                    return true;
                }
                if (choice==3 && !(loanAmount >= 10000 && loanAmount<= 400000))
                {
                    System.out.println("Loan Amount is not within the range");
                    return false;
                }
                if (choice==3 && loanAmount >= 10000 && loanAmount<= 400000)
                {
                    setLoanStatus(true);
                    this.loanAmount = loanAmount;
                    this.loanTakenAmount = loanAmount;
                    System.out.println("Loan has been Granted");
                    LocalDate currentDate = LocalDate.now();
                    loanHistory.add("\nLoan Amount :" + loanAmount + " Granted on " + currentDate);
                    loanTypeNumber = 3;
                    loanType = "Investment Loan";
                    loanStatus = true;
                    isLoanCleared = false;
                    loanRate = 0.09;
                    loanDate = currentDate;
                    loanInterest();
                    return true;

                }

            }
            if (accountType==1 && loanStatus==false && isLoanCleared==true) {
                if(choice==1 && !(loanAmount >= 10000 && loanAmount<= 500000))
                {
                    System.out.println("Loan Amount is not within the range");
                    return false;
                }
                if (choice==1 && loanAmount>= 10000 && loanAmount<= 500000) {
                    setLoanStatus(true);
                    loanTakenAmount = loanAmount;
                    this.loanAmount = loanAmount;
                    System.out.println("Loan has been Granted");
                    LocalDate currentDate = LocalDate.now();
                    loanHistory.add("\nLoan Amount :" + loanAmount + " Granted on " + currentDate);
                    loanTypeNumber = 1;
                    loanType = "Personal Loan";
                    loanStatus = true;
                    isLoanCleared = false;
                    loanRate = 0.11;
                    loanDate = currentDate;
                    loanInterest();
                    return true;

                }
                if (choice==2 && !(loanAmount >= 500000 && loanAmount<= 1000000))
                {
                    System.out.println("Loan Amount is not within the range");
                    return false;
                }
                if (choice==2 && loanAmount>= 500000 && loanAmount<= 1000000) {
                    setLoanStatus(true);
                    loanTakenAmount = loanAmount;
                    this.loanAmount = loanAmount;
                    System.out.println("Loan has been Granted");
                    LocalDate currentDate = LocalDate.now();
                    loanHistory.add("\nLoan Amount :" + loanAmount + " Granted on " + currentDate);
                    loanTypeNumber = 2;
                    loanType = "Family Loan";
                    loanStatus = true;
                    isLoanCleared = false;
                    loanRate = 0.09;
                    loanDate = currentDate;
                    loanInterest();
                    return true;
                }
                if(choice==3 && !(loanAmount >= 50000 && loanAmount<= 500000))
                {
                    System.out.println("Loan Amount is not within the range");
                    return false;
                }
                if(choice==3 && loanAmount>=50000 && loanAmount<=500000)
                {
                    setLoanStatus(true);
                    loanTakenAmount = loanAmount;
                    this.loanAmount = loanAmount;
                    System.out.println("Loan has been Granted");
                    LocalDate currentDate = LocalDate.now();
                    loanHistory.add("\nLoan Amount :" + loanAmount + " Granted on " + currentDate);
                    loanTypeNumber = 3;
                    loanType = "Health Loan";
                    loanStatus = true;
                    isLoanCleared = false;
                    loanRate = 0.08;
                    loanDate = currentDate;
                    loanInterest();
                    return true;
                }

            }
            if(accountType==3 && loanStatus==false && isLoanCleared==true) {
                if (choice==1 && !(loanAmount >= 10000 && loanAmount <= 700000)) {
                    System.out.println("Loan Amount is not within the range");
                    return false;
                }
                if (choice==1 && loanAmount >= 10000 && loanAmount <= 700000) {
                    setLoanStatus(true);
                    loanTakenAmount = loanAmount;
                    this.loanAmount = loanAmount;
                    System.out.println("Loan has been Granted");
                    LocalDate currentDate = LocalDate.now();
                    loanHistory.add("\nLoan Amount :" + loanAmount + " Granted on " + currentDate);
                    loanTypeNumber = 1;
                    loanType = "Education loan";
                    loanStatus = true;
                    isLoanCleared = false;
                    loanRate = 0.08;
                    loanDate = currentDate;
                    loanInterest();
                    return true;
                }
            }
                else
                {
                    System.out.println("Loan has been Denied");
                    if(loanStatus == true)
                        System.out.println("Please Pay Current Loan first");
                    return false;
                }

            return false;
        }
        public void loanInterest()
        {
            LocalDate currentDate = LocalDate.now();
            if(loanDate!=null && currentDate.isAfter(loanDate.plusMonths(1)))
            {
                double interest = loanAmount * loanRate;
                String timeStamp = LocalDateTime.now().toString();
                loanHistory.add("\nInterest added : "+interest+" on :"+currentDate);
                loanAmount = loanAmount + interest;
                loanDate = currentDate;
            }
        }
       public boolean payLoan(double amount)
       {
           if(loanStatus==true)
           loanInterest();
           if(loanAmount>=amount && amount>0)
               {
                            loanAmount = loanAmount - amount;
                            String timeStamp = LocalDateTime.now().toString();
                            loanHistory.add("\nLoan Amount :"+amount+" Paid on "+timeStamp);
                   System.out.println("Loan amount paid successfully");
                            if(loanAmount==0)
                            {
                                setLoanStatus(false);
                                loanTypeNumber=0;
                                loanType = "No Loan";
                                isLoanCleared = true;
                                loanRate = 0;
                                loanDate=null;
                                loanHistory.add("\nLoan has been Cleared");
                                System.out.println("Loan has been Cleared");
                                loanTakenAmount = 0;

                            }
                            return true;
               }
           else {
               if(amount>loanAmount)
               {
                   System.out.println("Given Amount Is More Than You Need To Pay");

               }
               if (amount<=0)
               {
                   System.out.println("Invalid Amount");
               }
               return false;
           }
       }
       public void clearLoan()
       {
           if(loanStatus==true)
           {
               loanAmount=0;
               loanTypeNumber=0;
               loanType = "No Loan";
               isLoanCleared = true;
               loanRate = 0;
               loanDate=null;
           }
       }

}
