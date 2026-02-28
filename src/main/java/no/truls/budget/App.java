package no.truls.budget;

import no.truls.budget.repo.InMemoryTransactionRepo;
import no.truls.budget.service.TransactionService;
import no.truls.budget.ui.ConsoleUI;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        var repo = new InMemoryTransactionRepo();
        var txService = new TransactionService(repo);

        var ui = new ConsoleUI(scanner, txService);
        ui.run()
    }
}
