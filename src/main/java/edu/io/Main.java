package edu.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if(args.length > 0){

            String fileName = "text.txt";
            if(args.length > 1)
                fileName = args[1];

            File file = new File(fileName);

            try(Scanner reader = new Scanner(file)) {
                ReadFile(args[0], reader);
            } catch (FileNotFoundException e) {
                System.out.println("No file found.");
                e.printStackTrace();
            }
        } else
            System.out.println("Too few arguments");
    }

    static void ReadFile(String mode, Scanner reader){
        StringBuilder text = new StringBuilder();
        while(reader.hasNextLine()){
            text.append(reader.nextLine());
            text.append("\n");
        }

        TextSource textSource = new TextSource(text.toString());
        var it = textSource.iterator();
        switch(mode){
            case "c":
                // already set as default value
                break;
            case "w":
                it = textSource.wordIterator();
                break;
            default:
                System.out.println("No mode chosen");
                // no known iteration mode = nothing happens
                return;
        }
        while(it.hasNext())
            System.out.println(it.next());
    }
}