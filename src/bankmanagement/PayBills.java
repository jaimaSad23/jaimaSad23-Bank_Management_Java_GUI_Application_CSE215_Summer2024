
package bankmanagement;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

public class PayBills implements Serializable {
    private ArrayList<String> billHistory;
    private static final long serialVersionUID = 1L;
    PayBills()
    {
        billHistory = new ArrayList<>();
    }
    public void payWaterBill(double amount,String accountNumber)
    {
        LocalTime time = LocalTime.now();
        billHistory.add("Water Bill paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }
    public void payElectricityBill(double amount,String accountNumber)
    {
        LocalTime time = LocalTime.now();
        billHistory.add("Electricity Bill paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }

    public void payGasBill(double amount,String accountNumber)
    {

        String timeStamp = LocalDateTime.now().toString();
        billHistory.add("Gas Bill paid at " + timeStamp + " - Amount: " + amount+" to Account : "+accountNumber);
    }
    public void payInternetBill(double amount,String accountNumber)
    {
        String time = LocalDateTime.now().toString();
        billHistory.add("Internet Bill paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }
    public void payPhoneBill(double amount,String accountNumber)
    {
        String time = LocalDateTime.now().toString();
        billHistory.add("Phone Bill paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }
    public void payTutionFee(double amount,String accountNumber)
    {
        String time = LocalDateTime.now().toString();
        billHistory.add("Tution Fee paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }
    public void payTax(double amount,String accountNumber)
    {
        String time = LocalDateTime.now().toString();
        billHistory.add("Tax paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }
    public void payInsurance(double amount,String accountNumber)
    {
        String time = LocalDateTime.now().toString();
        billHistory.add("Insurance paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }
    public void payRent(double amount,String accountNumber)
    {
        String time = LocalDateTime.now().toString();
        billHistory.add("Rent paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }
    public void payMedicalBill(double amount,String accountNumber)
    {
        String time = LocalDateTime.now().toString();
        billHistory.add("Medical Bill paid at " + time + " - Amount: " + amount+" to Account : "+accountNumber);
    }

    public ArrayList<String> getBillHistory()
    {
        return billHistory;
    }
    

}
