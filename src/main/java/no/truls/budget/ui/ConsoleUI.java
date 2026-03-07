package no.truls.budget.ui;

import no.truls.budget.model.Category;
import no.truls.budget.model.Transaction;
import no.truls.budget.model.TransactionType;
import no.truls.budget.service.TransactionService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner;
    private final TransactionService txService;

    public ConsoleUI(Scanner scanner, TransactionService txService) {
        this.scanner = scanner;
        this.txService =txService;
    }

    public void run() {
        while (true) {
            printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> addExpenseFlow();
                case "2" -> addIncomeFlow();
                case "3" -> listAllFlow();
                case "0" -> {System.out.println("Bye bye Dude!"); return;}
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void printMenu() {
        System.out.println("Budget tracker");
        System.out.println("1) Add expense");
        System.out.println("2) Add income");
        System.out.println("3) List all");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private void addExpenseFlow() {
        System.out.println("Amount:");
        String input = scanner.nextLine().trim();
        long amount;
        try {
            amount = Long.parseLong(input);
        } catch (NumberFormatException e) {
            System.out.println("Enter a NUMBER!");
            return;
        }

        System.out.println("Description:");
        String description = scanner.nextLine();

        Category category = getCategory();

        Transaction trans = new Transaction(
                LocalDate.now(),
                amount,
                TransactionType.EXPENSE,
                category,
                description
        );
        txService.add(trans);
    }

    private void addIncomeFlow () {
        System.out.println("TBA...");
    }

    private void listAllFlow() {
        // hent fra service og print
        System.out.println("TBA:..");
    }

    private Category getCategory() {
        // Håndter feil hvis tekst eller stort tall skrives
        System.out.println("Choose category of the transaction (Type the number)");
        Category [] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i+1) + ") " + categories[i]);
        }
        int choice  = Integer.parseInt(scanner.nextLine());
        return categories[choice-1];
    }
}
