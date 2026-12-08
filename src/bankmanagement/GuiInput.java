package bankmanagement;

import java.util.Locale;

/** Typed graphical input for the original menu handlers. */
final class GuiInput {
    private String read(String type) {
        String raw=GuiIO.take();
        String text=GuiIO.clean(raw).trim();
        String[] lines=text.split("\n");
        String prompt=lines.length==0?"Enter value":lines[lines.length-1].trim();
        if(type.equals("int") && prompt.toLowerCase(Locale.ROOT).startsWith("enter choice")) return String.valueOf(GuiIO.choiceFromOutput(raw));
        int last=text.lastIndexOf('\n');
        String context=last<0?"":GuiIO.tidy(text.substring(0,last));
        return GuiIO.input(prompt,context,type);
    }
    int nextInt() { return Integer.parseInt(read("int").trim()); }
    long nextLong() { return Long.parseLong(read("long").trim()); }
    double nextDouble() { return Double.parseDouble(read("double").trim()); }
    String nextLine() { return read("text"); }
    String next() { return read("text").trim(); }
}
