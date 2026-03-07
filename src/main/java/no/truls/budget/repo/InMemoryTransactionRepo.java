package no.truls.budget.repo;

import no.truls.budget.model.Transaction;

import java.util.ArrayList;
import java.util.List;

public class InMemoryTransactionRepo implements TransactionRepo {
    private final List<Transaction> data = new ArrayList<>();

    @Override
    public void save(Transaction tx) {
        data.add(tx);
    }

    @Override
    public List<Transaction> findAll() {
        return new ArrayList<>(data); // returnerer kopi
    }

}
