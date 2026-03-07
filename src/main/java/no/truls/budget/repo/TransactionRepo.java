package no.truls.budget.repo;

import no.truls.budget.model.Transaction;

import java.util.List;


public interface TransactionRepo {
    void save(Transaction tx);
    List<Transaction> findAll();
}
