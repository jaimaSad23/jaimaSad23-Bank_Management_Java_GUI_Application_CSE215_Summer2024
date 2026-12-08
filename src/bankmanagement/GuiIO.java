package bankmanagement;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.geom.RoundRectangle2D;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.*;
import java.util.regex.*;

/** Swing presentation layer. The existing banking operations execute sequentially
 * on the workflow thread; all Swing components are created/updated on the EDT. */
final class GuiIO {
    static final Color NAVY = new Color(0x0A1931), BLUE = new Color(0x16375C),
        INK = new Color(0x172B4D), MUTED = new Color(0x52647D), WHITE = Color.WHITE,
        BG = new Color(0xF4F7FB), LINE = new Color(0xDDE5EF);
    private static final Font BODY = new Font("SansSerif", Font.PLAIN, 14);
    private static final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    private static JFrame frame;
    private static JOptionPane activePane; // EDT only
    private static boolean menuReady; // EDT only
    private static String scope = "Banking workspace";
    private static String screen = "Welcome to NS Bank";
    private static final Pattern OPTION = Pattern.compile("^\\s*(\\d{1,2})\\.\\s*(.+)$");
    private static final Pattern ANSI = Pattern.compile("\\u001B\\[[0-9;]*m");
    static final class Cancelled extends RuntimeException { }
    private GuiIO() {}

