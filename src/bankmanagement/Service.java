
package bankmanagement;

public interface Service {

    public void handleLoanRequest(long accountNumber);
    public void pushNotification(long accountNumber,String notification);
    public void pushNotificationToAll(String notification);
    public void viewUserDetails(long accountNumber);
    public void viewAllUsers();
    public void viewAccountAsset(long accountNumber);
    public void addMoney(long accountNumber, double amount);
    public void deductMoney(long accountNumber, double amount);
    public void suspendAccount(long accountNumber);
    public void resumeAccount(long accountNumber);
    public void deleteAccount(long accountNumber);
    public void viewFeedback(long accountNumber);
    public void viewFeedbackALl();
}
