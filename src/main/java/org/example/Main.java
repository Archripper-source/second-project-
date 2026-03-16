package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("shemoitane saxeli:");

        String name = scanner.nextLine();
        System.out.print("shemoitanet gvari:");
        String lastName = scanner.nextLine();
        System.out.println(new StringBuilder().append("Gubaz Sanikidze:").append(name).append("").append(lastName).append("Arch").toString());
        scanner.close();
    }
}