package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;

public class Store {
    public static void writeNumbers(String line) {
        try {
            tryWriteNumbers(line);
        } catch (IOException e) {
            e.getMessage();
        }
    }
    private static void tryWriteNumbers(String line) throws IOException {
        FileWriter fileWriter = new FileWriter("szelvenyek.txt",
            Charset.forName("utf-8"), true
        );
        PrintWriter printWriter = new PrintWriter(fileWriter);
        printWriter.println(line);
        printWriter.close();
        fileWriter.close();
    }
}
