package com.enset;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Context context = new Context();

        System.out.println("Quelle stratégie ?");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> context.setStrategy(new StrategyImpl1());
            case 2 -> context.setStrategy(new StrategyImpl2());
            case 3 -> context.setStrategy(new StrategyImpl3());
            default -> System.out.println("Stratégie invalide, stratégie par défaut utilisée");
        }

        context.effectuerOperation();
    }
}