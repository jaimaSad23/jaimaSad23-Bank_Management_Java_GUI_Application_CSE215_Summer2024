package bankmanagement;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.*;
import java.time.format.*;
import java.util.Locale;

/** Collects the same original account constructor inputs using a structured Swing form. */
public final class Register {
    private Register() { }
    static final class Details {
        String name,dateOfBirth,gender,nationality,city,address,phoneNumber,email,birthCertificateNumber,password,securityQuestion,securityAnswer;
        int age,pin,accountType; long nationalIdNumber;
    }
    static final class DateSelector extends JPanel {
        final JComboBox<String> day=new JComboBox<>(), month=new JComboBox<>(), year=new JComboBox<>();
        DateSelector(){
            super(new GridLayout(1,3,6,0)); setOpaque(false);
            day.setName("birth-day"); month.setName("birth-month"); year.setName("birth-year");
            month.addItem("Month"); for(Month m:Month.values())month.addItem(m.getDisplayName(java.time.format.TextStyle.SHORT,Locale.ENGLISH));
            year.addItem("Year"); for(int y=LocalDate.now().getYear();y>=1900;y--)year.addItem(String.valueOf(y));
            for(JComboBox<String> c:java.util.List.of(day,month,year)){GuiIO.styleCombo(c);add(c);}
            refreshDays(); month.addActionListener(e->refreshDays()); year.addActionListener(e->refreshDays());
        }
        private void refreshDays(){
            int selected=day.getSelectedIndex(); int m=month.getSelectedIndex(), y=year.getSelectedIndex();
            int max=m==0?31:YearMonth.of(y==0?2000:Integer.parseInt((String)year.getSelectedItem()),m).lengthOfMonth();
            day.removeAllItems(); day.addItem("Day"); for(int d=1;d<=max;d++)day.addItem(String.format(Locale.ROOT,"%02d",d));
            day.setSelectedIndex(selected>0&&selected<=max?selected:0);
        }
        String value(){
            if(day.getSelectedIndex()==0||month.getSelectedIndex()==0||year.getSelectedIndex()==0)throw new DateTimeException("Choose the day, month and year of birth.");
            LocalDate date=LocalDate.of(Integer.parseInt((String)year.getSelectedItem()),month.getSelectedIndex(),day.getSelectedIndex());
            if(date.isAfter(LocalDate.now()))throw new DateTimeException("Date of birth cannot be in the future.");
            return date.format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
    }
    private static JPanel section(String title,String subtitle){
        JPanel section=new JPanel();section.setLayout(new BoxLayout(section,BoxLayout.Y_AXIS));section.setBackground(GuiIO.WHITE);
        section.setBorder(new CompoundBorder(new LineBorder(GuiIO.LINE,1,true),new EmptyBorder(15,17,17,17)));
        section.setAlignmentX(Component.LEFT_ALIGNMENT);
        section.add(GuiIO.label(title,17,Font.BOLD,GuiIO.NAVY));section.add(Box.createVerticalStrut(4));section.add(GuiIO.label(subtitle,12,Font.PLAIN,GuiIO.MUTED));section.add(Box.createVerticalStrut(13));
        return section;
    }
    private static JPanel field(String title,JComponent component){
        JPanel p=new JPanel(new BorderLayout(0,5));p.setOpaque(false);p.add(GuiIO.label(title,13,Font.BOLD,GuiIO.NAVY),BorderLayout.NORTH);p.add(component,BorderLayout.CENTER);return p;
    }
    private static JPanel grid(){JPanel p=new JPanel(new GridLayout(0,2,14,12));p.setOpaque(false);p.setAlignmentX(Component.LEFT_ALIGNMENT);return p;}
    private record RegistrationForm(JPanel content,JTextField[] fields,DateSelector birth,JComboBox<String> gender,JComboBox<String> type) { }
    static Details prompt() {
        GuiIO.clear();
        RegistrationForm form=GuiIO.onEdt(() -> {
            String[] labels={"Full name","Date of birth","Age","Gender","Nationality","City","Address","Phone number","Email","National ID number","Birth certificate number","Password","PIN","Security question","Security answer"};
            JTextField[] fields=new JTextField[labels.length];
            JPanel content=new JPanel(new BorderLayout(0,14)); content.setBackground(GuiIO.WHITE);content.setBorder(new EmptyBorder(5,6,5,6));
            JPanel top=new JPanel();top.setOpaque(false);top.setLayout(new BoxLayout(top,BoxLayout.Y_AXIS));
            top.add(GuiIO.label("NS BANK  /  CUSTOMER ACCESS",11,Font.BOLD,GuiIO.MUTED));top.add(Box.createVerticalStrut(7));
            top.add(GuiIO.label("Create your bank account",26,Font.BOLD,GuiIO.NAVY));top.add(Box.createVerticalStrut(5));
            top.add(GuiIO.label("Enter your personal details and secure your account.",14,Font.PLAIN,GuiIO.MUTED));content.add(top,BorderLayout.NORTH);
            DateSelector birth=new DateSelector();
            JComboBox<String> gender=new JComboBox<>(new String[]{"Select gender","Male","Female","Other","Prefer not to say"});gender.setName("gender");GuiIO.styleCombo(gender);
            JComboBox<String> type=new JComboBox<>(new String[]{"Saving Account","Current Account","Student Account"});type.setName("account-type");GuiIO.styleCombo(type);
            for(int i=0;i<labels.length;i++)if(i!=1&&i!=3){fields[i]=(i==11||i==12||i==14)?new JPasswordField(20):new JTextField(20);fields[i].setName("register-"+i);GuiIO.styleField(fields[i]);}
            JPanel sections=new JPanel();sections.setLayout(new BoxLayout(sections,BoxLayout.Y_AXIS));sections.setBackground(GuiIO.BG);sections.setBorder(new EmptyBorder(2,2,2,8));
            JPanel personal=section("01  Personal information","Your identity and basic details");JPanel p=grid();
            p.add(field(labels[0],fields[0]));p.add(field(labels[1],birth));p.add(field(labels[2],fields[2]));p.add(field(labels[3],gender));p.add(field(labels[4],fields[4]));p.add(field(labels[5],fields[5]));personal.add(p);sections.add(personal);sections.add(Box.createVerticalStrut(12));
            JPanel contact=section("02  Contact & identification","Your address and identification documents");JPanel c=grid();for(int i=6;i<=10;i++)c.add(field(labels[i],fields[i]));c.add(field("Account type",type));contact.add(c);sections.add(contact);sections.add(Box.createVerticalStrut(12));
            JPanel security=section("03  Account security","Choose your password, PIN and recovery information");JPanel sec=grid();for(int i=11;i<15;i++)sec.add(field(labels[i],fields[i]));security.add(sec);sections.add(security);
            JScrollPane scroll=new JScrollPane(sections);scroll.setBorder(null);scroll.getVerticalScrollBar().setUnitIncrement(18);scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            Rectangle bounds=GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();scroll.setPreferredSize(new Dimension(Math.min(750,bounds.width-110),Math.min(510,Math.max(210,bounds.height-230))));content.add(scroll,BorderLayout.CENTER);
            return new RegistrationForm(content,fields,birth,gender,type);
        });
        while(true){
            int answer=GuiIO.optionDialog(GuiIO.owner(),form.content(),"Account registration",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE,new String[]{"Create account","Cancel"},"Create account");
            if(answer!=0)return null;
            try{
                Details d=GuiIO.onEdt(() -> {
                    JTextField[] fields=form.fields(); DateSelector birth=form.birth(); JComboBox<String> gender=form.gender(),type=form.type();
                    Details data=new Details();data.name=fields[0].getText();data.dateOfBirth=birth.value();data.age=Integer.parseInt(fields[2].getText().trim());
                    if(gender.getSelectedIndex()==0)throw new IllegalArgumentException("Please select a gender.");
                    data.gender=(String)gender.getSelectedItem();data.nationality=fields[4].getText();data.city=fields[5].getText();data.address=fields[6].getText();data.phoneNumber=fields[7].getText();data.email=fields[8].getText();data.nationalIdNumber=Long.parseLong(fields[9].getText().trim());data.birthCertificateNumber=fields[10].getText();data.password=fields[11].getText();data.pin=Integer.parseInt(fields[12].getText().trim());data.securityQuestion=fields[13].getText();data.securityAnswer=fields[14].getText();data.accountType=type.getSelectedIndex()+1;
                    return data;
                });
                String account=GuiIO.onEdt(() -> String.valueOf(form.type().getSelectedItem()));
                if(GuiIO.confirmDialog(GuiIO.owner(),"Create this "+account+"?","Confirm registration",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)return d;
            }catch(NumberFormatException e){GuiIO.messageDialog(GuiIO.owner(),"Age, National ID and PIN must be valid whole numbers.","Invalid input",JOptionPane.ERROR_MESSAGE);}
            catch(DateTimeException|IllegalArgumentException e){GuiIO.messageDialog(GuiIO.owner(),e.getMessage(),"Invalid input",JOptionPane.ERROR_MESSAGE);}
        }
    }
    public static void main(String[] args) { BankManagement.main(args); }
}
