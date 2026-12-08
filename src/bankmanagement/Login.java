package bankmanagement;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/** Login view shared by the customer and administrator workflows. */
public final class Login {
    private Login() { }
    static final class Credentials {
        final long accountNumber; final String password;
        Credentials(long accountNumber,String password) { this.accountNumber=accountNumber; this.password=password; }
    }
    private record LoginForm(JPanel panel,JTextField number,JPasswordField password) { }
    static Credentials prompt(boolean admin) {
        GuiIO.clear();
        LoginForm form=GuiIO.onEdt(() -> {
            JPanel panel=new JPanel(); panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS)); panel.setBorder(new EmptyBorder(12,14,12,14));
            panel.add(GuiIO.label("NS BANK  /  "+(admin?"ADMINISTRATION":"CUSTOMER ACCESS"),11,Font.BOLD,GuiIO.MUTED));
            panel.add(Box.createVerticalStrut(9));
            panel.add(GuiIO.label(admin?"Administrator login":"Account login",28,Font.BOLD,GuiIO.NAVY));
            panel.add(Box.createVerticalStrut(8)); panel.add(GuiIO.label("Enter your existing NS Bank credentials.",14,Font.PLAIN,GuiIO.MUTED));
            JTextField number=new JTextField(28); JPasswordField password=new JPasswordField(28);
            addField(panel,"Account number",number); addField(panel,"Password",password);
            return new LoginForm(panel,number,password);
        });
        while(true) {
            int r=GuiIO.confirmDialog(GuiIO.owner(),form.panel(),admin?"Admin login":"User login",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
            if(r!=JOptionPane.OK_OPTION) return null;
            try { return GuiIO.onEdt(() -> new Credentials(Long.parseLong(form.number().getText().trim()),new String(form.password().getPassword()))); }
            catch(NumberFormatException e) { GuiIO.messageDialog(GuiIO.owner(),"Enter a valid account number.","Invalid input",JOptionPane.ERROR_MESSAGE); }
        }
    }
    private static void addField(JPanel panel,String title,JTextField field) {
        panel.add(Box.createVerticalStrut(20)); panel.add(GuiIO.label(title,14,Font.BOLD,GuiIO.NAVY)); panel.add(Box.createVerticalStrut(7));
        GuiIO.styleField(field); field.setAlignmentX(Component.LEFT_ALIGNMENT); field.setMaximumSize(new Dimension(Integer.MAX_VALUE,42)); panel.add(field);
    }
    public static void main(String[] args) { BankManagement.main(args); }
}