    static void start() {
        // Existing model classes still publish messages through System.out; capture
        // those messages for display in the report panel rather than a console.
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        onEdt(() -> {
            try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
            catch (Exception ignored) { }
            for (String key : new String[]{"Label.font","Button.font","TextField.font","PasswordField.font","TextArea.font","OptionPane.messageFont","OptionPane.buttonFont","ComboBox.font","RadioButton.font"}) UIManager.put(key,BODY);
            UIManager.put("Panel.background", WHITE);
            UIManager.put("OptionPane.background", WHITE);
            UIManager.put("OptionPane.messageForeground", INK);
            UIManager.put("Label.foreground", INK);
            UIManager.put("Button.background", BLUE);
            UIManager.put("Button.foreground", WHITE);
            UIManager.put("Button.select", NAVY);
            UIManager.put("TextField.background", WHITE);
            UIManager.put("TextField.foreground", INK);
            UIManager.put("PasswordField.foreground", INK);
            UIManager.put("TextArea.foreground", INK);
            UIManager.put("ComboBox.background", WHITE);
            UIManager.put("ComboBox.foreground", INK);
            UIManager.put("ScrollPane.background", WHITE);
            UIManager.put("Focus.color", new Color(0x7CA2D3));
            UIManager.put("OptionPane.border", new EmptyBorder(18,20,16,20));
            UIManager.put("OptionPane.buttonPadding", 12);
            UIManager.put("OptionPane.messageAreaBorder", new EmptyBorder(4,4,12,4));
            UIManager.put("Button.margin", new Insets(9,22,9,22));
            UIManager.put("ComboBox.selectionBackground", BLUE);
            UIManager.put("ComboBox.selectionForeground", WHITE);
            UIManager.put("TextField.caretForeground", NAVY);
            UIManager.put("TextField.selectionBackground", new Color(0xD4E4F5));
            frame = new JFrame("NS Bank | Management System");
            frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
            frame.addWindowListener(new WindowAdapter() {
                @Override public void windowClosing(WindowEvent e) {
                    if(activePane!=null) { activePane.setValue(JOptionPane.CLOSED_OPTION); return; }
                    if(!menuReady) return; // a workflow transition is already in progress
                    openDialog("Close NS Bank?","Exit",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,null,null)
                        .thenAccept(answer->{if(answer==JOptionPane.YES_OPTION) System.exit(0);});
                }
            });
            Rectangle bounds = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
            frame.setSize(Math.min(1150,bounds.width),Math.min(760,bounds.height));
            frame.setMinimumSize(new Dimension(Math.min(760,bounds.width),Math.min(520,bounds.height)));
            frame.setLocationRelativeTo(null);
            return null;
        });
    }
    static <T> T onEdt(Callable<T> task) {
        if (SwingUtilities.isEventDispatchThread()) {
            try { return task.call(); } catch (RuntimeException e) { throw e; } catch (Exception e) { throw new IllegalStateException(e); }
        }
        FutureTask<T> job = new FutureTask<>(task);
        SwingUtilities.invokeLater(job);
        try { return job.get(); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new Cancelled(); }
        catch (ExecutionException e) { if(e.getCause() instanceof RuntimeException) throw (RuntimeException)e.getCause(); throw new IllegalStateException(e.getCause()); }
    }
    private static <T> T await(CompletableFuture<T> response) {
        if(SwingUtilities.isEventDispatchThread()) throw new IllegalStateException("The GUI must not wait for a response on the EDT");
        try { return response.get(); }
        catch(InterruptedException e) { Thread.currentThread().interrupt(); throw new Cancelled(); }
        catch(ExecutionException e) { if(e.getCause() instanceof RuntimeException) throw (RuntimeException)e.getCause(); throw new IllegalStateException(e.getCause()); }
    }
    static String clean(String text) {
        return ANSI.matcher(text).replaceAll("").replace("\033", "").replace("@@NS_MENU@@", "");
    }
    static String take() {
        synchronized(buffer) {
            String text=buffer.toString(StandardCharsets.UTF_8);
            buffer.reset();
            return text.replace("\r\n","\n").replace('\r','\n');
        }
    }
    static void clear() { take(); }
    static JFrame owner() { return frame; }
    static void markMenu() { System.out.println("\n@@NS_MENU@@"); }
    static void scope(String name) { scope=name; }
    static String tidy(String text) {
        return clean(text).replaceAll("(?m)^\\s*\\*{4,}\\s*$", "")
            .replaceAll("(?m)^\\s*\\.{1,8}\\s*$", "")
            .replaceAll("\\n{3,}","\n\n").trim();
    }
    static String pretty(String s) {
        s=s.trim().replace("BankTransaction","Bank Transactions").replace("FeedBacks","Feedbacks")
            .replace("FeedBack","Feedback").replace("ALl","All").replace("Recieve","Receive")
            .replace("Tansaction","Transaction").replace("Tution","Tuition").replace("Forget Password","Forgot Password")
            .replace("Go Back <-","Back").replace("Go Back","Back").replace("Log In","Log in");
        if(!s.isEmpty()) s=Character.toUpperCase(s.charAt(0))+s.substring(1);
        return s;
    }
    static final class Choice {
        final int value; final String text; final String detail;
        Choice(int value,String text,String detail) { this.value=value; this.text=pretty(text); this.detail=detail; }
    }
    /** Adapt the original numbered menu declarations to buttons. No menu number
     * is typed by the user; the returned ID is the original switch-case ID. */
    static int choiceFromOutput(String raw) {
        int marker=raw.lastIndexOf("@@NS_MENU@@");
        String before=marker<0?"":raw.substring(0,marker);
        if(marker>=0) raw=raw.substring(marker+11);
        String[] lines=clean(raw).split("\n",-1);
        int first=-1,last=-1;
        List<Choice> options=new ArrayList<>();
        for(int i=0;i<lines.length;i++) {
            Matcher m=OPTION.matcher(lines[i]);
            if(m.matches()) {
                if(first<0) first=i;
                last=i;
                StringBuilder detail=new StringBuilder();
                for(int j=i+1;j<lines.length;j++) {
                    String s=lines[j].trim();
                    if(s.startsWith("Loan Range") || s.startsWith("Loan Interest Rate")) {
                        if(detail.length()>0) detail.append(" · "); detail.append(s);
                    } else if(!s.isEmpty()) break;
                }
                options.add(new Choice(Integer.parseInt(m.group(1)),m.group(2),detail.toString()));
            }
        }
        if(options.isEmpty()) throw new IllegalStateException("Menu has no options: "+screen);
        // Locate the current menu heading, keeping preceding operation output as a report.
        int titleIndex=-1, separator=-1;
        for(int i=first-1;i>=0;i--) if(lines[i].trim().matches("\\*{4,}")) { separator=i; break; }
        String title=screen;
        if(separator>=0) {
            for(int i=separator+1;i<first;i++) {
                String s=lines[i].trim();
                if(!s.isEmpty() && !s.contains(":")) { titleIndex=i; title=pretty(s); break; }
            }
        }
        if(options.get(0).text.equalsIgnoreCase("Approve Loan")) { title="Review Loan Request"; titleIndex=-1; }
        StringBuilder report=new StringBuilder(before);
        for(int i=0;i<first;i++) {
            if(i==titleIndex || lines[i].trim().equals("Loan Options :")) continue;
            report.append(lines[i]).append('\n');
        }
        return menu(title, options, tidy(report.toString()));
    }
    static int menu(String title,String... labels) {
        List<Choice> choices=new ArrayList<>();
        for(int i=0;i<labels.length;i++) choices.add(new Choice(i+1,labels[i],""));
        return menu(title, choices, tidy(take()));
    }
    private static int menu(String title,List<Choice> choices,String report) {
        screen=title;
        CompletableFuture<Integer> selected=new CompletableFuture<>();
        CompletableFuture<Integer> initialReport=onEdt(() -> {
            JPanel root=new JPanel(new BorderLayout()); root.setBackground(BG);
            root.add(sidebar(),BorderLayout.WEST);
            JPanel shell=new JPanel(new BorderLayout()); shell.setBackground(BG);
            JPanel top=new JPanel(new BorderLayout()); top.setBackground(WHITE);
            top.setBorder(new CompoundBorder(new MatteBorder(0,0,1,0,LINE),new EmptyBorder(17,30,17,30)));
            top.add(label("NS Bank  /  "+scope,13,Font.PLAIN,MUTED),BorderLayout.WEST);
            top.add(label("BANKING SYSTEM",11,Font.BOLD,BLUE),BorderLayout.EAST);
            shell.add(top,BorderLayout.NORTH);
            JPanel main=new JPanel(new BorderLayout(18,20)); main.setBackground(BG); main.setBorder(new EmptyBorder(28,32,26,32));
            JPanel heading=new JPanel(); heading.setOpaque(false); heading.setLayout(new BoxLayout(heading,BoxLayout.Y_AXIS));
            heading.add(label(scope.toUpperCase(Locale.ROOT),11,Font.BOLD,MUTED));
            heading.add(Box.createVerticalStrut(8)); heading.add(label(title,32,Font.BOLD,NAVY));
            heading.add(Box.createVerticalStrut(7)); JLabel status=label("Choose a service to continue.",14,Font.PLAIN,MUTED); heading.add(status);
            main.add(heading,BorderLayout.NORTH);
            JPanel body=new JPanel(new BorderLayout(0,16)); body.setOpaque(false);
            int count=0; for(Choice c:choices) if(!isNav(c.text)) count++;
            int columns=count>=7 && frame.getWidth()>=1000?3:2;
            JPanel grid=new JPanel(new GridLayout(0,columns,14,14)); grid.setOpaque(false);
            JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT,10,0)); actions.setOpaque(false);
            String result=report.replaceAll("(?im)^\\s*(Account creation cancelled|Operation cancelled[.!]?)\\s*$", "").trim();
            List<JButton> buttons=new ArrayList<>();
            for(Choice c:choices) {
                boolean nav=isNav(c.text);
                JButton b=new JButton(nav?c.text:"<html><b>"+html(c.text)+"</b>"+(c.detail.isEmpty()?"":"<br><span style='font-size:10px;color:#52647D'>"+html(c.detail)+"</span>")+"</html>");
                b.setName("menu-"+c.value); styleButton(b,nav && !c.text.equalsIgnoreCase("exit"));
                if(!nav) {
                    b.setIcon(new ServiceIcon(c.text)); b.setIconTextGap(14);
                    b.setHorizontalAlignment(SwingConstants.LEFT);
                    b.setPreferredSize(new Dimension(200,c.detail.isEmpty()?91:112));
                    grid.add(b);
                } else { b.setPreferredSize(new Dimension(118,42)); actions.add(b); }
                buttons.add(b);
                b.addActionListener(e -> {
                    if(selected.isDone() || activePane!=null || !menuReady) return;
                    menuReady=false;
                    // Finish the UI transition before releasing the workflow thread.
                    for(JButton x:buttons) x.setEnabled(false);
                    status.setText("Opening service…");
                    selected.complete(c.value);
                });
            }
            if(!result.isBlank()) {
                JButton reportButton=new JButton("View report"); styleButton(reportButton,false);
                reportButton.setPreferredSize(new Dimension(140,42)); reportButton.addActionListener(e->{if(!selected.isDone() && activePane==null && menuReady)openReport("Operation result",result);});
                actions.add(reportButton); buttons.add(reportButton);
            }
            JPanel stack=new JPanel(new BorderLayout()); stack.setOpaque(false); stack.add(grid,BorderLayout.NORTH);
            grid.addComponentListener(new ComponentAdapter() {
                @Override public void componentResized(ComponentEvent e) {
                    int newColumns=grid.getComponentCount()>=7 && grid.getWidth()>=720?3:grid.getWidth()<410?1:2;
                    GridLayout layout=(GridLayout)grid.getLayout(); if(layout.getColumns()!=newColumns){layout.setColumns(newColumns);grid.revalidate();}
                }
            });
            JScrollPane scroll=new JScrollPane(stack); scroll.setBorder(null); scroll.setOpaque(false); scroll.getViewport().setOpaque(false); scroll.getVerticalScrollBar().setUnitIncrement(20);
            body.add(scroll,BorderLayout.CENTER); if(actions.getComponentCount()>0) body.add(actions,BorderLayout.SOUTH);
            main.add(body,BorderLayout.CENTER);
            shell.add(main,BorderLayout.CENTER); root.add(shell,BorderLayout.CENTER);
            frame.setContentPane(root); frame.revalidate(); frame.repaint(); frame.setVisible(true);
            menuReady=true;
            // Install the automatic report atomically with the new menu. Only
            // the workflow thread waits; the EDT returns to normal event dispatch.
            return result.isBlank()?CompletableFuture.completedFuture(JOptionPane.CLOSED_OPTION):openReport("Operation result",result);
        });
        await(initialReport);
        return await(selected);
    }
    static int optionDialog(Component parent,Object content,String title,int optionType,int messageType,Object[] options,Object initial) {
        // Never run a nested event loop or block the Swing event thread.
        if(SwingUtilities.isEventDispatchThread()) throw new IllegalStateException("Use openDialog for EDT callbacks");
        return await(onEdt(() -> openDialog(content,title,optionType,messageType,options,initial)));
    }
    private static CompletableFuture<Integer> openDialog(Object content,String title,int optionType,int messageType,Object[] options,Object initial) {
        if(!SwingUtilities.isEventDispatchThread()) throw new IllegalStateException("Dialog must be created on the EDT");
        if(activePane!=null) throw new IllegalStateException("A banking prompt is already open");
        CompletableFuture<Integer> response=new CompletableFuture<>();
        JOptionPane pane=new JOptionPane(content,messageType,optionType,null,options,initial);
        pane.setName("bank-dialog-"+title);
        polishDialog(pane);
        JLayeredPane layers=frame.getLayeredPane();
        JPanel overlay=new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(new Color(10,25,49,115)); g.fillRect(0,0,getWidth(),getHeight());
            }
        };
        overlay.setOpaque(false);
        overlay.addMouseListener(new MouseAdapter() {});
        overlay.addMouseMotionListener(new MouseMotionAdapter() {});
        JPanel card=new JPanel(new BorderLayout()); card.setBackground(WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(LINE,1,true),new EmptyBorder(0,0,0,0)));
        JPanel header=new JPanel(new BorderLayout()); header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(12,18,12,12));
        header.add(label(title,15,Font.BOLD,WHITE),BorderLayout.CENTER);
        JButton dismiss=new JButton("×"); dismiss.setToolTipText("Close"); dismiss.setForeground(WHITE);
        dismiss.setFont(BODY.deriveFont(Font.BOLD,20f)); dismiss.setContentAreaFilled(false); dismiss.setBorderPainted(false);
        dismiss.addActionListener(e->pane.setValue(JOptionPane.CLOSED_OPTION)); header.add(dismiss,BorderLayout.EAST);
        card.add(header,BorderLayout.NORTH); card.add(pane,BorderLayout.CENTER);
        JScrollPane wrapper=new JScrollPane(card); wrapper.setBorder(null);
        wrapper.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        wrapper.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        wrapper.getVerticalScrollBar().setUnitIncrement(18);
        overlay.add(wrapper);
        Runnable resize=()->{
            overlay.setBounds(0,0,layers.getWidth(),layers.getHeight());
            Dimension preferred=card.getPreferredSize();
            wrapper.setPreferredSize(new Dimension(Math.min(preferred.width+2,Math.max(180,layers.getWidth()-32)),Math.min(preferred.height+2,Math.max(150,layers.getHeight()-32))));
            overlay.revalidate(); overlay.repaint();
        };
        ComponentAdapter resizeListener=new ComponentAdapter(){@Override public void componentResized(ComponentEvent e){resize.run();}};
        // MODAL_LAYER keeps Swing dropdown popups above the overlay.
        // Keep ordinary event dispatch running, including on Windows. The future
        // is resolved only after the overlay and its keyboard hooks are removed.
        JButton oldDefault=frame.getRootPane().getDefaultButton();
        Component previousFocus=KeyboardFocusManager.getCurrentKeyboardFocusManager().getFocusOwner();
        KeyboardFocusManager keyboard=KeyboardFocusManager.getCurrentKeyboardFocusManager();
        overlay.setFocusCycleRoot(true);
        JButton defaultButton=firstButton(pane);
        KeyEventDispatcher keys=e->{
            if(activePane!=pane)return false;
            if(e.getID()==KeyEvent.KEY_PRESSED && e.getKeyCode()==KeyEvent.VK_ESCAPE){
                // Let an open combo popup handle Escape before closing the prompt.
                if(MenuSelectionManager.defaultManager().getSelectedPath().length>0)return false;
                pane.setValue(JOptionPane.CLOSED_OPTION);return true;
            }
            Component focus=keyboard.getFocusOwner();
            if(focus!=null && !SwingUtilities.isDescendingFrom(focus,overlay) && !(focus instanceof JList)) {
                if(defaultButton!=null)defaultButton.requestFocusInWindow();
                return true;
            }
            return false;
        };
        pane.addPropertyChangeListener(JOptionPane.VALUE_PROPERTY,e->{
            Object value=e.getNewValue();
            if(value==null || value==JOptionPane.UNINITIALIZED_VALUE || activePane!=pane)return;
            int result=JOptionPane.CLOSED_OPTION;
            if(options==null) {
                if(value instanceof Integer)result=(Integer)value;
            } else {
                for(int i=0;i<options.length;i++)if(options[i].equals(value)){result=i;break;}
            }
            keyboard.removeKeyEventDispatcher(keys);
            layers.removeComponentListener(resizeListener);
            layers.remove(overlay);
            activePane=null;
            frame.getRootPane().setDefaultButton(oldDefault);
            layers.revalidate(); layers.repaint();
            if(previousFocus!=null && previousFocus.isShowing() && previousFocus.isEnabled()) previousFocus.requestFocusInWindow();
            response.complete(result);
        });
        activePane=pane;
        layers.add(overlay,JLayeredPane.MODAL_LAYER); layers.addComponentListener(resizeListener);
        keyboard.addKeyEventDispatcher(keys);
        overlay.setVisible(true); resize.run(); layers.revalidate(); layers.repaint();
        SwingUtilities.invokeLater(()->{
            if(activePane==pane){
                resize.run();
                pane.selectInitialValue();
                if(defaultButton!=null)frame.getRootPane().setDefaultButton(defaultButton);
                if(!focusFirstField(pane) && defaultButton!=null)defaultButton.requestFocusInWindow();
            }
        });
        return response;
    }
    private static JButton firstButton(Container parent) {
        for(Component c:parent.getComponents()) {
            if(c instanceof JButton b && b.isEnabled() && b.isDefaultCapable() && b.getText()!=null && !b.getText().isBlank())return b;
            if(c instanceof Container child) { JButton b=firstButton(child); if(b!=null)return b; }
        }
        return null;
    }
    private static boolean focusFirstField(Container parent) {
        for(Component c:parent.getComponents()) {
            if(c instanceof JTextField field && field.isEnabled() && field.isEditable()) {field.requestFocusInWindow(); return true;}
            if(c instanceof Container child && focusFirstField(child)) return true;
        }
        return false;
    }
    private static void polishDialog(Container p) {
        for(Component c:p.getComponents()) {
            if(c instanceof JButton b && b.getText()!=null&&!b.getText().isBlank()) {
                String t=b.getText().toLowerCase(Locale.ROOT);
                boolean primary=!t.equals("cancel")&&!t.equals("no");
                b.setFont(BODY.deriveFont(Font.BOLD)); b.setForeground(primary?WHITE:NAVY);
                b.setBackground(primary?BLUE:WHITE); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                b.setPreferredSize(new Dimension(Math.max(110,b.getPreferredSize().width+15),42));
            } else if(c instanceof Container child) polishDialog(child);
        }
    }
    static int confirmDialog(Component parent,Object content,String title,int option) {return confirmDialog(parent,content,title,option,JOptionPane.QUESTION_MESSAGE);}
    static int confirmDialog(Component parent,Object content,String title,int option,int kind) {return optionDialog(parent,content,title,option,kind,null,null);}
    static void messageDialog(Component parent,Object content,String title,int kind) {optionDialog(parent,content,title,JOptionPane.DEFAULT_OPTION,kind,null,null);}
    private static boolean isNav(String text) {
        String lower=text.toLowerCase(Locale.ROOT);
        return lower.equals("back")||lower.equals("exit")||lower.equals("logout")||lower.equals("log out");
    }
    private static CompletableFuture<Integer> openReport(String title,String report) {
        JPanel result=reportCard(title,report);
        result.setPreferredSize(new Dimension(550,Math.min(430,Math.max(140,90+report.split("\n").length*25))));
        return openDialog(result,title,JOptionPane.DEFAULT_OPTION,JOptionPane.PLAIN_MESSAGE,null,null);
    }
    private static JPanel sidebar() {
        JPanel side=new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D gg=(Graphics2D)g.create();
                gg.setPaint(new GradientPaint(0,0,NAVY,getWidth(),getHeight(),new Color(0x15365B))); gg.fillRect(0,0,getWidth(),getHeight());
                gg.setColor(new Color(255,255,255,12)); gg.setStroke(new BasicStroke(1.3f));
                for(int i=0;i<5;i++) gg.drawOval(-110+i*24,getHeight()-230+i*24,320,320);
                gg.dispose();
            }
        };
        side.setLayout(new BoxLayout(side,BoxLayout.Y_AXIS)); side.setOpaque(false);
        side.setPreferredSize(new Dimension(226,0)); side.setBorder(new EmptyBorder(31,23,24,22));
        JLabel emblem=label("NS",26,Font.BOLD,WHITE); emblem.setOpaque(true); emblem.setBackground(BLUE); emblem.setBorder(new EmptyBorder(11,14,11,14)); side.add(emblem);
        side.add(Box.createVerticalStrut(17)); side.add(label("NS BANK",25,Font.BOLD,WHITE));
        side.add(Box.createVerticalStrut(6)); side.add(label("MANAGEMENT SYSTEM",10,Font.BOLD,new Color(0xB6C8E0)));
        side.add(Box.createVerticalStrut(30)); JSeparator line=new JSeparator(); line.setForeground(new Color(0x35516F)); line.setMaximumSize(new Dimension(180,1)); line.setAlignmentX(Component.LEFT_ALIGNMENT); side.add(line);
        side.add(Box.createVerticalStrut(27)); side.add(label("YOUR WORKSPACE",10,Font.BOLD,new Color(0xB6C8E0)));
        side.add(Box.createVerticalStrut(13));
        JLabel active=label("<html>"+html(scope)+"</html>",14,Font.BOLD,WHITE); active.setOpaque(true); active.setBackground(new Color(0x23466B)); active.setBorder(new EmptyBorder(13,12,13,12)); active.setMaximumSize(new Dimension(180,65)); side.add(active);
        side.add(Box.createVerticalGlue()); side.add(label("NS Bank",13,Font.BOLD,WHITE)); side.add(Box.createVerticalStrut(5)); side.add(label("Desktop banking",12,Font.PLAIN,new Color(0xB6C8E0)));
        return side;
    }
    static JLabel label(String text,int size,int weight,Color color) { JLabel l=new JLabel(text); l.setFont(new Font("SansSerif",weight,size)); l.setForeground(color); l.setAlignmentX(Component.LEFT_ALIGNMENT); return l; }
    static void styleButton(JButton b,boolean primary) {
        b.setFont(new Font("SansSerif",Font.BOLD,14)); b.setForeground(primary?WHITE:NAVY); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); b.setOpaque(false); b.setContentAreaFilled(false);
        b.setBorder(new EmptyBorder(12,15,12,15)); b.setFocusPainted(false); b.setRolloverEnabled(true);
        b.setUI(new BasicButtonUI() {
            @Override public void paint(Graphics g,JComponent c) {
                Graphics2D gg=(Graphics2D)g.create(); gg.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                ButtonModel m=b.getModel(); boolean hover=m.isRollover()||m.isPressed();
                Color fill=primary?(hover?NAVY:BLUE):(hover?new Color(0xE8F0FA):WHITE);
                gg.setColor(fill); gg.fill(new RoundRectangle2D.Double(1,1,c.getWidth()-2,c.getHeight()-2,16,16));
                gg.setColor(b.hasFocus()?new Color(0x7398C0):primary?fill:LINE); gg.setStroke(new BasicStroke(b.hasFocus()?2f:1f)); gg.draw(new RoundRectangle2D.Double(1,1,c.getWidth()-2,c.getHeight()-2,16,16)); gg.dispose();
                super.paint(g,c);
            }
        });
    }
    private static final class ServiceIcon implements Icon {
        final String text; ServiceIcon(String text){this.text=text.toLowerCase(Locale.ROOT);}
        public int getIconWidth(){return 40;} public int getIconHeight(){return 40;}
        public void paintIcon(Component c,Graphics g,int x,int y){
            Graphics2D a=(Graphics2D)g.create(); a.translate(x,y); a.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            a.setColor(new Color(0xE8EFF8)); a.fillRoundRect(0,0,40,40,12,12); a.setColor(BLUE); a.setStroke(new BasicStroke(1.7f,BasicStroke.CAP_ROUND,BasicStroke.JOIN_ROUND));
            if(text.contains("delete")){a.drawRoundRect(14,14,12,17,2,2);a.drawLine(11,13,29,13);a.drawLine(17,10,23,10);a.drawLine(18,18,18,27);a.drawLine(22,18,22,27);}
            else if(text.contains("balance")||text.contains("summary")||text.contains("interest")){a.drawLine(11,30,30,30);a.drawLine(11,30,11,11);a.drawRect(15,22,3,5);a.drawRect(21,17,3,10);a.drawRect(27,12,3,15);}
            else if(text.contains("loan")){a.drawRoundRect(12,10,16,20,3,3);a.drawLine(16,16,24,16);a.drawLine(16,21,24,21);a.drawLine(16,26,21,26);}
            else if(text.contains("deposit")||text.contains("withdraw")||text.contains("transfer")){a.drawLine(10,15,29,15);a.drawLine(29,15,24,10);a.drawLine(29,15,24,20);a.drawLine(30,25,11,25);a.drawLine(11,25,16,20);a.drawLine(11,25,16,30);}
            else if(text.contains("bill")||text.contains("payment")){a.drawRoundRect(12,9,16,22,3,3);a.drawLine(16,15,24,15);a.drawLine(16,20,24,20);a.drawLine(16,25,22,25);}
            else if(text.matches(".*(profile|user|account|login|log in|admin|register|create).*")){a.drawOval(16,9,8,8);a.drawArc(11,20,18,15,0,180);}
            else if(text.matches(".*(notification|feedback|message).*")){a.drawRoundRect(10,10,20,15,5,5);a.drawLine(15,25,13,30);a.drawLine(13,30,21,25);a.drawLine(15,15,25,15);a.drawLine(15,20,22,20);}
            else if(text.matches(".*(password|security|pin).*")){a.drawRoundRect(12,17,16,14,4,4);a.drawArc(15,9,10,16,0,180);a.drawLine(20,22,20,26);}
            else if(text.matches(".*(transaction|payment|deposit|withdraw|transfer|loan|bill|balance|interest|bank|amount).*")){a.drawRoundRect(9,12,22,17,5,5);a.drawLine(9,17,31,17);a.drawLine(13,24,19,24);}
            else {a.drawRoundRect(12,9,16,22,3,3);a.drawLine(16,15,24,15);a.drawLine(16,20,24,20);a.drawLine(16,25,22,25);}
            a.dispose();
        }
    }
    static void styleField(JTextField field) { field.setFont(BODY); field.setForeground(INK); field.setBackground(WHITE); field.setBorder(new CompoundBorder(new LineBorder(LINE,1,true),new EmptyBorder(9,11,9,11))); }
    static void styleCombo(JComboBox<?> combo) { combo.setFont(BODY); combo.setBackground(WHITE); combo.setForeground(INK); combo.setBorder(new LineBorder(LINE,1,true)); combo.setPreferredSize(new Dimension(100,38)); combo.setMaximumRowCount(12); }
    static JPanel reportCard(String title,String text) {
        JPanel p=new JPanel(new BorderLayout(0,12)); p.setBackground(WHITE); p.setBorder(new CompoundBorder(new LineBorder(LINE,1,true),new EmptyBorder(15,15,15,15)));
        p.add(label(title,17,Font.BOLD,NAVY),BorderLayout.NORTH);
        JTextPane area=new JTextPane(); area.setEditable(false); area.setBackground(WHITE); area.setFont(BODY); area.setForeground(INK);
        StyledDocument doc=area.getStyledDocument();
        for(String row:tidy(text).split("\n",-1)) {
            SimpleAttributeSet a=new SimpleAttributeSet(); StyleConstants.setFontFamily(a,"SansSerif"); StyleConstants.setFontSize(a,14); StyleConstants.setForeground(a,INK);
            try { int colon=row.indexOf(':'); if(colon>0 && colon<45) { SimpleAttributeSet bold=new SimpleAttributeSet(a); StyleConstants.setBold(bold,true); doc.insertString(doc.getLength(),row.substring(0,colon+1),bold); doc.insertString(doc.getLength(),row.substring(colon+1)+"\n",a); } else doc.insertString(doc.getLength(),row+"\n",a); } catch(BadLocationException ignored) { }
        }
        area.setCaretPosition(0); JScrollPane sp=new JScrollPane(area); sp.setBorder(null); p.add(sp,BorderLayout.CENTER); return p;
    }
    static String html(String s) { return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;"); }
    private record InputForm(JPanel panel,JTextField field) { }
    static String input(String prompt,String context,String type) {
        InputForm form=onEdt(() -> {
            boolean secret=prompt.toLowerCase(Locale.ROOT).matches(".*(password|\\bpin\\b|security answer).*" );
            JTextField field=secret?new JPasswordField(26):new JTextField(26); styleField(field);
            JPanel panel=new JPanel(new BorderLayout(0,12)); panel.setBorder(new EmptyBorder(8,6,8,6));
            JPanel fields=new JPanel(); fields.setLayout(new BoxLayout(fields,BoxLayout.Y_AXIS));
            fields.add(label(pretty(prompt.replaceAll(":+\\s*$","")),15,Font.BOLD,NAVY)); fields.add(Box.createVerticalStrut(8)); fields.add(field); panel.add(fields,BorderLayout.SOUTH);
            if(!context.isBlank()) { JPanel info=reportCard("Information",context); info.setPreferredSize(new Dimension(410,Math.min(230,70+context.split("\n").length*20))); panel.add(info,BorderLayout.CENTER); }
            return new InputForm(panel,field);
        });
        while(true) {
            int result=confirmDialog(frame,form.panel(),screen,JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
            if(result!=JOptionPane.OK_OPTION) throw new Cancelled();
            String value=onEdt(() -> form.field().getText());
            try {
                if(type.equals("int")) Integer.parseInt(value.trim());
                else if(type.equals("long")) Long.parseLong(value.trim());
                else if(type.equals("double")) Double.parseDouble(value.trim());
                return type.equals("text")?value:value.trim();
            } catch(NumberFormatException e) { messageDialog(frame,"Please enter a valid "+(type.equals("double")?"number":"whole number")+".","Invalid input",JOptionPane.ERROR_MESSAGE); }
        }
    }
    static String showInputDialog(Component ignored,String prompt) {
        String lower=prompt.toLowerCase(Locale.ROOT);
        String type=lower.contains("account number")?"long":lower.contains("pin")||lower.contains("months")?"int":lower.contains("amount")?"double":"text";
        String context=tidy(take()); return input(prompt,context,type);
    }
    static void showMessageDialog(Component ignored,Object value) { showMessageDialog(ignored,value,"NS Bank",JOptionPane.INFORMATION_MESSAGE); }
    static void showMessageDialog(Component ignored,Object value,String title,int kind) {
        String pending=tidy(take()); String message=tidy(String.valueOf(value));
        String content=pending.isBlank()?message:pending+"\n\n"+message;
        Object display=onEdt(() -> {
            if(content.length()>180||content.contains("\n")) { JPanel p=reportCard(title,content); p.setPreferredSize(new Dimension(470,Math.min(440,100+content.split("\n").length*24))); return p; }
            return content;
        });
        messageDialog(frame,display,title,kind);
    }
    static int showConfirmDialog(Component ignored,Object value,String title,int option) {
        String context=tidy(take());
        if(context.isBlank()) return confirmDialog(frame,value,title,option);
        JPanel p=onEdt(() -> { JPanel card=reportCard(String.valueOf(value),context); card.setPreferredSize(new Dimension(460,300)); return card; });
        return confirmDialog(frame,p,title,option,JOptionPane.PLAIN_MESSAGE);
    }
    static void cancelled() { clear(); }
    static void exit() { System.exit(0); }
}
