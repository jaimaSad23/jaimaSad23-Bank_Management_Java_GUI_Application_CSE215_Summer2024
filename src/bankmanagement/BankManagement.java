package bankmanagement;

public class BankManagement {
    public static void main(String[] args) {
        GuiIO.start();
        try {
            UserInterface.loadUsers();
            UserInterface.centerMenu();
            UserInterface.saveUsers();
        } catch (RuntimeException error) {
            GuiIO.showMessageDialog(null,"Unexpected application error: "+error.getClass().getSimpleName()+". Please reopen the application.","NS Bank",javax.swing.JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}
