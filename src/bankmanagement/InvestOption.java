
package bankmanagement;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class InvestOption implements Serializable {
    double investmentAmount;
    double investmentRate;
    boolean isInvestment;
    LocalDate investmentDate;
    int investmentDurationMonth;
    private static final long serialVersionUID = 1L;

    InvestOption()
    {
    }
    public void setInvestmentAmount(double investmentAmount,int durationMonths) {
        if(investmentAmount>0)
        {

            if(durationMonths>0 && durationMonths<=12)
            {
                this.investmentRate=0.04;
            }
            else if (durationMonths>12 && durationMonths<=24)
            {
                this.investmentRate=0.05;
            } else if (durationMonths>24 && durationMonths<=36) {
                this.investmentRate=0.6;
            }
                else if(durationMonths>36)
                {
                    this.investmentRate=0.07;
                }
                else
            {
                System.out.println("Something went wrong");
                return;
            }
            this.investmentAmount=investmentAmount;
                this.isInvestment = true;
                this.investmentDate = LocalDate.now();
                this.investmentDurationMonth=durationMonths;
            }
        else
            System.out.println("Insufficient investment");

        }
        public double getInvestmentAmount() {
        return investmentAmount;
        }
        public double recieveMoney()
        {
            if(isInvestment == true && LocalDate.now().isAfter(this.investmentDate.plusMonths(this.investmentDurationMonth)))
            {
                double amount = this.investmentAmount+((this.investmentRate*investmentDurationMonth)*investmentAmount);
                this.investmentAmount=0;
                isInvestment = false;
                return amount;
            }
            else
            {
                System.out.println("************************");
            }
            return 0;
        }
       public double moneyToRecieve()
       {
           return investmentAmount+((this.investmentRate*investmentDurationMonth)*investmentAmount);
       }
    }
