package edu.io;

public class Main {
    public static void main(String[] args) {
        var txt = "abc 123";
        System.out.println(txt);

        var textSrc = new TextSource(txt);

        for(var c : textSrc){
            System.out.println(c);
        }
    }
}