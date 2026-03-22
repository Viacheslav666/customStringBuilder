package org.example;

public class Main {
    public static void main(String[] args) {
        CustomStringBuilder  csb = new CustomStringBuilder();
        csb.append("1");
        System.out.println(csb);
        csb.append("2");
        System.out.println(csb);
        csb.append("2");
        System.out.println(csb);
        csb.undo();
        System.out.println(csb);
    }
}