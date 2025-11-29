package org.programming.utkarsh;
import java.io.*;

public class IOTheory {
    public static void main(String[] args) throws IOException {

//        System.out.println("Enter a character: ");
//        int i = System.in.read();
//        System.out.println(i);
//        System.in.read();
//
//        System.out.println("Enter a character for the InputStreamReader: ");
//        InputStreamReader isr = new InputStreamReader(System.in);
//        int j = isr.read();
//        System.out.println((char)j);
//        isr.read();


//        System.out.println("Enter line for the BufferedReader: ");
//        InputStream is = System.in;
//        InputStreamReader isr2 = new InputStreamReader(is);
//        BufferedReader br = new BufferedReader(isr2);
//        String str = br.readLine();
//        System.out.println(str);

        System.out.println("Output stream  ");

        OutputStream os = System.out;
        PrintWriter pw = new PrintWriter(os , true);
        pw.println("Hello");




    }
}